package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class g extends hb implements c8 {

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f430690p;

    /* renamed from: q, reason: collision with root package name */
    public final HashSet f430691q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430690p = new androidx.lifecycle.j0();
        this.f430691q = new HashSet();
    }

    @Override // y62.c8
    public void R2() {
        Y3("autoDismiss", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y3(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "dismissBubble: source="
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ", onViewUnMount="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CreateNextNoticeGuide"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            androidx.lifecycle.j0 r0 = r3.f430690p
            if (r5 == 0) goto L39
            android.view.View r5 = r3.S3(r3)
            r1 = 0
            if (r5 == 0) goto L2e
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L2e
            r1 = 1
        L2e:
            if (r1 != 0) goto L31
            goto L39
        L31:
            java.lang.Object r5 = r0.getValue()
            r0.setValue(r5)
            goto L3c
        L39:
            r0.setValue(r2)
        L3c:
            r3.O3(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.g.Y3(java.lang.String, boolean):void");
    }

    @Override // y62.c8
    public String getTag() {
        return "CreateNextNoticeGuide";
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f430690p.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new a(this));
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        Y3("onViewUnmount", true);
        super.onViewUnmount(pluginLayout);
    }
}
