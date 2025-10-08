package i72;

import android.view.ViewGroup;
import cc2.p8;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.w7;
import wq4.ej1;
import wq4.v61;
import y62.xu;
import zd2.d4;

/* loaded from: classes.dex */
public final class v3 extends d72.b {

    /* renamed from: m */
    public w7 f267978m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N3() {
        /*
            r7 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r7.business(r0)
            zd2.d4 r1 = (zd2.d4) r1
            boolean r1 = r1.F
            r2 = 1
            if (r1 != 0) goto Le
            return r2
        Le:
            java.lang.Class<yt4.n0> r1 = yt4.n0.class
            bv4.m r1 = bv4.n0.c(r1)
            yt4.n0 r1 = (yt4.n0) r1
            yt4.h0 r3 = yt4.h0.LOCAION
            yt4.g0 r4 = yt4.g0.f439604o
            yt4.e1 r1 = (yt4.e1) r1
            boolean r1 = r1.sa(r3, r4)
            java.lang.Class<h70.j> r3 = h70.j.class
            bv4.m r4 = bv4.n0.c(r3)
            h70.j r4 = (h70.j) r4
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            g70.f r4 = (g70.f) r4
            r4.getClass()
            java.lang.String r4 = "android.permission.ACCESS_FINE_LOCATION"
            r6 = 0
            boolean r4 = pp4.u.d(r5, r4, r6)
            if (r4 != 0) goto L50
            bv4.m r3 = bv4.n0.c(r3)
            h70.j r3 = (h70.j) r3
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
            g70.f r3 = (g70.f) r3
            r3.getClass()
            java.lang.String r3 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r3 = pp4.u.d(r4, r3, r6)
            if (r3 == 0) goto L4e
            goto L50
        L4e:
            r3 = r6
            goto L51
        L50:
            r3 = r2
        L51:
            if (r1 == 0) goto L57
            if (r3 == 0) goto L57
            r1 = r2
            goto L58
        L57:
            r1 = r6
        L58:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "checkLBSEnable hadPermission: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r4 = 0
            java.lang.String r5 = "VoiceRoomController"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r4)
            if (r1 != 0) goto L77
            androidx.lifecycle.c1 r0 = r7.business(r0)
            zd2.d4 r0 = (zd2.d4) r0
            r0.F = r6
            return r6
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.v3.N3():boolean");
    }

    public final void O3(int i16, boolean z16, di5.p pVar) {
        p8 p8Var;
        xu xuVar = (xu) controller(xu.class);
        if (xuVar == null || (p8Var = xuVar.f432198q) == null) {
            return;
        }
        p8Var.i(i16, z16, ((zd2.v0) business(zd2.v0.class)).W4(), pVar);
    }

    public void P3(String cityText, String scene) {
        kotlin.jvm.internal.o.g(cityText, "cityText");
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "modifyCityShow cityText: " + cityText + " scene: " + scene, null);
        ld2.u.d(this, null, null, new s3(this, cityText, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        ej1 ej1Var;
        super.onLiveStart(v61Var);
        ((zd2.v0) business(zd2.v0.class)).f444182m3 = ah0.v.z((v61Var == null || (ej1Var = (ej1) v61Var.getCustom(68)) == null) ? 0L : ej1Var.getLong(0), 16384);
        com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "isMultiVoiceRoomLive: " + ((zd2.x0) business(zd2.x0.class)).O3() + " enableShowLiveLocationSwitch: " + ((zd2.v0) business(zd2.v0.class)).f444182m3, null);
        if (((zd2.x0) business(zd2.x0.class)).O3() && ((zd2.v0) business(zd2.v0.class)).f444182m3) {
            ((d4) business(d4.class)).F = ah0.v.y(((zd2.v0) business(zd2.v0.class)).f444195p, 134217728);
            com.tencent.mm.sdk.platformtools.m2.j("VoiceRoomController", "isAnchorEnableShowLbsLocation: " + ((d4) business(d4.class)).F + " getContext: " + B3(), null);
            N3();
            if (((d4) business(d4.class)).F) {
                if (this.f267978m == null) {
                    this.f267978m = new w7(B3(), this);
                }
                w7 w7Var = this.f267978m;
                if (w7Var != null) {
                    w7Var.T(false);
                }
            } else {
                P3("", "LiveStartDefaultClose");
            }
            ld2.u.p(this, null, null, new u3(this, null), 3, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f267978m = null;
    }
}
