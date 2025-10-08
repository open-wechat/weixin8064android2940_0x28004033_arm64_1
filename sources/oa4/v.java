package oa4;

import com.tencent.mm.sdk.platformtools.m2;
import eu.m0;
import kotlin.jvm.internal.f0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f317582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f317583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f317584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f317585g;

    public v(String str, String str2, String str3, m0 m0Var) {
        this.f317582d = str;
        this.f317583e = str2;
        this.f317584f = str3;
        this.f317585g = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = new f0();
        f0Var.f292775d = -1;
        try {
            String apkFilePath = this.f317582d;
            String cPatchPath = this.f317583e;
            String outPatchFilePath = this.f317584f;
            t tVar = new t();
            kotlin.jvm.internal.o.g(apkFilePath, "apkFilePath");
            kotlin.jvm.internal.o.g(cPatchPath, "cPatchPath");
            kotlin.jvm.internal.o.g(outPatchFilePath, "outPatchFilePath");
            f0Var.f292775d = mv4.f.f307345a.a(apkFilePath, cPatchPath, outPatchFilePath, tVar);
        } catch (Exception e16) {
            x xVar = x.f317587a;
            m2.n("MicroMsg.Updater.ManualUpdaterProcessor", e16, "", new Object[0]);
        }
        ((t0) t0.f344539d).B(new u(this.f317585g, f0Var));
    }
}
