package b45;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f12479d;

    public y5(u5 u5Var, Context context) {
        this.f12479d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f12479d, R.string.h0b, 1).show();
    }
}
