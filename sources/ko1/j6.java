package ko1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;

/* loaded from: classes.dex */
public final class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f292106d = 5;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f292107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f292108f;

    public j6(CleanOtherAccountUI cleanOtherAccountUI, TextView textView) {
        this.f292107e = cleanOtherAccountUI;
        this.f292108f = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f292106d - 1;
        this.f292106d = i16;
        if (i16 <= 0) {
            this.f292107e.finish();
            return;
        }
        this.f292108f.setText(this.f292107e.getString(R.string.b7s, Integer.valueOf(i16)));
        rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
        t0Var.getClass();
        t0Var.z(this, 1000L, false);
    }
}
