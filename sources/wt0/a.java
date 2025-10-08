package wt0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public enum a {
    ;


    /* renamed from: d, reason: collision with root package name */
    public static volatile WeakReference f416990d;

    public static Drawable h() {
        Bitmap bitmap;
        if (f416990d == null || (bitmap = (Bitmap) f416990d.get()) == null || bitmap.isRecycled()) {
            f416990d = new WeakReference(ao.b.decodeResource(a3.f181964e, R.raw.miniprogram_default_avatar, null));
        }
        y3.i iVar = new y3.i(a3.f181964e, (Bitmap) f416990d.get());
        iVar.b(true);
        return iVar;
    }

    public static a valueOf(String str) {
        s.e.a(Enum.valueOf(a.class, str));
        return null;
    }
}
