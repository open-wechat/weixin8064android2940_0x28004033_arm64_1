package x72;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class l extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f421223m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f421224n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(x72.l r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof x72.j
            if (r0 == 0) goto L16
            r0 = r8
            x72.j r0 = (x72.j) r0
            int r1 = r0.f421217h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f421217h = r1
            goto L1b
        L16:
            x72.j r0 = new x72.j
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f421215f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f421217h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r7 = r0.f421214e
            java.lang.Object r6 = r0.f421213d
            x72.l r6 = (x72.l) r6
            goto L35
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
        L38:
            if (r7 <= 0) goto L57
            android.widget.TextView r8 = r6.f421224n
            if (r8 != 0) goto L3f
            goto L46
        L3f:
            java.lang.String r2 = java.lang.String.valueOf(r7)
            r8.setText(r2)
        L46:
            int r7 = r7 + (-1)
            r0.f421213d = r6
            r0.f421214e = r7
            r0.f421217h = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.j1.b(r4, r0)
            if (r8 != r1) goto L38
            goto L59
        L57:
            oh5.f0 r1 = oh5.f0.f319900a
        L59:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x72.l.N3(x72.l, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        View viewF3 = F3(R.id.qf7);
        ViewGroup viewGroup = viewF3 instanceof ViewGroup ? (ViewGroup) viewF3 : null;
        this.f421223m = viewGroup;
        this.f421224n = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.qdz) : null;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f421223m = null;
        this.f421224n = null;
    }
}
