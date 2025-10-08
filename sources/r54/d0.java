package r54;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;
import p64.x1;

/* loaded from: classes10.dex */
public final class d0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f342480a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LongTextView f342481b;

    public d0(e1 e1Var, LongTextView longTextView) {
        this.f342480a = e1Var;
        this.f342481b = longTextView;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        x1 textviewSuffixWrapper;
        kotlin.jvm.internal.o.g(view, "view");
        e1 e1Var = this.f342480a;
        LongTextView longTextView = e1Var.f342489g;
        if (longTextView != null) {
            longTextView.getTextviewSuffixWrapper();
        }
        if (!z16 || (textviewSuffixWrapper = this.f342481b.getTextviewSuffixWrapper()) == null) {
            return;
        }
        if (textviewSuffixWrapper.f325484e) {
            e1Var.P(textviewSuffixWrapper.f325483d);
            return;
        }
        LongTextView longTextView2 = e1Var.f342489g;
        if (longTextView2 != null) {
            longTextView2.setFullTextLineCountChangeListener(new c0(view, e1Var));
        }
    }
}
