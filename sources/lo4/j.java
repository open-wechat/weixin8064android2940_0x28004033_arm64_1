package lo4;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import bv4.w;

@cv4.b
/* loaded from: classes6.dex */
public class j extends w {

    /* renamed from: d, reason: collision with root package name */
    public Handler f298932d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f298933e = new i(this);

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        Handler handler = new Handler(Looper.getMainLooper());
        this.f298932d = handler;
        handler.postDelayed(this.f298933e, 20000L);
    }
}
