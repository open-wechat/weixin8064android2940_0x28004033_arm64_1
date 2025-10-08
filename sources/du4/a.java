package du4;

import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f216175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f216176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Method f216177f;

    public a(Throwable th6, c cVar, Method method) {
        this.f216175d = th6;
        this.f216176e = cVar;
        this.f216177f = method;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArr = new String[2];
        strArr[0] = this.f216176e.a();
        Method method = this.f216177f;
        strArr[1] = String.valueOf(method != null ? method.getName() : null);
        zn.a.a(1, "amsCall", this.f216175d, null, strArr);
    }
}
