package um;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.e1;

/* loaded from: classes7.dex */
public final class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f374219d;

    /* renamed from: e */
    public final /* synthetic */ String f374220e;

    public t0(w0 w0Var, String str) {
        this.f374219d = w0Var;
        this.f374220e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        w0 w0Var = this.f374219d;
        AppCompatActivity activity = w0Var.getActivity();
        String string = this.f374220e;
        if (x8.K0(string)) {
            string = w0Var.getString(R.string.htw);
        }
        e1.x(activity, string, "", w0Var.getString(R.string.l_e), s0.f374217d);
    }
}
