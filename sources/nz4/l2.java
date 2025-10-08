package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes13.dex */
public final class l2 implements i00.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f315707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f315708b;

    public l2(m2 m2Var, AppCompatActivity appCompatActivity) {
        this.f315707a = m2Var;
        this.f315708b = appCompatActivity;
    }

    @Override // i00.a
    public void a(long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "progressDownloadCallBack onDownloadProgress, offset: " + j16 + ", totalLen: " + j17, null);
        m2 m2Var = this.f315707a;
        jy4.e eVarJ3 = m2Var.J3();
        if (eVarJ3 != null) {
            eVarJ3.f284743r = (int) ((j16 / Math.max(1.0d, j17)) * 100);
        }
        ft4.f fVarD3 = m2Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(2, 0));
        }
    }

    @Override // i00.a
    public void b(int i16, int i17, String errMsg, boolean z16) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "progressDownloadCallBack onDownloadFailed, errorType: " + i16 + ", errorCode: " + i17 + ", errMsg: " + errMsg + ", isCdnOutOfTime: " + z16, null);
        int i18 = z16 ? 5 : 4;
        ft4.f fVarD3 = this.f315707a.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(i18, 0));
        }
    }

    @Override // i00.a
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "progressDownloadCallBack onDownloadCanceled", null);
        ft4.f fVarD3 = this.f315707a.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(3, 0));
        }
    }

    @Override // i00.a
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "progressDownloadCallBack onDownloadSucceed", null);
        m2 m2Var = this.f315707a;
        jy4.e eVarJ3 = m2Var.J3();
        if (eVarJ3 != null) {
            eVarJ3.F = true;
        }
        ft4.f fVarD3 = m2Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(6, 0));
        }
        jy4.e eVarJ32 = m2Var.J3();
        if (eVarJ32 != null) {
            eVarJ32.f284732J = true;
        }
        BaseMvvmActivity baseMvvmActivityC3 = m2Var.C3();
        if (!(baseMvvmActivityC3 != null && baseMvvmActivityC3.isFinishing())) {
            BaseMvvmActivity baseMvvmActivityC32 = m2Var.C3();
            if (!(baseMvvmActivityC32 != null && baseMvvmActivityC32.isDestroyed())) {
                ah0.v.V(new t.d(this.f315708b, m2Var));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "activity is finishing or destroyed", null);
    }
}
