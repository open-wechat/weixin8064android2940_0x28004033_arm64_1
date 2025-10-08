package u52;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import ld2.g2;
import nt0.kc;
import v52.f1;
import vi0.g0;
import wq4.b02;
import wq4.jp1;
import wq4.rz3;
import wq4.tz3;
import wq4.uz3;
import wq4.zg0;
import wq4.zx3;
import zb5.e0;

/* loaded from: classes9.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f370072a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderObject f370073b;

    /* renamed from: c, reason: collision with root package name */
    public final Surface f370074c;

    /* renamed from: d, reason: collision with root package name */
    public int f370075d;

    /* renamed from: e, reason: collision with root package name */
    public int f370076e;

    /* renamed from: f, reason: collision with root package name */
    public final String f370077f;

    /* renamed from: g, reason: collision with root package name */
    public FinderItem f370078g;

    /* renamed from: h, reason: collision with root package name */
    public final LifecycleScope f370079h;

    /* renamed from: i, reason: collision with root package name */
    public xh0.w f370080i;

    /* renamed from: j, reason: collision with root package name */
    public int f370081j;

    /* renamed from: k, reason: collision with root package name */
    public int f370082k;

    /* renamed from: l, reason: collision with root package name */
    public float f370083l;

    /* renamed from: m, reason: collision with root package name */
    public final qf f370084m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f370085n;

    /* renamed from: o, reason: collision with root package name */
    public y72.r f370086o;

    /* renamed from: p, reason: collision with root package name */
    public final di5.a f370087p;

    /* renamed from: q, reason: collision with root package name */
    public final di5.a f370088q;

    /* renamed from: r, reason: collision with root package name */
    public final di5.p f370089r;

    /* renamed from: s, reason: collision with root package name */
    public final di5.l f370090s;

    /* renamed from: t, reason: collision with root package name */
    public di5.p f370091t;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(Context context, FinderObject finderObject, Surface surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f370072a = context;
        this.f370073b = finderObject;
        this.f370074c = surface;
        this.f370075d = i16;
        this.f370076e = i17;
        String str = "ShowWindowPreviewManagerForWeApp";
        this.f370077f = "ShowWindowPreviewManagerForWeApp";
        this.f370079h = new LifecycleScope(str, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, 0, 4, null);
        this.f370084m = new qf(new View(context), 1, null, null, null, null, 48, null);
        this.f370085n = true;
        this.f370087p = new a0(this);
        this.f370088q = new y(this);
        this.f370089r = new z(this);
        this.f370090s = new x(this);
    }

    public static final void a(c0 c0Var, Intent intent) {
        String description;
        FinderItem finderItem = c0Var.f370078g;
        FinderObject finderObject = finderItem != null ? finderItem.getFinderObject() : null;
        String str = c0Var.f370077f;
        if (finderObject == null) {
            m2.e(str, "try enter live when finder object is null", null);
            return;
        }
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId();
        jp1 liveInfo = finderObject.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        String username = finderObject.getUsername();
        if (username == null) {
            username = "";
        }
        m2.j(str, "enter live with feedId:" + ah0.v.t(id6) + ", nonceId:" + objectNonceId + ", contextId:" + c0Var.f370072a, null);
        intent.putExtra("key_enter_live_param_visitor_enter_scene", 1);
        intent.putExtra("LAUNCH_WITH_ANIM", true);
        zx3 zx3Var = new zx3();
        zx3Var.set(0, Long.valueOf(id6));
        zx3Var.set(1, Long.valueOf(j16));
        zx3Var.set(2, objectNonceId);
        zx3Var.set(3, username);
        zx3Var.set(4, finderObject.getSessionBuffer());
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (description = objectDesc.getDescription()) == null) {
            description = "";
        }
        zx3Var.set(5, description);
        zx3Var.set(6, null);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        e0 e0Var = (e0) n0.c(e0.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((f1) e0Var).sa(context, intent, zx3Var, true, zg0Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(u52.c0 r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u52.c0.b(u52.c0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(String str, Map map) {
        m2.j(this.f370077f, "notify event " + str + ", params = " + map, null);
        map.put("event", str);
        di5.p pVar = this.f370091t;
        if (pVar != null) {
            String string = new lf0.g(map).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            pVar.invoke("playEvent", string);
        }
    }

    public final void d() {
        jp1 liveInfo;
        String string;
        rz3 rz3Var;
        String nickName;
        rz3 rz3Var2;
        jp1 liveInfo2;
        rz3 rz3Var3;
        com.tencent.mm.protobuf.g gVar;
        jp1 liveInfo3;
        jp1 liveInfo4;
        tz3 tz3Var;
        com.tencent.mm.protobuf.g gVar2;
        boolean z16 = this.f370085n;
        String str = this.f370077f;
        if (!z16) {
            m2.e(str, this + " try start play when platformview is inActive", null);
            return;
        }
        xh0.w wVar = this.f370080i;
        if (wVar != null && ((xh0.t) wVar).u()) {
            m2.e(str, this + " try start play when playing", null);
            return;
        }
        FinderItem finderItem = this.f370078g;
        if (finderItem == null || (liveInfo = finderItem.getFeedObject().getLiveInfo()) == null || (string = liveInfo.getString(3)) == null) {
            return;
        }
        sf2.f1 f1Var = new sf2.f1(finderItem);
        if (this.f370080i == null) {
            int iR = yh0.c.R(false);
            yh0.c cVar = new yh0.c(this.f370072a, (iR == 5 || iR == 6) ? 2 : 0, false);
            cVar.d(true);
            cVar.E(new p(this));
            g2 g2Var = g2.f297647a;
            String str2 = this.f370077f;
            FinderItem finderItem2 = this.f370078g;
            cVar.C(g2.c(g2Var, str2, true, finderItem2 != null ? finderItem2.getLiveInfo() : null, null, 0, 0, 56, null));
            cVar.K(0);
            cVar.G(xh0.y.f423707t, 19);
            this.f370084m.f102983x = this.f370090s;
            cVar.f423677f.f354646h = new q(this);
            m2.j(str, this + " create new player " + cVar, null);
            this.f370080i = cVar;
        }
        m2.j(str, this + " player " + this.f370080i + " start play, url = " + string, null);
        xh0.w wVar2 = this.f370080i;
        if (wVar2 != null) {
            Surface surface = this.f370074c;
            if (surface != null) {
                wVar2.n(surface, this.f370075d, this.f370076e);
            }
            g82.b bVar = g82.b.f236753a;
            FinderItem feedObject = f1Var.getFeedObject();
            if (feedObject == null || (liveInfo4 = feedObject.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo4.getCustom(23)) == null || (gVar2 = tz3Var.f411177m) == null) {
                rz3Var = null;
            } else {
                uz3 uz3Var = new uz3();
                uz3Var.parseFrom(gVar2.g());
                rz3Var = uz3Var.f412116f;
            }
            String strA = bVar.a(string, rz3Var);
            String strD = g0.f381988a.d(strA);
            String str3 = strD == null ? "" : strD;
            FinderItem feedObject2 = f1Var.getFeedObject();
            if (feedObject2 == null || (nickName = feedObject2.getNickName()) == null) {
                nickName = "NULL";
            }
            String str4 = nickName;
            FinderItem feedObject3 = f1Var.getFeedObject();
            long j16 = (feedObject3 == null || (liveInfo3 = feedObject3.getLiveInfo()) == null) ? 0L : liveInfo3.getLong(0);
            long itemId = f1Var.getItemId();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            FinderItem feedObject4 = f1Var.getFeedObject();
            xh0.g0 g0Var = new xh0.g0(str3, str4, j16, itemId, jElapsedRealtime, feedObject4 != null ? feedObject4.getLiveInfo() : null);
            xh0.t tVar = (xh0.t) wVar2;
            tVar.H(g0Var);
            tVar.D(true);
            int i16 = this.f370075d;
            int i17 = this.f370076e;
            this.f370075d = i16;
            this.f370076e = i17;
            xh0.w wVar3 = this.f370080i;
            if (wVar3 != null) {
                wVar3.r(i16, i17);
            }
            FinderItem feedObject5 = f1Var.getFeedObject();
            if (feedObject5 == null || (liveInfo2 = feedObject5.getLiveInfo()) == null) {
                rz3Var2 = null;
            } else {
                tz3 tz3Var2 = (tz3) liveInfo2.getCustom(23);
                if (tz3Var2 == null || (gVar = tz3Var2.f411177m) == null) {
                    rz3Var3 = null;
                } else {
                    uz3 uz3Var2 = new uz3();
                    uz3Var2.parseFrom(gVar.g());
                    rz3Var3 = uz3Var2.f412116f;
                }
                rz3Var2 = rz3Var3;
            }
            long itemId2 = f1Var.getItemId();
            jp1 liveInfo5 = f1Var.getFeedObject().getLiveInfo();
            long j17 = liveInfo5 != null ? liveInfo5.getLong(0) : 0L;
            b02 b02Var = new b02();
            b02Var.set(0, "");
            b02Var.set(3, Long.valueOf(itemId2));
            b02Var.set(4, Long.valueOf(j17));
            b02Var.set(1, "WeApp_" + kc.c());
            b02Var.set(5, 0);
            xh0.w.A(wVar2, strA, 1, rz3Var2, b02Var, false, 16, null);
        }
    }
}
