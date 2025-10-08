package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class za extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ bb f176552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(bb bbVar) {
        super(1);
        this.f176552d = bbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String strOptString = it.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        int iOptInt = it.optInt(gl.d4.COL_ID);
        String strOptString2 = it.optString("iconData");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        ab abVar = new ab(strOptString, iOptInt, strOptString2, null, 8, null);
        byte[] bArrDecode = Base64.decode(it.optString("iconData"), 0);
        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
        int length = bArrDecode.length;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrDecode);
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiShareCustomContent$CustomData$1", "invoke", "(Lorg/json/JSONObject;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
        ie0.a.e(obj2, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiShareCustomContent$CustomData$1", "invoke", "(Lorg/json/JSONObject;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
        abVar.f175877d = bitmapDecodeByteArray;
        this.f176552d.f175899c.add(abVar);
        return oh5.f0.f319900a;
    }
}
