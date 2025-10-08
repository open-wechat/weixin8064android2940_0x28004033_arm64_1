package ra1;

import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;

/* loaded from: classes6.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenMaterialWebView f343745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f343746e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f343747f;

    public i(OpenMaterialWebView openMaterialWebView, String str, byte[] bArr) {
        this.f343745d = openMaterialWebView;
        this.f343746e = str;
        this.f343747f = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f343745d.loadDataWithBaseURL(this.f343746e, new String(this.f343747f, wk5.c.f393260a), "text/html", ProtocolPackage.ServerEncoding, null);
    }
}
