package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes7.dex */
public class i2 extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ m2 f66948a;

    public i2(m2 m2Var) {
        this.f66948a = m2Var;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        String[] strArr = (String[]) objArr;
        if (strArr.length <= 0) {
            return null;
        }
        String strC = m2.c(strArr[0]);
        z7 z7VarA = z7.a(strC);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return com.tencent.mm.sdk.platformtools.x.d0(strC);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m2 m2Var = this.f66948a;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "try load from " + m2Var.f66993b.f66971a, null);
            c2.da().a(m2Var.f66993b.f66971a, true, m2Var);
            return;
        }
        if (!m2Var.f66994c) {
            if (m2Var.f66993b != null) {
                c2.da().c(m2Var.f66993b.f66971a, bitmap);
                d30.l0 l0Var = (d30.l0) m2Var.f66993b.f66973c.get();
                if (l0Var != null) {
                    String str = m2Var.f66993b.f66971a;
                    l0Var.a(str, bitmap, m2.c(str));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UrlImageCacheService", "onPostExecute mCurTaskItem is null", null);
            }
        }
        m2Var.f66993b = null;
        m2Var.e();
    }
}
