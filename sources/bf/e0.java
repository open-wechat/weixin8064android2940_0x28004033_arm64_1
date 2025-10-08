package bf;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f14903d;

    public e0(Context context) {
        this.f14903d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f14903d;
        co.a.makeText(context, is4.a.r(context, R.string.s_), 0).show();
    }
}
