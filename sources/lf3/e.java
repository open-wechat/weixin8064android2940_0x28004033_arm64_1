package lf3;

import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public final Class f298057b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f298058c;

    /* renamed from: e, reason: collision with root package name */
    public String f298060e = "";

    /* renamed from: a, reason: collision with root package name */
    public final long f298056a = System.currentTimeMillis();

    /* renamed from: d, reason: collision with root package name */
    public final Throwable f298059d = new Throwable();

    public e(long j16, Object obj) {
        this.f298057b = obj.getClass();
        this.f298058c = new WeakReference(obj);
    }
}
