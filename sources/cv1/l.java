package cv1;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;
import oh5.f0;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f206408d;

    /* renamed from: e */
    public final /* synthetic */ Context f206409e;

    /* renamed from: f */
    public final /* synthetic */ CharSequence f206410f;

    /* renamed from: g */
    public final /* synthetic */ boolean f206411g;

    /* renamed from: h */
    public final /* synthetic */ int f206412h;

    /* renamed from: i */
    public final /* synthetic */ DialogInterface.OnCancelListener f206413i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, Context context, CharSequence charSequence, boolean z16, int i16, DialogInterface.OnCancelListener onCancelListener) {
        super(0);
        this.f206408d = mVar;
        this.f206409e = context;
        this.f206410f = charSequence;
        this.f206411g = z16;
        this.f206412h = i16;
        this.f206413i = onCancelListener;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f206408d;
        r3 r3Var = mVar.f206414a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        mVar.f206414a = r3.g(this.f206409e, this.f206410f, this.f206411g, this.f206412h, this.f206413i);
        return f0.f319900a;
    }
}
