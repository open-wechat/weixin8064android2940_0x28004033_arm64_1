package com.tencent.mm.pluginsdk.ui.tools;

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
public class v0 implements yy0.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f181465a;

    /* renamed from: b, reason: collision with root package name */
    public final String f181466b;

    /* renamed from: c, reason: collision with root package name */
    public final int f181467c;

    /* renamed from: d, reason: collision with root package name */
    public final int f181468d;

    public v0(String str, String str2, int i16, int i17) {
        this.f181465a = str;
        this.f181466b = str2;
        this.f181467c = i16;
        this.f181468d = i17;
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
        return this.f181465a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f181465a;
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
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/DefaultPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/pluginsdk/ui/tools/DefaultPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f181466b;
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
                int i17 = this.f181467c;
                if (i17 > 0 && (i16 = this.f181468d) > 0) {
                    bitmap = com.tencent.mm.sdk.platformtools.x.f0(bitmap, i17, i16, true);
                }
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(l());
                r6Var.k();
                OutputStream outputStreamI = null;
                try {
                    try {
                        outputStreamI = com.tencent.mm.vfs.w6.I(r6Var);
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamI);
                        outputStreamI.flush();
                    } catch (FileNotFoundException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DefaultPicStrategy", e16, "", new Object[0]);
                        if (outputStreamI != null) {
                        }
                    }
                    outputStreamI.close();
                } finally {
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DefaultPicStrategy", e17, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return py2.a.a() + "/" + rj.k.g(this.f181466b.getBytes());
    }
}
