package gx2;

import bv4.n0;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f256782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256783e;

    public h(j jVar, String str, String str2) {
        this.f256782d = str;
        this.f256783e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((cx2.e) n0.c(cx2.e.class)).fa().R0(this.f256782d, this.f256783e, true);
    }
}
