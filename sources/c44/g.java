package c44;

import android.view.View;
import androidx.recyclerview.widget.h3;

/* loaded from: classes9.dex */
public final class g implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f19545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f19546e;

    public g(h hVar, h3 h3Var) {
        this.f19545d = hVar;
        this.f19546e = h3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onLongClick(android.view.View r10) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$2"
            java.lang.String r1 = "android/view/View$OnLongClickListener"
            java.lang.String r2 = "onLongClick"
            java.lang.String r3 = "(Landroid/view/View;)Z"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r10)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r9
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            c44.h r0 = r9.f19545d
            android.content.Context r1 = r0.getContext()
            boolean r2 = r1 instanceof android.app.Activity
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4b
            android.app.Activity r1 = (android.app.Activity) r1
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r1 = r1.findViewById(r2)
            if (r1 == 0) goto L4b
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r1.getGlobalVisibleRect(r2)
            int r1 = r2.left
            if (r1 <= 0) goto L4b
            r1 = r6
            goto L4c
        L4b:
            r1 = r7
        L4c:
            if (r1 == 0) goto L5d
            java.lang.String r2 = "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$2"
            java.lang.String r3 = "android/view/View$OnLongClickListener"
            java.lang.String r4 = "onLongClick"
            java.lang.String r5 = "(Landroid/view/View;)Z"
            r0 = 0
            r1 = r9
            ie0.a.i(r0, r1, r2, r3, r4, r5)
            return r7
        L5d:
            androidx.recyclerview.widget.h3 r1 = r9.f19546e
            int r1 = r1.getAdapterPosition()
            if (r1 < 0) goto Lb6
            c44.k r2 = r0.getViewModel()
            java.util.List r2 = r2.f19559d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r2 = r2.size()
            if (r1 < r2) goto L74
            goto Lb6
        L74:
            r2 = 2131302227(0x7f091753, float:1.8222534E38)
            java.lang.Object r2 = r10.getTag(r2)
            o55.r r2 = (o55.r) r2
            boolean r3 = r0.a(r1)
            c44.e r4 = new c44.e
            r4.<init>(r3)
            c44.f r5 = new c44.f
            r5.<init>(r3, r0, r1)
            if (r2 == 0) goto La7
            c44.d r1 = new c44.d
            r1.<init>(r0)
            r2.L = r1
            c44.b r0 = r0.getCallback()
            com.tencent.mm.plugin.taskbar.ui.TaskBarView r0 = (com.tencent.mm.plugin.taskbar.ui.TaskBarView) r0
            r0.f162643z2 = r6
            r7 = 0
            r8 = 0
            r0 = r2
            r1 = r10
            r2 = r4
            r3 = r5
            r4 = r7
            r5 = r8
            r0.h(r1, r2, r3, r4, r5)
        La7:
            java.lang.String r2 = "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$2"
            java.lang.String r3 = "android/view/View$OnLongClickListener"
            java.lang.String r4 = "onLongClick"
            java.lang.String r5 = "(Landroid/view/View;)Z"
            r0 = 1
            r1 = r9
            ie0.a.i(r0, r1, r2, r3, r4, r5)
            return r6
        Lb6:
            java.lang.String r2 = "com/tencent/mm/plugin/taskbar/ui/section/TaskBarSectionBaseView$configItemViewHolderOnBind$1$2"
            java.lang.String r3 = "android/view/View$OnLongClickListener"
            java.lang.String r4 = "onLongClick"
            java.lang.String r5 = "(Landroid/view/View;)Z"
            r0 = 0
            r1 = r9
            ie0.a.i(r0, r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: c44.g.onLongClick(android.view.View):boolean");
    }
}
