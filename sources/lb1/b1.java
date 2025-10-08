package lb1;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class b1 implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f297089a;

    /* renamed from: b, reason: collision with root package name */
    public final String f297090b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f297091c;

    /* renamed from: d, reason: collision with root package name */
    public e0 f297092d;

    public b1(Context mContext, String mAppId, di5.a onDone) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mAppId, "mAppId");
        kotlin.jvm.internal.o.g(onDone, "onDone");
        this.f297089a = mContext;
        this.f297090b = mAppId;
        this.f297091c = onDone;
    }

    public final void a(String str) {
        Context context = this.f297089a;
        com.tencent.mm.plugin.appbrand.utils.m1.a(context, str, context.getString(R.string.f46117m4), v0.f297285d);
    }
}
