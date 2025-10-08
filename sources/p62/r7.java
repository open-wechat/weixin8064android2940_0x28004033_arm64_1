package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r7 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f325104d;

    public r7(l8 l8Var) {
        this.f325104d = l8Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        l8 l8Var = this.f325104d;
        l8Var.U3().setIconColor(l8Var.getContext().getResources().getColor(R.color.aby));
    }
}
