package a15;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f675d;

    public x0(Context context) {
        this.f675d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(a1.f577r, "save, failed: no permission", null);
        Context context = this.f675d;
        co.a.makeText(context, context.getString(R.string.i87), 1).show();
    }
}
