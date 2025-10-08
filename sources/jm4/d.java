package jm4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import jf4.x;
import w95.b0;

/* loaded from: classes10.dex */
public class d extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f281357c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281357c = eVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f281357c.f200444c.putString("key_pwd1", (String) objArr[0]);
        this.f390011b.d(new x((String) objArr[0], 5, ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        e eVar = this.f281357c;
        Bundle bundle = eVar.f200444c;
        MMActivity mMActivity = this.f390010a;
        eVar.o(mMActivity, 0, bundle);
        mMActivity.finish();
        return true;
    }
}
