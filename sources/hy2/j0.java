package hy2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f265651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ eu.m0 f265652g;

    public j0(d0 d0Var, String str, String str2, String str3, eu.m0 m0Var) {
        this.f265649d = str;
        this.f265650e = str2;
        this.f265651f = str3;
        this.f265652g = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA;
        try {
            String apkFilePath = this.f265649d;
            String cPatchPath = this.f265650e;
            String outPatchFilePath = this.f265651f;
            h0 h0Var = new h0(this);
            kotlin.jvm.internal.o.g(apkFilePath, "apkFilePath");
            kotlin.jvm.internal.o.g(cPatchPath, "cPatchPath");
            kotlin.jvm.internal.o.g(outPatchFilePath, "outPatchFilePath");
            iA = mv4.f.f307345a.a(apkFilePath, cPatchPath, outPatchFilePath, h0Var);
        } catch (Exception e16) {
            m2.n("Tinker.SyncResponseProcessor", e16, "", new Object[0]);
            iA = -1;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new i0(this, iA));
    }
}
