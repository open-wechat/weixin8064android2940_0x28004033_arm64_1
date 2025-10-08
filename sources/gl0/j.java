package gl0;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
public final class j implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f254107a;

    public j(m mVar) {
        this.f254107a = mVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        String str = (String) obj;
        if (kotlin.jvm.internal.o.b(com.tencent.mm.app.z.f51272c, str)) {
            this.f254107a.fa(false);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(str, IPCVoid.f64407d, c.class, null);
        }
    }
}
