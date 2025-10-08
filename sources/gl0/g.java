package gl0;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
public final class g implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f254096a;

    public g(m mVar) {
        this.f254096a = mVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        if (kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, str)) {
            this.f254096a.fa(true);
        } else {
            com.tencent.mm.ipcinvoker.d0.f(str, new IPCVoid(), d.class);
        }
    }
}
