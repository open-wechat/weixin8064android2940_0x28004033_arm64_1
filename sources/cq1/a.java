package cq1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Class f205261d;

    /* renamed from: e, reason: collision with root package name */
    public final long f205262e;

    /* renamed from: f, reason: collision with root package name */
    public final int f205263f;

    public a(Class cls, int i16) {
        this.f205262e = 0L;
        this.f205263f = 0;
        this.f205261d = cls;
        this.f205263f = i16;
        this.f205262e = System.currentTimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append("#exec_bad#");
        Class cls = this.f205261d;
        sb6.append(cls.getName());
        sb6.append("#");
        sb6.append(cls.getGenericSuperclass());
        sb6.append("#");
        sb6.append(this.f205263f);
        m2.e("MicroMsg.BadBinder", sb6.toString(), null);
    }
}
