package t51;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.jsapi.native_navigator.NativeDataChannel$WxaToNative$CallbackDataToNativeMessage;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lt51/q;", "Lcom/tencent/mm/ipcinvoker/g;", "Lcom/tencent/mm/plugin/appbrand/jsapi/native_navigator/NativeDataChannel$WxaToNative$CallbackDataToNativeMessage;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class q extends com.tencent.mm.ipcinvoker.g<NativeDataChannel$WxaToNative$CallbackDataToNativeMessage, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        NativeDataChannel$WxaToNative$CallbackDataToNativeMessage nativeDataChannel$WxaToNative$CallbackDataToNativeMessage = (NativeDataChannel$WxaToNative$CallbackDataToNativeMessage) obj;
        if (nativeDataChannel$WxaToNative$CallbackDataToNativeMessage != null) {
            try {
                r.f361573a.a(nativeDataChannel$WxaToNative$CallbackDataToNativeMessage.f77515d, nativeDataChannel$WxaToNative$CallbackDataToNativeMessage.f77516e);
                if (rVar == null) {
                }
            } finally {
                if (rVar != null) {
                    df0.a.a(rVar);
                }
            }
        }
    }
}
