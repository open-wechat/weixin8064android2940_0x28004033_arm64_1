package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes7.dex */
public class j2 extends AsyncTask {
    public j2(m2 m2Var) {
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        k2 k2Var;
        Bitmap bitmap;
        k2[] k2VarArr = (k2[]) objArr;
        if (k2VarArr.length == 0 || x8.K0(k2VarArr[0].f66962a) || (bitmap = (k2Var = k2VarArr[0]).f66963b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "nothing to save", null);
        } else {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, k2Var.f66962a, false);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "save bitmap to image failed: " + e16.toString(), null);
            }
        }
        return null;
    }
}
