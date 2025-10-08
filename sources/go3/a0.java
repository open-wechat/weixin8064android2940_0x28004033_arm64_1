package go3;

import android.app.Activity;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class a0 implements s44.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f254813a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f254814b;

    public a0(p pVar, Activity activity) {
        this.f254814b = pVar;
        this.f254813a = activity;
    }

    @Override // s44.g1
    public void onFinishAction(int i16, String str, e64.r0 r0Var) {
        p pVar = this.f254814b;
        if (i16 != 1) {
            pVar.e();
            pVar.p(true, null);
            return;
        }
        Activity activity = this.f254813a;
        if (activity != null && !activity.isFinishing()) {
            tw4.e1.s(activity, activity.getString(R.string.k2u), "", new z(this));
        }
        pVar.e();
    }
}
