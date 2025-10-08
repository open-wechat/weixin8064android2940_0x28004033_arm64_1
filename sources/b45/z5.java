package b45;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f12495d;

    public z5(u5 u5Var, Context context) {
        this.f12495d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f12495d, R.string.h0b, 1).show();
    }
}
