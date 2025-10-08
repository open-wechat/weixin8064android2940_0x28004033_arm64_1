package u70;

import com.tencent.mm.udr.api.WxUdrResource;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class s2 implements wv4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f370633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f370634b;

    public s2(String str, Continuation continuation) {
        this.f370633a = str;
        this.f370634b = continuation;
    }

    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRecommender", "fail() called with: errNo = " + i16 + ", errCode = " + i17 + ", projectId = " + projectId + ", name = " + str + ", version = " + i18, null);
        this.f370634b.resumeWith(Result.m311constructorimpl(null));
    }

    @Override // wv4.i
    public void b(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        super.b(projectId, name, i16);
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        z2 z2Var = z2.f370708a;
        com.tencent.mm.udr.e0 e0Var = (com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class);
        z2Var.e().getClass();
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) e0Var).ma("ilinkres_0f34f0cc", this.f370633a);
        boolean z16 = wxUdrResourceMa != null && z2Var.f(wxUdrResourceMa);
        StringBuilder sb6 = new StringBuilder("success() called with: projectId = ");
        sb6.append(projectId);
        sb6.append(", name = ");
        sb6.append(name);
        sb6.append(", version = ");
        sb6.append(i16);
        sb6.append(" res:");
        sb6.append(wxUdrResourceMa != null);
        sb6.append(" isValid:");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRecommender", sb6.toString(), null);
        Result.Companion companion = Result.INSTANCE;
        if (!z16) {
            wxUdrResourceMa = null;
        }
        this.f370634b.resumeWith(Result.m311constructorimpl(wxUdrResourceMa));
    }
}
