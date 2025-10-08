package c81;

import android.webkit.DownloadListener;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class x0 implements DownloadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f20811a;

    public x0(r1 r1Var) {
        this.f20811a = r1Var;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j16) {
        r1 r1Var = this.f20811a;
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "onDownloadStart page[%s], downloadUrl[%s], userAgent[%s], contentDisposition[%s], mime[%s], contentLength[%d], allowDownloadByExpt[%b]", r1Var.f20760e.e1(), str, str2, str3, str4, Long.valueOf(j16), Boolean.FALSE);
        r1Var.getREPORTER().a(1097, 0);
    }
}
