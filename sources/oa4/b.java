package oa4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final b f317545d = new b();

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.f49157k40), 0).show();
        x xVar = x.f317587a;
        x.j(xVar.f(R.string.l88), xVar.f(R.string.f49157k40), null);
    }
}
