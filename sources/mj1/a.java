package mj1;

import kj1.v;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[] f305595d;

    public a(b bVar, byte[] bArr) {
        this.f305595d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        v.h(this.f305595d);
        v.b(false);
        v.g(v.e(false));
    }
}
