package d35;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class o extends ob3.a {

    /* renamed from: d */
    public com.tencent.mm.ui.widget.dialog.c4 f207935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.ui.widget.dialog.c4 I3() {
        /*
            r3 = this;
            com.tencent.mm.ui.widget.dialog.c4 r0 = r3.f207935d
            r1 = 1
            if (r0 == 0) goto L11
            r2 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.isShowing()
            if (r0 != 0) goto Lf
            r2 = r1
        Lf:
            if (r2 == 0) goto L30
        L11:
            androidx.appcompat.app.AppCompatActivity r0 = r3.getActivity()
            int r2 = com.tencent.mm.ui.widget.dialog.c4.f198366n
            com.tencent.mm.ui.widget.dialog.b4 r2 = new com.tencent.mm.ui.widget.dialog.b4
            r2.<init>(r0)
            r0 = 2131756357(0x7f100545, float:1.914362E38)
            java.lang.String r0 = r3.getString(r0)
            r2.f198353c = r0
            r0 = 2
            r2.f198357g = r0
            r2.f198355e = r1
            com.tencent.mm.ui.widget.dialog.c4 r0 = r2.c()
            r3.f207935d = r0
        L30:
            com.tencent.mm.ui.widget.dialog.c4 r0 = r3.f207935d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d35.o.I3():com.tencent.mm.ui.widget.dialog.c4");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.f207935d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        this.f207935d = null;
    }
}
