package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class i extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f281359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281359c = qVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        q qVar = this.f281359c;
        qVar.f200444c.putString("key_pwd1", (String) objArr[0]);
        String str = (String) objArr[0];
        Object obj = objArr[1];
        this.f390011b.d(new km4.b(str, obj != null ? x8.D1((String) obj, 0) : 0, qVar.f200444c.getString("key_bank_type")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof km4.b;
        q qVar = this.f281359c;
        if (z16) {
            km4.b bVar = (km4.b) n1Var;
            qVar.f200444c.putString("KEY_SESSION_KEY", bVar.f291526d);
            qVar.f200444c.putString("key_pre_name", bVar.f291527e);
            qVar.f200444c.putString("key_pre_indentity", bVar.f291528f);
            qVar.f200444c.putBoolean("key_has_indentity_info", bVar.f291529g);
        }
        qVar.o(this.f390010a, 0, qVar.f200444c);
        return true;
    }
}
