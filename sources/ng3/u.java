package ng3;

import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;

/* loaded from: classes13.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTopicFlowView f311183d;

    public u(BizProfileTopicFlowView bizProfileTopicFlowView) {
        this.f311183d = bizProfileTopicFlowView;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0014  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r5 = this;
            com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView r0 = r5.f311183d
            ng3.s r1 = r0.presenter
            r2 = 0
            if (r1 == 0) goto L14
            java.util.ArrayList r1 = r1.f311179d
            if (r1 == 0) goto L14
            boolean r1 = r1.isEmpty()
            r3 = 1
            r1 = r1 ^ r3
            if (r1 != r3) goto L14
            goto L15
        L14:
            r3 = r2
        L15:
            if (r3 == 0) goto L6c
            r1 = 2131304217(0x7f091f19, float:1.822657E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            if (r1 == 0) goto L75
            pp2.pa r3 = r0.layoutManager
            if (r3 == 0) goto L58
            ng3.s r4 = r0.presenter
            if (r4 == 0) goto L33
            java.util.ArrayList r4 = r4.f311179d
            if (r4 == 0) goto L33
            int r4 = r4.size()
            goto L34
        L33:
            r4 = r2
        L34:
            com.tencent.mm.plugin.finder.profile.FlowLayoutManager r3 = (com.tencent.mm.plugin.finder.profile.FlowLayoutManager) r3
            int r3 = r3.o(r2)
            if (r4 <= r3) goto L3f
            r1.setVisibility(r2)
        L3f:
            r2 = 2131304216(0x7f091f18, float:1.8226568E38)
            android.view.View r2 = r1.findViewById(r2)
            com.tencent.mm.ui.widget.imageview.WeImageView r2 = (com.tencent.mm.ui.widget.imageview.WeImageView) r2
            ng3.v r3 = new ng3.v
            r3.<init>(r0, r2)
            r0.setOnClickListener(r3)
            ng3.w r3 = new ng3.w
            r3.<init>(r2)
            r0.setOnTouchListener(r3)
        L58:
            android.content.Context r0 = r0.getContext()
            r2 = 20
            int r0 = is4.a.b(r0, r2)
            yi1.e r2 = yi1.e.f437041a
            android.view.ViewParent r3 = r1.getParent()
            r2.b(r3, r1, r0, r0)
            goto L75
        L6c:
            pp2.pa r0 = r0.layoutManager
            if (r0 != 0) goto L71
            goto L75
        L71:
            com.tencent.mm.plugin.finder.profile.FlowLayoutManager r0 = (com.tencent.mm.plugin.finder.profile.FlowLayoutManager) r0
            r0.f116384q = r2
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ng3.u.run():void");
    }
}
