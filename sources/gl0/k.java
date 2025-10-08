package gl0;

import com.tencent.mm.ipcinvoker.type.IPCLong;

/* loaded from: classes6.dex */
public final class k implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f254123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f254124b;

    public k(m mVar, long j16) {
        this.f254123a = mVar;
        this.f254124b = j16;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        boolean zB = kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, str);
        long j16 = this.f254124b;
        if (zB) {
            this.f254123a.ga(j16);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(str, new IPCLong(j16), e.class, null);
        }
    }
}
