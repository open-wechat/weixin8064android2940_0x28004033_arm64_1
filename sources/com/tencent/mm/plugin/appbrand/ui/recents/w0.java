package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;

/* loaded from: classes8.dex */
public class w0 extends o55.r {

    /* renamed from: l1 */
    public final /* synthetic */ c1 f84940l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var, Context context) {
        super(context);
        this.f84940l1 = c1Var;
    }

    @Override // o55.r
    public boolean n(int i16, int i17) {
        c1 c1Var = this.f84940l1;
        if (c1Var.itemView.getParent() != null) {
            c1Var.itemView.getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.n(i16, i17);
    }

    @Override // o55.r, android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        c1 c1Var = this.f84940l1;
        if (c1Var.itemView.getParent() != null) {
            c1Var.itemView.getParent().requestDisallowInterceptTouchEvent(false);
        }
        super.onDismiss();
    }
}
