package si4;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes9.dex */
public final class c {
    public c(i iVar) {
    }

    public final void a(Activity activity, JSONObject json, Rect rect, Bitmap bitmap) {
        o.g(activity, "activity");
        o.g(json, "json");
        o.g(rect, "rect");
        int iB = b(json.optString("bizName"));
        String strOptString = json.optString("bizKey");
        long jY = v.Y(json.optString("objectId"));
        String strOptString2 = json.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString3 = json.optString("coverImgUrl");
        String strOptString4 = json.optString("displaySourceName");
        String strOptString5 = json.optString("iconUrl");
        long jOptLong = json.optLong("finderPlayedPosition");
        long jOptLong2 = json.optLong("createTime");
        m2.j("addMinimizeTask", "JSAPI input converted to objectId=[" + jY + "], title=[" + strOptString2 + "], coverUrl=[" + strOptString3 + "], nickName=[" + strOptString4 + "], headUrl=[" + strOptString5 + "], videoDuration=[" + jOptLong + "], createTime=[" + jOptLong2 + "], bizKey=[" + strOptString + "], bizName=[" + iB + ']', null);
        f5 f5Var = (f5) n0.c(f5.class);
        o.d(strOptString2);
        o.d(strOptString3);
        o.d(strOptString4);
        o.d(strOptString5);
        ((w6) f5Var).ga(activity, jY, strOptString2, strOptString3, strOptString4, strOptString5, jOptLong, bitmap, rect, iB, jOptLong2, strOptString);
    }

    public final int b(String str) {
        return (!o.b(str, "k1kVideo") && o.b(str, oa.a.SEARCH)) ? 30 : 27;
    }

    public final Rect c(RectF rectF, View view) {
        o.g(rectF, "rectF");
        o.g(view, "view");
        int[] iArrS = v.s(view);
        float f16 = view.getContext().getResources().getDisplayMetrics().density;
        float f17 = (iArrS[0] / f16) + rectF.left;
        float f18 = (iArrS[1] / f16) + rectF.top;
        return new Rect((int) f17, (int) f18, (int) (f17 + rectF.width()), (int) (f18 + rectF.height()));
    }

    public final Bitmap d(Bitmap bitmap, Rect rect) {
        o.g(bitmap, "bitmap");
        o.g(rect, "rect");
        rect.intersect(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
        int i16 = rect.left;
        int i17 = rect.top;
        int iWidth = rect.width();
        int iHeight = rect.height();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(bitmap);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/websearch/utils/MinimizeTaskJsApiUtils$Companion", "cropBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/websearch/utils/MinimizeTaskJsApiUtils$Companion", "cropBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        if (!o.b(bitmap, bitmapCreateBitmap) && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final RectF e(JSONObject json) {
        o.g(json, "json");
        RectF rectF = new RectF();
        rectF.left = (float) json.optDouble("viewX");
        rectF.top = (float) json.optDouble("viewY");
        rectF.right = rectF.left + ((float) json.optDouble("viewWidth"));
        rectF.bottom = rectF.top + ((float) json.optDouble("viewHeight"));
        return rectF;
    }

    public final void f(int i16, String bizKey, Context context) {
        o.g(bizKey, "bizKey");
        o.g(context, "context");
        m mVarC = n0.c(l0.class);
        o.f(mVarC, "getService(...)");
        l0.T6((l0) mVarC, bizKey, i16, false, 4, null);
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(R.string.o0z);
        b4Var.c();
    }
}
