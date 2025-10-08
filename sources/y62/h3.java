package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class h3 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f430794m;

    /* renamed from: n, reason: collision with root package name */
    public zk2.s5 f430795n;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.j0 f430796o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f430797p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430794m = "FinderLiveShoppingQuestionController";
        this.f430796o = new androidx.lifecycle.j0(null);
        this.f430797p = new androidx.lifecycle.j0(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N3() {
        /*
            r5 = this;
            md2.k4 r0 = md2.k4.f304092a
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r1 = r5.getStore()
            tb2.e r1 = r1.getLiveRoomData()
            boolean r0 = r0.C1(r1)
            r1 = 0
            if (r0 != 0) goto L64
            java.lang.Class<zd2.e0> r0 = zd2.e0.class
            androidx.lifecycle.c1 r0 = r5.business(r0)
            zd2.e0 r0 = (zd2.e0) r0
            androidx.lifecycle.j0 r0 = r0.f443734m
            java.lang.Object r0 = r0.getValue()
            wq4.kg1 r0 = (wq4.kg1) r0
            java.lang.Class<y62.ju> r2 = y62.ju.class
            r3 = 1
            if (r0 == 0) goto L2e
            int r0 = r0.getInteger(r1)
            int r4 = xb5.v.f422314a
            if (r0 != 0) goto L41
        L2e:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r2)
            y62.ju r0 = (y62.ju) r0
            if (r0 == 0) goto L3c
            boolean r0 = r0.f431044s
            if (r0 != 0) goto L3c
            r0 = r3
            goto L3d
        L3c:
            r0 = r1
        L3d:
            if (r0 == 0) goto L41
            r0 = r3
            goto L42
        L41:
            r0 = r1
        L42:
            if (r0 == 0) goto L64
            java.lang.Class<zd2.c6> r0 = zd2.c6.class
            androidx.lifecycle.c1 r0 = r5.business(r0)
            zd2.c6 r0 = (zd2.c6) r0
            boolean r0 = r0.f443648i
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r0 = r5.controller(r2)
            y62.ju r0 = (y62.ju) r0
            if (r0 == 0) goto L60
            boolean r0 = r0.S3()
            if (r0 != r3) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = r1
        L61:
            if (r0 == 0) goto L64
            r1 = r3
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.h3.N3():boolean");
    }

    public final CheckBox O3() {
        View viewQ3 = Q3();
        if (viewQ3 != null) {
            return (CheckBox) viewQ3.findViewById(R.id.btf);
        }
        return null;
    }

    public final View P3() {
        View viewR3 = R3();
        if (viewR3 != null) {
            return viewR3.findViewById(R.id.rfm);
        }
        return null;
    }

    public final View Q3() {
        View viewR3 = R3();
        if (viewR3 != null) {
            return viewR3.findViewById(R.id.rgd);
        }
        return null;
    }

    public final View R3() {
        com.tencent.mm.plugin.finder.live.plugin.nr nrVar = (com.tencent.mm.plugin.finder.live.plugin.nr) E3(com.tencent.mm.plugin.finder.live.plugin.nr.class);
        if (nrVar != null) {
            return nrVar.f3734d;
        }
        return null;
    }

    public final boolean S3() {
        if (!N3()) {
            return false;
        }
        CheckBox checkBoxO3 = O3();
        return checkBoxO3 != null && checkBoxO3.isChecked();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430795n = null;
    }
}
