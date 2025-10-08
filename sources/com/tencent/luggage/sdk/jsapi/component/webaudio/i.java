package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class i implements WxAudioNative.NativeCallBackInterface {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f29094a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f29095b;

    /* renamed from: c */
    public final /* synthetic */ WxAudioNativeInstallHelper f29096c;

    public i(WxAudioNativeInstallHelper wxAudioNativeInstallHelper, WeakReference weakReference, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f29096c = wxAudioNativeInstallHelper;
        this.f29094a = weakReference;
        this.f29095b = lVar;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public String getFilePath(String str) {
        m2.j("Luggage.WxAudioNativeInstallHelper", "getFilePath src:%s", str);
        boolean zEquals = WxAudioNative.NativeCallBackInterface.KEY_GET_FILE_PATH_CACHE_DIR.equals(str);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f29095b;
        if (zEquals) {
            ae.b bVar = (ae.b) lVar.B(ae.b.class);
            return bVar != null ? ((ae.a) bVar).f2570d : "";
        }
        if (str.startsWith("file://")) {
            String strSubstring = str.substring(7);
            m2.j("Luggage.WxAudioNativeInstallHelper", "filePath:%s", strSubstring);
            return strSubstring;
        }
        if (str.contains("base64") && str.startsWith("data:audio")) {
            String strB = x91.d.b(str.substring(str.indexOf("base64,") + 7).trim());
            m2.j("Luggage.WxAudioNativeInstallHelper", "base64 decode filePath:%s", strB);
            return strB;
        }
        if (!str.startsWith("wxblob://")) {
            return (str.startsWith("http://") || str.startsWith("https://")) ? str : x91.d.a(lVar, str);
        }
        r6 privateAbsoluteFile = lVar.getFileSystem().getPrivateAbsoluteFile(str);
        if (privateAbsoluteFile != null && privateAbsoluteFile.m()) {
            return privateAbsoluteFile.o();
        }
        m2.e("Luggage.WxAudioNativeInstallHelper", "wxblob localFile is null", null);
        return str;
    }

    @Override // com.tencent.mm.libwxaudio.WxAudioNative.NativeCallBackInterface
    public void onCallBack(long j16, String str) {
        ((f0) this.f29094a.get()).post(new h(this, str, j16));
    }
}
