package j94;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.topstory.ui.home.TopStorySettingUI;
import com.tencent.mm.plugin.topstory.ui.home.g1;
import com.tencent.mm.plugin.topstory.ui.home.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.i43;
import wq4.pl;

/* loaded from: classes4.dex */
public class c implements u0 {

    /* renamed from: q */
    public static c f278689q;

    /* renamed from: d */
    public List f278690d;

    /* renamed from: e */
    public List f278691e;

    /* renamed from: f */
    public long f278692f;

    /* renamed from: g */
    public long f278693g;

    /* renamed from: h */
    public k94.c f278694h;

    /* renamed from: i */
    public k94.c f278695i;

    /* renamed from: m */
    public List f278696m;

    /* renamed from: n */
    public List f278697n;

    /* renamed from: o */
    public a f278698o;

    /* renamed from: p */
    public b f278699p;

    public c() {
        this.f278692f = 1L;
        this.f278693g = 1L;
        String strA = a("blacklist");
        if (w6.k(strA)) {
            try {
                this.f278690d = x8.O1(w6.N(strA), ",");
                long jT = j1.u().d().t(y2.USERINFO_TOP_STORY_BLACK_LIST_VERSION_LONG, 1L);
                this.f278692f = jT;
                m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "black version %d", Long.valueOf(jT));
            } catch (Exception e16) {
                m2.n("MicroMsg.TopStory.TopStoryBlackListMgr", e16, "read black cache file", new Object[0]);
            }
        }
        if (this.f278690d == null) {
            this.f278690d = new ArrayList();
        }
        String strA2 = a("unlikelist");
        if (w6.k(strA2)) {
            try {
                this.f278690d = x8.O1(w6.N(strA2), ",");
                long jT2 = j1.u().d().t(y2.USERINFO_TOP_STORY_UNLIKE_LIST_VERSION_LONG, 1L);
                this.f278693g = jT2;
                m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "unlike version %d", Long.valueOf(jT2));
            } catch (Exception e17) {
                m2.n("MicroMsg.TopStory.TopStoryBlackListMgr", e17, "read unlike cache file", new Object[0]);
            }
        }
        if (this.f278691e == null) {
            this.f278691e = new ArrayList();
        }
        j1.d().a(2748, this);
    }

    public static final String a(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().e() + "topstory/");
        sb6.append(str);
        return sb6.toString();
    }

    public static c b() {
        if (f278689q == null) {
            f278689q = new c();
        }
        return f278689q;
    }

    public void c() {
        w6.S(a("blacklist"), x8.c1(this.f278690d, ",").getBytes());
    }

    public void d() {
        w6.S(a("unlikelist"), x8.c1(this.f278691e, ",").getBytes());
    }

    public void e(long j16, int i16) {
        if (this.f278694h != null) {
            j1.d().d(this.f278694h);
        }
        m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "request black version %d offset %d", Long.valueOf(j16), Integer.valueOf(i16));
        this.f278694h = new k94.c(1, j16, i16);
        j1.n().f345592b.g(this.f278694h);
    }

    public void f(long j16, int i16) {
        if (this.f278695i != null) {
            j1.d().d(this.f278695i);
        }
        m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "request unlike version %d offset %d", Long.valueOf(j16), Integer.valueOf(i16));
        this.f278695i = new k94.c(3, j16, i16);
        j1.n().f345592b.g(this.f278695i);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.equals(this.f278694h)) {
            if (i16 == 0 && i17 == 0) {
                i43 i43Var = (i43) this.f278694h.f287846e.f66621b.f66604a;
                int i18 = i43Var.f401321g;
                if (i18 != 1) {
                    if (i18 == 2) {
                        m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "no need to update black list", null);
                        return;
                    } else {
                        if (i18 != 3) {
                            m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "invalid black update flag %d", Integer.valueOf(i18));
                            return;
                        }
                        m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "resync black list", null);
                        this.f278696m = null;
                        e(this.f278692f, 0);
                        return;
                    }
                }
                if (this.f278696m == null) {
                    this.f278696m = new ArrayList();
                }
                LinkedList linkedList = i43Var.f401318d;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    pl plVar = (pl) it.next();
                    ((ArrayList) this.f278696m).add(plVar.f407435d);
                }
                if (i43Var.f401319e == 1) {
                    m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "sync black size %d version %d", Integer.valueOf(linkedList.size()), Long.valueOf(i43Var.f401322h));
                    e(i43Var.f401322h, i43Var.f401323i);
                    return;
                }
                this.f278690d = this.f278696m;
                this.f278696m = null;
                long j16 = i43Var.f401322h;
                this.f278692f = j16;
                m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "update black version %d total item %d", Long.valueOf(j16), Integer.valueOf(this.f278690d.size()));
                j1.u().d().x(y2.USERINFO_TOP_STORY_BLACK_LIST_VERSION_LONG, Long.valueOf(this.f278692f));
                c();
                a aVar = this.f278698o;
                if (aVar != null) {
                    int i19 = TopStorySettingUI.f164909q;
                    TopStorySettingUI topStorySettingUI = ((g1) aVar).f164994a;
                    topStorySettingUI.O6();
                    topStorySettingUI.P6();
                    return;
                }
                return;
            }
            return;
        }
        if (n1Var.equals(this.f278695i) && i16 == 0 && i17 == 0) {
            i43 i43Var2 = (i43) this.f278695i.f287846e.f66621b.f66604a;
            int i26 = i43Var2.f401321g;
            if (i26 != 1) {
                if (i26 == 2) {
                    m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "no need to update unlike list", null);
                    return;
                } else {
                    if (i26 != 3) {
                        m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "invalid unlike update flag %d", Integer.valueOf(i26));
                        return;
                    }
                    m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "resync unlike list", null);
                    this.f278697n = null;
                    f(this.f278693g, 0);
                    return;
                }
            }
            if (this.f278697n == null) {
                this.f278697n = new ArrayList();
            }
            LinkedList linkedList2 = i43Var2.f401318d;
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                pl plVar2 = (pl) it5.next();
                ((ArrayList) this.f278697n).add(plVar2.f407435d);
            }
            if (i43Var2.f401319e == 1) {
                m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "sync unlike size %d version", Integer.valueOf(linkedList2.size()), Long.valueOf(i43Var2.f401322h));
                f(i43Var2.f401322h, i43Var2.f401323i);
                return;
            }
            this.f278691e = this.f278697n;
            this.f278697n = null;
            long j17 = i43Var2.f401322h;
            this.f278693g = j17;
            m2.j("MicroMsg.TopStory.TopStoryBlackListMgr", "update unlike version %d total item %d", Long.valueOf(j17), Integer.valueOf(this.f278691e.size()));
            j1.u().d().x(y2.USERINFO_TOP_STORY_UNLIKE_LIST_VERSION_LONG, Long.valueOf(this.f278693g));
            d();
            b bVar = this.f278699p;
            if (bVar != null) {
                int i27 = TopStorySettingUI.f164909q;
                TopStorySettingUI topStorySettingUI2 = ((h1) bVar).f164998a;
                topStorySettingUI2.O6();
                topStorySettingUI2.P6();
            }
        }
    }
}
