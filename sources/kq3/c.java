package kq3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import yy0.m0;
import yy0.n0;
import yy0.o0;

/* loaded from: classes3.dex */
public class c implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f293630a;

    public c(String str) {
        this.f293630a = str;
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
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
        return this.f293630a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f293630a;
    }

    @Override // yy0.o0
    public Bitmap f() {
        Resources resources = a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/shake/shakemedia/ui/ShakeAvatarDrawable$AlbumPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/shake/shakemedia/ui/ShakeAvatarDrawable$AlbumPicStrategy", "getNoSDCardBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f293630a;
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
                m2.n("MicroMsg.ShakeAvatarDrawable", e16, "", new Object[0]);
                m2.s("MicroMsg.ShakeAvatarDrawable", "save bitmap fail", null);
            }
        }
        m0Var.toString();
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return d.b(this.f293630a);
    }
}
