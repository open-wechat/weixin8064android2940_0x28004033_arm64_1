package r54;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.LongTextView;

/* loaded from: classes10.dex */
public final class c0 implements p64.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f342475a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f342476b;

    public c0(View view, e1 e1Var) {
        this.f342475a = view;
        this.f342476b = e1Var;
    }

    @Override // p64.g1
    public void onChange(int i16) {
        e1 e1Var = this.f342476b;
        LongTextView longTextView = e1Var.f342489g;
        if (longTextView != null) {
            longTextView.f163510r = null;
        }
        e1Var.P(i16);
    }
}
