package oa4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f317544d;

    public a(f fVar) {
        this.f317544d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        co.a.makeText(context, context.getString(R.string.k3p), 0).show();
        x.c();
        Integer packageType = this.f317544d.f317553d.f133940f;
        kotlin.jvm.internal.o.f(packageType, "packageType");
        fy2.f.i(10, packageType.intValue(), 101);
    }
}
