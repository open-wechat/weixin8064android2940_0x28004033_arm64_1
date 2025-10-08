package com.tencent.mm.plugin.fts;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;

/* loaded from: classes3.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final j f129525d;

    public m(n nVar, j jVar) {
        this.f129525d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap;
        j jVar = this.f129525d;
        try {
            z7 z7VarA = z7.a(jVar.f129222a);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if ((!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) || (bitmap = jVar.f129223b) == null || bitmap.isRecycled()) {
                return;
            }
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.x.z0(jVar.f129223b, 100, Bitmap.CompressFormat.PNG, jVar.f129222a, false);
            System.currentTimeMillis();
        } catch (IOException e16) {
            m2.n("MicroMsg.FTS.FTSImageLoader", e16, "", new Object[0]);
        }
    }
}
