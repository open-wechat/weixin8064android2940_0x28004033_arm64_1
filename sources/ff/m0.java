package ff;

import android.app.Activity;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n0 f228560d;

    public m0(n0 n0Var) {
        this.f228560d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        n0 n0Var = this.f228560d;
        i0 i0Var = n0Var.f228571f;
        Activity activity = n0Var.f228569d;
        ze.f fVar = n0Var.f228570e;
        hf.f fVar2 = i0.R;
        i0Var.v(activity, fVar);
    }
}
