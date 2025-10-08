package ot4;

import de5.j;

/* loaded from: classes7.dex */
public class c implements j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f322359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322360e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f322361f;

    public c(d dVar, boolean z16, String str, Runnable runnable) {
        this.f322359d = z16;
        this.f322360e = str;
        this.f322361f = runnable;
    }

    @Override // de5.f
    public boolean a() {
        return this.f322359d;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f322360e;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f322361f.run();
    }
}
