package lb1;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class b2 implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f297093a;

    /* renamed from: b, reason: collision with root package name */
    public final String f297094b;

    /* renamed from: c, reason: collision with root package name */
    public final String f297095c;

    /* renamed from: d, reason: collision with root package name */
    public i0 f297096d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f297097e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f297098f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f297099g;

    public b2(Context mContext, String mAppId, String mPagePath) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mAppId, "mAppId");
        kotlin.jvm.internal.o.g(mPagePath, "mPagePath");
        this.f297093a = mContext;
        this.f297094b = mAppId;
        this.f297095c = mPagePath;
        this.f297097e = new ArrayList();
        this.f297098f = new ArrayList();
    }
}
