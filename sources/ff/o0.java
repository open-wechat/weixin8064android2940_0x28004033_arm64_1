package ff;

import android.app.Activity;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p0 f228573d;

    public o0(p0 p0Var) {
        this.f228573d = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        p0 p0Var = this.f228573d;
        i0 i0Var = p0Var.f228578f;
        Activity activity = p0Var.f228576d;
        ze.f fVar = p0Var.f228577e;
        hf.f fVar2 = i0.R;
        i0Var.v(activity, fVar);
    }
}
