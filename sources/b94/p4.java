package b94;

import gf5.wa0;

/* loaded from: classes9.dex */
public final class p4 implements sa0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f13488a;

    public p4(di5.l lVar) {
        this.f13488a = lVar;
    }

    public void a(int i16, boolean z16, String fileUrl, dm.g gVar) {
        kotlin.jvm.internal.o.g(fileUrl, "fileUrl");
        di5.l lVar = this.f13488a;
        if (!z16) {
            if (lVar != null) {
                wa0 wa0Var = new wa0();
                wa0Var.f245782d = 99992;
                boolean[] zArr = wa0Var.f245785g;
                zArr[1] = true;
                wa0Var.f245783e = String.valueOf(i16);
                zArr[2] = true;
                byte[] byteArray = wa0Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                lVar.invoke(byteArray);
                return;
            }
            return;
        }
        if (fileUrl.length() == 0) {
            if (lVar != null) {
                wa0 wa0Var2 = new wa0();
                wa0Var2.f245782d = 99993;
                wa0Var2.f245785g[1] = true;
                byte[] byteArray2 = wa0Var2.toByteArray();
                kotlin.jvm.internal.o.f(byteArray2, "toByteArray(...)");
                lVar.invoke(byteArray2);
                return;
            }
            return;
        }
        if (lVar != null) {
            wa0 wa0Var3 = new wa0();
            wa0Var3.f245782d = 0;
            boolean[] zArr2 = wa0Var3.f245785g;
            zArr2[1] = true;
            wa0Var3.f245784f = fileUrl;
            zArr2[3] = true;
            byte[] byteArray3 = wa0Var3.toByteArray();
            kotlin.jvm.internal.o.f(byteArray3, "toByteArray(...)");
            lVar.invoke(byteArray3);
        }
    }
}
