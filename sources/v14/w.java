package v14;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.autogen.events.StorySyncEvent;
import com.tencent.mm.plugin.story.PluginStory$StorySynclistener;
import com.tencent.mm.plugin.story.model.StoryCore$ConfigChangedListener;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import rg0.j1;
import s14.i;
import v14.v;
import v14.w;
import w14.m;
import wk5.n0;

@cv4.b
/* loaded from: classes4.dex */
public final class w extends bv4.w {

    /* renamed from: t */
    public static final v f377876t = new v(null);

    /* renamed from: u */
    public static final IListener f377877u;

    /* renamed from: v */
    public static long f377878v;

    /* renamed from: d */
    public boolean f377879d;

    /* renamed from: e */
    public final HashMap f377880e;

    /* renamed from: f */
    public e24.l f377881f;

    /* renamed from: g */
    public e24.g f377882g;

    /* renamed from: h */
    public e24.n f377883h;

    /* renamed from: i */
    public e24.a f377884i;

    /* renamed from: m */
    public e24.p f377885m;

    /* renamed from: n */
    public e24.i f377886n;

    /* renamed from: o */
    public y14.f f377887o;

    /* renamed from: p */
    public f0 f377888p;

    /* renamed from: q */
    public final PluginStory$StorySynclistener f377889q;

    /* renamed from: r */
    public final StoryCore$ConfigChangedListener f377890r;

    /* renamed from: s */
    public volatile xu4.a0 f377891s;

    static {
        new Point();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f377877u = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.story.model.StoryCore$Companion$exptChangeListener$1
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExptChangeEvent event = (ExptChangeEvent) iEvent;
                o.g(event, "event");
                v vVar = w.f377876t;
                return true;
            }
        };
        f377878v = -1L;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.story.PluginStory$StorySynclistener] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.story.model.StoryCore$ConfigChangedListener] */
    public w() {
        HashMap map = new HashMap();
        this.f377880e = map;
        this.f377889q = new IListener<StorySyncEvent>() { // from class: com.tencent.mm.plugin.story.PluginStory$StorySynclistener
            {
                b0 b0Var = b0.f50648d;
                this.__eventId = 1194890618;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StorySyncEvent event = (StorySyncEvent) iEvent;
                o.g(event, "event");
                j1.n().f345592b.g(new m(128));
                return false;
            }
        };
        this.f377890r = new IListener<DynamicConfigUpdatedEvent>() { // from class: com.tencent.mm.plugin.story.model.StoryCore$ConfigChangedListener
            {
                super(b0.f50648d);
                this.__eventId = -443124368;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
                o.g(event, "event");
                v vVar = w.f377876t;
                m2.j("MicroMsg.StoryCore", "dynamicCfg changed, will loadConfig.", null);
                this.f161971d.getClass();
                int i16 = i.f351467b;
                return false;
            }
        };
        map.put(541145475, o.f377869a);
        map.put(391276095, p.f377870a);
        map.put(-2097386107, q.f377871a);
        map.put(1540233546, r.f377872a);
        map.put(-860939664, s.f377873a);
        map.put(917584926, t.f377874a);
        map.put(2106223442, u.f377875a);
    }

    public static final void aa(w wVar) {
        if (wVar.f377891s != null) {
            return;
        }
        wVar.f377891s = new xu4.a0();
        String str = j1.u().h() + "StoryMicroMsg.db";
        xu4.a0 a0Var = wVar.f377891s;
        kotlin.jvm.internal.o.d(a0Var);
        if (a0Var.x(str, wVar.f377880e, true, true)) {
            return;
        }
        m2.j("MicroMsg.StoryCore", "removeDirtyDB.", null);
        String strH = j1.u().h();
        kotlin.jvm.internal.o.f(strH, "getPrivateAccountPath(...)");
        Iterable<x1> iterableT = w6.t(strH, false);
        if (iterableT == null) {
            m2.e("MicroMsg.StoryCore", "removeDirtyDB files null", null);
            return;
        }
        for (x1 x1Var : iterableT) {
            if (!x1Var.f199922f) {
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                if (n0.y(name, "StoryMicroMsg", false)) {
                    m2.j("MicroMsg.StoryCore", "removeDirtyDB will delete:%s", x1Var.f199917a);
                    x1Var.a();
                }
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws Throwable {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f377879d) {
            return;
        }
        this.f377879d = true;
        w6.v(((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).aa());
        p14.e eVar = (p14.e) ((q14.f) bv4.n0.c(q14.f.class));
        eVar.getClass();
        w6.v(j1.u().e() + eVar.f323698e);
        alive();
        so4.b.b(new l(), "//story");
        v vVar = f377876t;
        e24.g gVarG = vVar.g();
        gVarG.add(gVarG);
        x14.l lVar = x14.l.f419421d;
        String str = x14.l.f419422e;
        boolean zK = w6.k(str);
        String str2 = x14.l.f419423f;
        if (zK && !w6.k(str2)) {
            w6.x(str, str2);
        }
        byte[] bArrO = w6.O(str2, 0, -1);
        if (bArrO != null) {
            if (true ^ (bArrO.length == 0)) {
                x14.l.f419426i.parseFrom(bArrO);
            }
        }
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX, lVar);
        j1.n().f345592b.a(764, lVar);
        lVar.m();
        b24.o oVar = b24.o.f11344d;
        m2.j("MicroMsg.ContactSyncFetcher", "init: ", null);
        vVar.g().add(oVar);
        vVar.i().add(oVar);
        ah0.v.T(1000L, b24.e.f11333d);
        b24.o.f11352o.alive();
        lVar.a(b24.o.f11353p);
        f377877u.alive();
        c0.f377847b = "";
        w6.v(vVar.b().concat("coming/"));
        w6.v(vVar.b().concat("pic/"));
        w6.v(vVar.b().concat("video/"));
        alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        dead();
        dead();
        so4.b.c("//story");
        v vVar = f377876t;
        e24.g gVarG = vVar.g();
        gVarG.remove(gVarG);
        x14.l lVar = x14.l.f419421d;
        w6.S(x14.l.f419423f, x14.l.f419426i.toByteArray());
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX, lVar);
        j1.n().f345592b.s(764, lVar);
        b24.o oVar = b24.o.f11344d;
        m2.j("MicroMsg.ContactSyncFetcher", "destroy: ", null);
        vVar.g().remove(oVar);
        vVar.i().remove(oVar);
        b24.o.f11351n.clear();
        b24.o.f11352o.dead();
        lVar.j(b24.o.f11353p);
        f377877u.dead();
    }
}
