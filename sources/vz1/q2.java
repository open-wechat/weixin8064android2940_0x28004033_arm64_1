package vz1;

import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f387429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f387430e;

    public q2(s2 s2Var, String str) {
        this.f387430e = s2Var;
        this.f387429d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        this.f387430e.h(this.f387429d);
    }
}
