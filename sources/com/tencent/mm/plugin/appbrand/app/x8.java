package com.tencent.mm.plugin.appbrand.app;

import android.os.Parcel;
import android.util.SparseArray;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.jsapi.h5_interact.SendDataToMiniProgramFromH5Event;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class x8 extends b8 {
    static {
        new j8(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void F6(List list) {
        if (list == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        parcelObtain.writeStringList(list);
        parcelObtain.setDataPosition(0);
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, parcelObtain, i8.class, new r8(parcelObtain));
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void Gf(int i16, String str, Object obj) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar;
        SparseArray sparseArray = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        synchronized (sparseArray) {
            oVar = (com.tencent.mm.plugin.appbrand.jsapi.webview.o) sparseArray.get(i16);
        }
        if (oVar != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("htmlId", oVar.getCoverViewId());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
            jSONObject.put("arg", obj);
            oVar.i0(jSONObject);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void L9(String str, o0.a aVar) {
        df0.a.b(new IPCString(str), t8.f70937d, new u8(aVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public e65.q T1(String str) {
        ma5.g gVarA = ma5.h.a();
        gVarA.K(new w8(str));
        return gVarA;
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void Tf(String str) {
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(str), o8.class, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void ac(String str, String str2, int i16) {
        String str3 = com.tencent.mm.sdk.platformtools.z9.f182649a;
        SendDataToMiniProgramFromH5Event sendDataToMiniProgramFromH5Event = new SendDataToMiniProgramFromH5Event();
        sendDataToMiniProgramFromH5Event.f76494d = str;
        sendDataToMiniProgramFromH5Event.f76495e = str2;
        sendDataToMiniProgramFromH5Event.f76496f = i16;
        com.tencent.mm.ipcinvoker.extension.l.a(str3, sendDataToMiniProgramFromH5Event, q8.class, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.app.b8, com.tencent.mm.plugin.appbrand.service.q4
    public void tf(String str, String str2, com.tencent.mm.plugin.appbrand.service.p4 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (str2 == null || str == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        parcelObtain.writeString(str);
        parcelObtain.writeString(str2);
        parcelObtain.setDataPosition(0);
        try {
        } finally {
            parcelObtain.recycle();
        }
    }
}
