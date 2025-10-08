package com.tencent.mm.plugin.game.model;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h2 implements yy0.o0 {

    /* renamed from: a */
    public final String f131893a;

    public h2(String str) {
        this.f131893a = str;
        z7 z7VarA = z7.a(vj0.b.z());
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
        if (z2VarO2.a()) {
            z2VarO2.f199952a.t(z2VarO2.f199953b);
        }
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
    }

    @Override // yy0.o0
    public void b(yy0.m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public yy0.n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return this.f131893a.hashCode() + "";
    }

    @Override // yy0.o0
    public String e() {
        return this.f131893a.hashCode() + "";
    }

    @Override // yy0.o0
    public Bitmap f() {
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/model/GetGamePicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/game/model/GetGamePicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f131893a;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) {
        if (yy0.m0.DISK == m0Var) {
            return bitmap;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetGamePicStrategy", e16, "", new Object[0]);
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return vj0.b.z() + rj.k.g(this.f131893a.getBytes());
    }
}
