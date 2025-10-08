package r54;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import p64.x1;

/* loaded from: classes10.dex */
public final class s extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f342587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f342588b;

    public s(a0 a0Var, String str) {
        this.f342587a = a0Var;
        this.f342588b = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        x1 x1Var;
        kotlin.jvm.internal.o.g(view, "view");
        a0 a0Var = this.f342587a;
        String str = a0Var.f342459v1;
        LongTextView longTextView = a0Var.f342489g;
        if (longTextView != null) {
            longTextView.getTextviewSuffixWrapper();
        }
        if (z16) {
            String str2 = this.f342588b;
            if ((str2 == null || str2.length() == 0) || (x1Var = a0Var.H1) == null) {
                return;
            }
            if (!x1Var.f325484e) {
                x1Var.f325490k = new r(a0Var, view, x1Var);
            } else {
                String str3 = a0Var.f342459v1;
                a0Var.P(x1Var.f325483d);
            }
        }
    }
}
