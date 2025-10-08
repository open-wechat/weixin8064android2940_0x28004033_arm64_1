package jm4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.MMActivity;
import jf4.x;
import w95.b0;

/* loaded from: classes10.dex */
public class b extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ c f281356c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281356c = cVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f281356c.f200444c.putString("key_pwd1", (String) objArr[0]);
        this.f390011b.d(new x((String) objArr[0], 5, ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        c cVar = this.f281356c;
        Bundle bundle = cVar.f200444c;
        MMActivity mMActivity = this.f390010a;
        cVar.o(mMActivity, 0, bundle);
        mMActivity.finish();
        return true;
    }
}
