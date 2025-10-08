package du1;

import bv4.n0;
import com.tencent.mm.autogen.events.EmojiStoreExptChangeEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.LinkedList;
import rd5.t0;
import wq4.gg0;
import wq4.nh5;
import wq4.u53;
import wq4.v53;
import yy0.j1;

/* loaded from: classes5.dex */
public class t extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216139d;

    /* renamed from: e */
    public u0 f216140e;

    /* renamed from: f */
    public final int f216141f;

    /* renamed from: g */
    public final int f216142g;

    /* renamed from: h */
    public int f216143h;

    /* renamed from: i */
    public byte[] f216144i;

    /* renamed from: m */
    public String f216145m;

    /* renamed from: n */
    public final boolean f216146n;

    /* renamed from: o */
    public final ArrayList f216147o;

    /* renamed from: p */
    public byte[] f216148p;

    public t(int i16, int i17) {
        this(i16, null, i17, false);
    }

    public static com.tencent.mm.plugin.emoji.model.v L(v53 v53Var) {
        Object[] array;
        if (v53Var == null) {
            return null;
        }
        com.tencent.mm.plugin.emoji.model.v vVar = new com.tencent.mm.plugin.emoji.model.v();
        vVar.f92223a = v53Var.f412251e;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = v53Var.f412252f;
        if (linkedList != null && !linkedList.isEmpty() && (array = linkedList.toArray()) != null && array.length > 0) {
            for (Object obj : array) {
                if (obj != null && (obj instanceof gg0)) {
                    gg0 gg0Var = (gg0) obj;
                    if (!x8.K0(gg0Var.f399871d)) {
                        pt1.i iVar = new pt1.i(gg0Var);
                        iVar.f330612k = Long.toString(v53Var.f412268y);
                        arrayList.add(iVar);
                    }
                }
            }
        }
        vVar.f92224b = arrayList;
        vVar.f92225c = v53Var.f412253g;
        vVar.f92226d = v53Var.f412255i;
        LinkedList linkedList2 = v53Var.f412263t;
        if (vVar.f92228f == null) {
            LinkedList linkedList3 = new LinkedList();
            vVar.f92228f = linkedList3;
            linkedList3.addAll(linkedList2);
        }
        vVar.f92227e = v53Var.f412259p;
        return vVar;
    }

    public final void K() {
        LinkedList linkedList;
        v53 v53VarM = M();
        if (v53VarM == null || (linkedList = v53VarM.f412252f) == null || linkedList.size() <= 0) {
            m2.s("MicroMsg.emoji.NetSceneGetEmotionList", "addSummaryList faild. response is null or emotion list is empty.", null);
        } else {
            this.f216147o.addAll(linkedList);
        }
    }

    public v53 M() {
        com.tencent.mm.modelbase.o oVar = this.f216139d;
        if (oVar == null) {
            return null;
        }
        return (v53) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216140e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216139d;
        u53 u53Var = (u53) oVar.f66620a.f66594a;
        byte[] bArr = this.f216148p;
        if (bArr != null) {
            u53Var.f411336d = j1.a(bArr);
        } else {
            u53Var.f411336d = new nh5();
        }
        byte[] bArr2 = this.f216144i;
        if (bArr2 != null) {
            u53Var.f411340h = j1.a(bArr2);
        } else {
            u53Var.f411340h = new nh5();
        }
        nh5 nh5Var = u53Var.f411336d;
        if (nh5Var != null) {
            nh5Var.toString();
        }
        int i16 = this.f216141f;
        u53Var.f411337e = i16;
        u53Var.f411338f = this.f216142g;
        u53Var.f411341i = this.f216145m;
        if (i16 == 7) {
            u53Var.f411339g = this.f216143h;
        }
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 411;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (this.f216141f == 8) {
            if (i17 == 0 && i18 == 0) {
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_DOWNLOAD_LONG, Long.valueOf(System.currentTimeMillis()));
            } else {
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_DOWNLOAD_LONG, Long.valueOf((System.currentTimeMillis() - 86400000) + 3600000));
            }
        }
        if (this.f216141f == 11) {
            if (i17 == 0 && i18 == 0) {
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_STORE_RECOMMEND_LAST_UPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
            } else {
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_STORE_RECOMMEND_LAST_UPDATE_TIME_LONG, Long.valueOf((System.currentTimeMillis() - 28800000) + 600000));
            }
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().e().O0(this.f216141f, M());
        }
        if (i17 != 0 && i17 != 4) {
            this.f216140e.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        nh5 nh5Var = ((v53) oVar.f66621b.f66604a).f412250d;
        if (nh5Var != null) {
            this.f216148p = j1.d(nh5Var);
        }
        if (this.f216141f == 8) {
            if (i18 == 0) {
                K();
                ((t0) t0.f344539d).g(new s(this));
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_DOWNLOAD_LONG, Long.valueOf(System.currentTimeMillis()));
            } else if (i18 == 2) {
                K();
                ((u53) oVar.f66620a.f66594a).f411336d = ((v53) oVar.f66621b.f66604a).f412250d;
                doScene(dispatcher(), this.f216140e);
            } else if (i18 == 3) {
                ArrayList arrayList = this.f216147o;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ((u53) oVar.f66620a.f66594a).f411336d = new nh5();
                doScene(dispatcher(), this.f216140e);
            }
        }
        int i19 = this.f216141f;
        if (i19 == 1 || i19 == 9) {
            com.tencent.mm.plugin.emoji.model.o oVarA = com.tencent.mm.plugin.emoji.model.o.a();
            String str2 = M().f412264u;
            if (!x8.D0(oVarA.f92194b, str2)) {
                oVarA.f92194b = str2;
                oVarA.b();
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_STORE_EXPT_CONFIG_STRING, str2);
                new EmojiStoreExptChangeEvent().e();
            }
        } else if (i19 == 5) {
            com.tencent.mm.plugin.emoji.model.o oVarA2 = com.tencent.mm.plugin.emoji.model.o.a();
            String str3 = M().f412264u;
            if (!x8.D0(oVarA2.f92193a, str3)) {
                oVarA2.f92193a = str3;
                oVarA2.b();
                rg0.j1.u().d().x(y2.USERINFO_EMOJI_STORE_EXPT_MAIN_TAB_CONFIG_STRING, str3);
                new EmojiStoreExptChangeEvent().e();
            }
        }
        this.f216140e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 100;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    public t(int i16, byte[] bArr, int i17, boolean z16) {
        this.f216144i = null;
        this.f216145m = null;
        this.f216146n = false;
        this.f216147o = new ArrayList();
        this.f216148p = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u53();
        lVar.f66575b = new v53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getemotionlist";
        lVar.f66577d = 411;
        lVar.f66578e = 210;
        lVar.f66579f = 1000000210;
        this.f216139d = lVar.a();
        this.f216148p = bArr;
        this.f216144i = null;
        this.f216141f = i16;
        this.f216142g = i17;
        this.f216146n = z16;
        m2.j("MicroMsg.emoji.NetSceneGetEmotionList", "NetSceneGetEmotionList: %s, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
    }
}
