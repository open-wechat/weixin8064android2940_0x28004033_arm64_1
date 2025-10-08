package bq4;

import android.content.Context;
import com.tencent.mm.pluginsdk.model.d2;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final d2 f17409a;

    /* renamed from: b, reason: collision with root package name */
    public final a f17410b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17411c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17412d;

    public b(d2 params, a aVar) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f17409a = params;
        this.f17410b = aVar;
        this.f17411c = params.f178978a;
        this.f17412d = params.f178979b;
    }

    public abstract void b();

    public abstract void c(Context context, com.tencent.mm.pluginsdk.ui.otherway.u uVar);
}
