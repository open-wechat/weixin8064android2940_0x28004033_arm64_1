package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Landroid/os/Bundle;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class m<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final m f83725d = new m();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt(d4.COL_ID);
        int i17 = bundle.getInt("viewId");
        String string = bundle.getString("event");
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("params");
        String str = string2 != null ? string2 : "";
        m2.j("SkylineNativeViewHandlerClient", "onNativeViewEvent viewId:" + i17 + " event:" + string + " params:" + str, null);
        ga1.f fVarA = k0.f83707a.a(i16);
        if (fVarA == null) {
            m2.s("SkylineNativeViewHandlerClient", "invoker is null, onNativeViewEvent, return", null);
            return;
        }
        m2.j("SkylineNativeViewHandlerClient", "onNativeViewEvent 222 viewId:" + i17 + " event:" + string + " params:" + str, null);
        fVarA.a(i17, string, str);
    }
}
