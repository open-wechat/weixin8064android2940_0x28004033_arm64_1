package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.BitmapFactory;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f2 f135029f;

    public e2(f2 f2Var, String str, String str2) {
        this.f135029f = f2Var;
        this.f135027d = str;
        this.f135028e = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String strQb = this.f135027d;
        boolean zK0 = x8.K0(strQb);
        f2 f2Var = this.f135029f;
        if (zK0) {
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = f2Var.f134946e;
            strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, this.f135028e);
            if (x8.K0(strQb)) {
                f2Var.f134947f.a("path or localID not exist");
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetAccountInfo", "cannot find localPath", null);
                return;
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        arrayList.add(strQb);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetImageInfo$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetImageInfo$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            f2Var.f134947f.a("image not found");
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetAccountInfo", "cannot find image", null);
            return;
        }
        String strC = qd.a.c(options);
        String strB = qd.a.d(options) ? qd.a.b(qd.a.a(strQb)) : "up";
        HashMap map = new HashMap(2);
        map.put("width", Integer.valueOf(options.outWidth));
        map.put("height", Integer.valueOf(options.outHeight));
        map.put("orientation", strB);
        map.put("type", strC);
        f2Var.f134947f.c(map);
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetAccountInfo", "getImageInfo w=%d h=%d", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }
}
