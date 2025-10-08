package kf1;

import com.tencent.pigeon.ting.TingInsertedContentCallBack;

/* loaded from: classes14.dex */
public final class m implements w65.d {

    /* renamed from: d */
    public final /* synthetic */ n f289052d;

    public m(n nVar) {
        this.f289052d = nVar;
    }

    @Override // w65.d
    public void a(float f16) {
        TingInsertedContentCallBack tingInsertedContentCallBack = this.f289052d.f289055e;
        if (tingInsertedContentCallBack != null) {
            tingInsertedContentCallBack.onDialogChange(1 - f16, l.f289050d);
        }
    }

    @Override // w65.d
    public void b() {
        TingInsertedContentCallBack tingInsertedContentCallBack = this.f289052d.f289055e;
        if (tingInsertedContentCallBack != null) {
            tingInsertedContentCallBack.onDialogChange(0.0d, k.f289041d);
        }
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
    }
}
