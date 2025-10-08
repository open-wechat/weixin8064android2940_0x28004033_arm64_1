package vw4;

import java.util.List;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f387042d;

    /* renamed from: e */
    public final /* synthetic */ m f387043e;

    public k(m mVar, List list) {
        this.f387043e = mVar;
        this.f387042d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f387043e.a(this.f387042d);
    }
}
