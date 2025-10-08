package q53;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.s1;
import com.tencent.mm.network.l0;
import com.tencent.mm.plugin.webwx.ui.WebWXUnlockUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import q51.x1;
import rd5.t0;
import wk4.p0;
import wk4.q0;
import wq4.ea3;
import wq4.fa3;
import wq4.gu3;

/* loaded from: classes7.dex */
public class i extends n1 implements l0 {

    /* renamed from: g */
    public static String f333328g = null;

    /* renamed from: h */
    public static String f333329h = null;

    /* renamed from: i */
    public static ArrayList f333330i = null;

    /* renamed from: m */
    public static int f333331m = 0;

    /* renamed from: n */
    public static int f333332n = -1;

    /* renamed from: o */
    public static int f333333o = 0;

    /* renamed from: p */
    public static int f333334p = 0;

    /* renamed from: q */
    public static int f333335q = 0;

    /* renamed from: r */
    public static volatile boolean f333336r = true;

    /* renamed from: s */
    public static final List f333337s = new ArrayList();

    /* renamed from: t */
    public static z40.j f333338t = null;

    /* renamed from: d */
    public u0 f333339d;

    /* renamed from: e */
    public final int f333340e;

    /* renamed from: f */
    public final j f333341f;

    public i(int i16) {
        this.f333340e = 0;
        this.f333341f = null;
        f333331m = i16;
    }

    public static void K(final k kVar, final s1 s1Var) {
        if (kVar == null || s1Var == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(kVar.f400920n);
        int i16 = s1Var.f67267d;
        m2.j("MicroMsg.NetSceneGetOnlineInfo", "changeDeviceAutoLogin iconType:%s, setting:%s", numValueOf, Integer.valueOf(i16));
        com.tencent.mm.protobuf.g gVar = kVar.f400914e;
        int i17 = kVar.f400919m;
        com.tencent.mm.modelsimple.k[] kVarArr = com.tencent.mm.modelsimple.k.f67217d;
        new com.tencent.mm.modelsimple.g(gVar, i17, 1, i16).j().i(new a65.a() { // from class: q53.i$$a
            @Override // a65.a
            public final Object call(Object obj) {
                s1 s1Var2 = s1Var;
                k kVar2 = kVar;
                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                m2.j("MicroMsg.NetSceneGetOnlineInfo", "changeDeviceAutoLogin errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
                if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                    return null;
                }
                co.a.makeText(a3.f181960a, R.string.ghy, 0).show();
                if (s1Var2 == s1.f67264e) {
                    kVar2.L = true;
                } else {
                    kVar2.L = false;
                }
                ((t0) t0.f344539d).B(new i$$c());
                return null;
            }
        });
    }

    public static void L(final k kVar, final gu3 gu3Var) {
        if (kVar == null || gu3Var == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(kVar.f400920n);
        int i16 = gu3Var.f400300d;
        m2.j("MicroMsg.NetSceneGetOnlineInfo", "changeKeepLoggedIn iconType:%s, setting:%s", numValueOf, Integer.valueOf(i16));
        com.tencent.mm.protobuf.g gVar = kVar.f400914e;
        int i17 = kVar.f400919m;
        com.tencent.mm.modelsimple.k[] kVarArr = com.tencent.mm.modelsimple.k.f67217d;
        new com.tencent.mm.modelsimple.g(gVar, i17, 2, i16).j().i(new a65.a() { // from class: q53.i$$b
            @Override // a65.a
            public final Object call(Object obj) {
                gu3 gu3Var2 = gu3Var;
                k kVar2 = kVar;
                com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
                m2.j("MicroMsg.NetSceneGetOnlineInfo", "changeKeepLoggedIn errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
                if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                    return null;
                }
                co.a.makeText(a3.f181960a, R.string.mtf, 0).show();
                if (gu3Var2 == gu3.kKeepLoggedInDisabled) {
                    kVar2.N = true;
                } else {
                    kVar2.N = false;
                }
                ((t0) t0.f344539d).B(new i$$d());
                return null;
            }
        });
    }

    public static k M() {
        ArrayList arrayList = f333330i;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return (k) f333330i.get(0);
    }

    public static ArrayList N() {
        ArrayList arrayList = f333330i;
        return arrayList != null ? arrayList : new ArrayList();
    }

    public static boolean O() {
        k kVar;
        Iterator it = N().iterator();
        while (true) {
            if (!it.hasNext()) {
                kVar = null;
                break;
            }
            kVar = (k) it.next();
            if (!kVar.G && kVar.f333346J) {
                break;
            }
        }
        return kVar != null;
    }

    public static void P(l lVar) {
        List list = f333337s;
        synchronized (list) {
            ((ArrayList) list).add(lVar);
        }
        if (f333336r) {
            Q();
        }
    }

    public static void Q() {
        ArrayList arrayList;
        List list = f333337s;
        synchronized (list) {
            arrayList = new ArrayList(list);
            ((ArrayList) list).clear();
        }
        boolean zO = O();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p0 p0Var = (p0) ((l) it.next());
            p0Var.getClass();
            if (zO) {
                Intent intent = new Intent(a3.f181960a, (Class<?>) WebWXUnlockUI.class);
                intent.setFlags(872415232);
                intent.putExtra("deviceName", p0Var.f393240a);
                intent.putExtra("lockDevice", p0Var.f393241b);
                intent.putExtra("uuid", p0Var.f393242c);
                intent.putExtra("unlockTitle", q0.f393243d);
                Context context = a3.f181960a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/webwx/model/StatusNotifyMsgExtension$2", "onOnlineInfoReady", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/webwx/model/StatusNotifyMsgExtension$2", "onOnlineInfoReady", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        f333336r = false;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ea3 ea3Var = new ea3();
        ea3Var.f398066d = k2.d();
        ea3Var.f398069g = this.f333340e;
        lVar.f66574a = ea3Var;
        lVar.f66575b = new fa3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getonlineinfo";
        lVar.f66577d = x1.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f333339d = u0Var;
        return dispatch(sVar, lVar.a(), this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x1.CTRL_INDEX;
    }

    /* JADX WARN: Removed duplicated region for block: B:471:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x04ec  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r24, int r25, int r26, java.lang.String r27, com.tencent.mm.network.v0 r28, byte[] r29) {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q53.i.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }

    public i(int i16, int i17, j jVar) {
        this.f333340e = 0;
        this.f333341f = null;
        f333331m = i16;
        this.f333340e = i17;
        this.f333341f = jVar;
    }
}
