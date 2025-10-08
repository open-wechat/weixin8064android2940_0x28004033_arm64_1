package fr;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.c4;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class j extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public c4 f232876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.ui.widget.dialog.c4 I3() {
        /*
            r3 = this;
            com.tencent.mm.ui.widget.dialog.c4 r0 = r3.f232876d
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
            r3.f232876d = r0
        L30:
            com.tencent.mm.ui.widget.dialog.c4 r0 = r3.f232876d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.j.I3():com.tencent.mm.ui.widget.dialog.c4");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        c4 c4Var = this.f232876d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        this.f232876d = null;
    }
}
