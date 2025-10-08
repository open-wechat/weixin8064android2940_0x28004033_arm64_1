package f74;

import com.tencent.pigeon.ting.TingInsertedContentCallBack;

/* loaded from: classes14.dex */
public final class n0 implements w65.d {

    /* renamed from: d */
    public final /* synthetic */ p0 f226850d;

    public n0(p0 p0Var) {
        this.f226850d = p0Var;
    }

    @Override // w65.d
    public void a(float f16) {
        TingInsertedContentCallBack tingInsertedContentCallBack = this.f226850d.f226894e;
        if (tingInsertedContentCallBack != null) {
            tingInsertedContentCallBack.onDialogChange(1 - f16, m0.f226835d);
        }
    }

    @Override // w65.d
    public void b() {
        TingInsertedContentCallBack tingInsertedContentCallBack = this.f226850d.f226894e;
        if (tingInsertedContentCallBack != null) {
            tingInsertedContentCallBack.onDialogChange(0.0d, l0.f226812d);
        }
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
    }
}
