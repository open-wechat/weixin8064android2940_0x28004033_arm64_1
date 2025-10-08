package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class j extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f281360c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281360c = qVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        q qVar = this.f281360c;
        qVar.f200444c.putString("key_name", str);
        qVar.f200444c.putString("key_indentity", str2);
        this.f390011b.d(new km4.a(str, str2, qVar.f200444c.getString("KEY_SESSION_KEY"), qVar.f200444c.getString("key_bank_type")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof km4.a;
        q qVar = this.f281360c;
        if (z16) {
            km4.a aVar = (km4.a) n1Var;
            qVar.f200444c.putString("KEY_SESSION_KEY", aVar.f291522e);
            qVar.f200444c.putString("key_mobile", aVar.f291525h);
            qVar.f200444c.putBoolean("key_need_bind_deposit", aVar.f291523f);
            qVar.f200444c.putBoolean("key_is_bank_user", aVar.f291524g);
        }
        qVar.o(this.f390010a, 0, qVar.f200444c);
        return true;
    }
}
