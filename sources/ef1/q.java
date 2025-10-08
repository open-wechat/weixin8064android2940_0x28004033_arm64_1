package ef1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f220843d;

    public q(s sVar) {
        this.f220843d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f220843d;
        sVar.f220845a = Integer.valueOf(sVar.f220846b.getMode());
        sVar.getClass();
        m2.j("AudioMiscCache", "async update mode=" + sVar.f220845a, null);
    }
}
