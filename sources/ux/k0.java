package ux;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376602f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f376603g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Long f376604h;

    public k0(o0 o0Var, String str, String str2, boolean z16, Long l16) {
        this.f376600d = o0Var;
        this.f376601e = str;
        this.f376602f = str2;
        this.f376603g = z16;
        this.f376604h = l16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.f376600d.Ka(this.f376601e, this.f376602f, this.f376603g, this.f376604h);
    }
}
