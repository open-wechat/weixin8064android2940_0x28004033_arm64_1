package k83;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f287447d;

    public i3(Context context) {
        this.f287447d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f287447d;
        co.a.makeText(context, context.getString(R.string.i87), 1).show();
    }
}
