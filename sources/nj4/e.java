package nj4;

import android.os.Bundle;
import com.tencent.mm.autogen.events.CloseImagePreviewEvent;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.q1;
import com.tencent.mm.plugin.webview.modeltools.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class e extends q1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f311881b;

    public e(n nVar) {
        this.f311881b = nVar;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.q1, com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) throws Throwable {
        n nVar = this.f311881b;
        WeakReference weakReference = nVar.f311900J;
        if (weakReference == null || weakReference.get() == null) {
            m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "page is null", null);
            return super.onMiscCallBack(str, bundle);
        }
        if (str == null) {
            m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "method is null", null);
            return super.onMiscCallBack(str, bundle);
        }
        if (str.equals("getDrawable")) {
            String string = bundle.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            int i16 = bundle.getInt("resourceId");
            if (!x8.K0(string) && i16 > 0) {
                try {
                    return js4.i.g(a3.f181960a.getPackageManager().getResourcesForApplication(string), i16);
                } catch (Exception e16) {
                    m2.e("MicroMsg.LuggageMMWebViewCoreImpl", "get resource for package : %s, fail, : %s", string, e16.getMessage());
                }
            }
        }
        if (str.equals("getShareUrl")) {
            try {
                String strP = ((e0) nVar.f311900J.get()).f172144J.p(nVar.getUrl());
                m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "getShareUrl by x5 core, shareurl = %s", strP);
                return strP;
            } catch (Exception unused) {
                m2.e("MicroMsg.LuggageMMWebViewCoreImpl", "getShare url failed", null);
            }
        }
        if (str.equals("supportImagePreview")) {
            m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "supportImagePreview", null);
            return Boolean.TRUE;
        }
        if (str.equals("imagePreview")) {
            x0.b(bundle, ((e0) nVar.f311900J.get()).f172146p, null, ((e0) nVar.f311900J.get()).f443453n.getBoolean("show_full_screen", false));
            return Boolean.TRUE;
        }
        if (!str.equals("closeImagePreview")) {
            return super.onMiscCallBack(str, bundle);
        }
        int i17 = x0.f173307b;
        new CloseImagePreviewEvent().e();
        return Boolean.TRUE;
    }
}
