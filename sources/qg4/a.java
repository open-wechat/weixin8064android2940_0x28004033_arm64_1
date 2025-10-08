package qg4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_payu.security_question.model.PayUSecurityQuestion;
import com.tencent.mm.ui.MMActivity;
import w95.b0;
import w95.g;

/* loaded from: classes10.dex */
public class a extends g {

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f336927c;

    public a(MMActivity mMActivity, b0 b0Var, Bundle bundle) {
        super(mMActivity, b0Var);
        this.f336927c = bundle;
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        this.f390011b.a(new c(this.f336927c.getString("payu_reference")), true);
        return true;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Bundle bundle = this.f336927c;
        PayUSecurityQuestion payUSecurityQuestion = (PayUSecurityQuestion) bundle.getParcelable("key_security_question");
        this.f390011b.a(new b(bundle.getString("payu_reference"), payUSecurityQuestion.f171239d, bundle.getString("key_question_answer")), true);
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof c;
        Bundle bundle = this.f336927c;
        if (z16 && i16 == 0 && i17 == 0) {
            c cVar = (c) n1Var;
            bundle.putParcelable("key_security_question", new PayUSecurityQuestion(cVar.f336930d, cVar.f336931e));
            return false;
        }
        if (n1Var instanceof b) {
            b bVar = (b) n1Var;
            if (i16 == 0 && i17 == 0 && bVar.f336928d) {
                bundle.putString("payu_reference", bVar.f336929e);
                com.tencent.mm.wallet_core.a.d(this.f390010a, bundle);
                return true;
            }
        }
        return false;
    }
}
