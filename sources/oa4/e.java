package oa4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final e f317552d = new e();

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.k3r), 0).show();
        String strF = x.f317587a.f(R.string.l88);
        String string = a3.f181960a.getString(R.string.k3q, new Object[]{"0%"});
        kotlin.jvm.internal.o.f(string, "getString(...)");
        x.j(strF, string, null);
    }
}
