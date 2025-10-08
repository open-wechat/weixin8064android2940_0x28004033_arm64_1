package gq2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes10.dex */
public class a extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ b f255359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f255359c = bVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f255359c.f200444c.putString("pwd", (String) objArr[0]);
        m2.j("MicroMsg.FingerPrintAuthProcess", "this is onNext", null);
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
