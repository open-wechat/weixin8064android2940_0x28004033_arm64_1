package lq3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import eq3.h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import yy0.m0;
import yy0.n0;
import yy0.o0;

/* loaded from: classes9.dex */
public class h implements o0 {

    /* renamed from: a */
    public final i f299298a;

    /* renamed from: b */
    public final String f299299b;

    public h(i iVar) {
        this.f299298a = null;
        this.f299299b = "";
        this.f299298a = iVar;
    }

    @Override // yy0.o0
    public boolean a() {
        return false;
    }

    @Override // yy0.o0
    public void b(m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return h() + "_tv";
    }

    @Override // yy0.o0
    public String e() {
        return h() + "_tv";
    }

    @Override // yy0.o0
    public Bitmap f() {
        Context context = a3.f181960a;
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/shake/util/TVImgGetStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/shake/util/TVImgGetStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        String str;
        i iVar = this.f299298a;
        return (iVar == null || (str = iVar.field_thumburl) == null) ? this.f299299b : str;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, m0 m0Var, String str) {
        if (m0.NET == m0Var) {
            try {
                x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException e16) {
                m2.n("MicroMsg.TVImgGetStrategy", e16, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        String str;
        i iVar = this.f299298a;
        if (iVar != null && (str = iVar.field_thumburl) != null) {
            return h0.da(str, "@S");
        }
        String str2 = this.f299299b;
        return str2 != null ? h0.da(str2, "@S") : "";
    }

    public h(String str) {
        this.f299298a = null;
        this.f299299b = "";
        this.f299299b = str;
    }
}
