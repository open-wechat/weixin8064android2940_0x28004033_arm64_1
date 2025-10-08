package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class d3 implements yy0.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f94991a;

    /* renamed from: b, reason: collision with root package name */
    public final String f94992b;

    /* renamed from: c, reason: collision with root package name */
    public final int f94993c;

    /* renamed from: d, reason: collision with root package name */
    public final int f94994d;

    public d3(String str, String str2, int i16, int i17) {
        this.f94991a = str;
        this.f94992b = str2;
        this.f94993c = i16;
        this.f94994d = i17;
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
        return this.f94991a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f94991a;
    }

    @Override // yy0.o0
    public Bitmap f() {
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkt));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavGetPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/fav/ui/FavGetPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f94992b;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        int i16;
        if (yy0.m0.NET == m0Var) {
            try {
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(vz1.o1.F());
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                OutputStream outputStreamI = null;
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                int i17 = this.f94993c;
                if (i17 > 0 && (i16 = this.f94994d) > 0) {
                    bitmap = com.tencent.mm.sdk.platformtools.x.f0(bitmap, i17, i16, true);
                }
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(l());
                r6Var.k();
                try {
                    try {
                        outputStreamI = com.tencent.mm.vfs.w6.I(r6Var);
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamI);
                        outputStreamI.flush();
                    } catch (FileNotFoundException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavGetPicStrategy", e16, "", new Object[0]);
                        if (outputStreamI != null) {
                        }
                    }
                    outputStreamI.close();
                } catch (Throwable th6) {
                    if (outputStreamI != null) {
                        outputStreamI.close();
                    }
                    throw th6;
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavGetPicStrategy", e17, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return vz1.o1.F() + rj.k.g(this.f94992b.getBytes());
    }
}
