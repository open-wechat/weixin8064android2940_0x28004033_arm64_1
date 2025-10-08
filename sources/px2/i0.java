package px2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes6.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandOff f331727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(HandOff handOff) {
        super(0);
        this.f331727d = handOff;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        j2 j2Var = l0.f331761p;
        List listC = ph5.b0.c(this.f331727d);
        j2Var.getClass();
        j2Var.h(10, listC);
        if (this.f331727d instanceof HandOffFile) {
            int i16 = !w4.s(a3.f181960a) ? -1 : !l0.f331758m.f72932f ? -2 : 0;
            if (l0.f331760o) {
                l0.f331752d.getClass();
                Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document.receiver");
                intent.setPackage("com.tencent.mtt");
                try {
                    if (i16 == -2) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16);
                        jSONObject.put("des", a3.f181960a.getString(R.string.f48480hf1));
                        intent.putExtra("key_reader_sdk_toast", jSONObject.toString());
                    } else if (i16 == -1) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16);
                        jSONObject2.put("des", a3.f181960a.getString(R.string.f48479hf0));
                        intent.putExtra("key_reader_sdk_toast", jSONObject2.toString());
                    } else if (i16 == 0) {
                        Resources resources = a3.f181964e;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(R.drawable.icon_toast_ok));
                        arrayList.add(resources);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/handoff/service/HandOffService", "notifyQbOpenResult", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/handoff/service/HandOffService", "notifyQbOpenResult", "(I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, 0);
                        jSONObject3.put("des", a3.f181960a.getString(R.string.cff));
                        intent.putExtra("key_reader_sdk_toast", jSONObject3.toString());
                        intent.putExtra("key_reader_sdk_toast_icon", bitmapDecodeResource);
                    }
                    a3.f181960a.sendBroadcast(intent);
                } catch (Exception e16) {
                    m2.e("HandOffService", "notifyQbOpenResult() Exception%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
            } else {
                l0.f331752d.getClass();
                if (i16 == -2) {
                    Context context = a3.f181960a;
                    u7.i(context, context.getString(R.string.f48480hf1), 0);
                } else if (i16 == -1) {
                    Context context2 = a3.f181960a;
                    u7.i(context2, context2.getString(R.string.f48479hf0), 0);
                } else if (i16 == 0) {
                    Context context3 = a3.f181960a;
                    u7.h(context3, context3.getString(R.string.f48481hf2));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
