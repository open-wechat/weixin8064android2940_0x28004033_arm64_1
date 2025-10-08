package p62;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import x52.nl;

/* loaded from: classes3.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f325000d;

    public o0(p1 p1Var) {
        this.f325000d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent;
        Intent intent2;
        p1 p1Var = this.f325000d;
        Context context = p1Var.f325031d.getContext();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        int intExtra = 0;
        if (mMActivity != null && (intent2 = mMActivity.getIntent()) != null) {
            intExtra = intent2.getIntExtra("KEY_PARAMS_DO_ACTION", 0);
        }
        if (intExtra != 3) {
            nl nlVar = nl.f420402a;
            if (!((Boolean) ((q32.a) ((oh5.n) nl.f420511n4).getValue()).p()).booleanValue()) {
                return;
            }
        }
        aj0.c.e(p1Var.f325033f, aj0.b.f3759g2, null, 2, null);
        Context context2 = p1Var.f325031d.getContext();
        MMActivity mMActivity2 = context2 instanceof MMActivity ? (MMActivity) context2 : null;
        if (mMActivity2 == null || (intent = mMActivity2.getIntent()) == null) {
            return;
        }
        intent.removeExtra("KEY_PARAMS_DO_ACTION");
    }
}
