package ux;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376594f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f376595g;

    public j0(o0 o0Var, String str, String str2, boolean z16) {
        this.f376592d = o0Var;
        this.f376593e = str;
        this.f376594f = str2;
        this.f376595g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.f376592d.Ka(this.f376593e, this.f376594f, this.f376595g, null);
    }
}
