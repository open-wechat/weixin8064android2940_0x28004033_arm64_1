package hy2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f265685e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f265686f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ eu.m0 f265687g;

    public v(r rVar, String str, String str2, String str3, eu.m0 m0Var) {
        this.f265684d = str;
        this.f265685e = str2;
        this.f265686f = str3;
        this.f265687g = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA;
        try {
            String apkFilePath = this.f265684d;
            String cPatchPath = this.f265685e;
            String outPatchFilePath = this.f265686f;
            t tVar = new t(this);
            kotlin.jvm.internal.o.g(apkFilePath, "apkFilePath");
            kotlin.jvm.internal.o.g(cPatchPath, "cPatchPath");
            kotlin.jvm.internal.o.g(outPatchFilePath, "outPatchFilePath");
            iA = mv4.f.f307345a.a(apkFilePath, cPatchPath, outPatchFilePath, tVar);
        } catch (Exception e16) {
            m2.n("Tinker.HotPatchApplyService", e16, "", new Object[0]);
            iA = -1;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new u(this, iA));
    }
}
