package x34;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f419907d;

    /* renamed from: e */
    public final /* synthetic */ String f419908e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f419909f;

    public z(Bitmap bitmap, String str, di5.a aVar) {
        this.f419907d = bitmap;
        this.f419908e = str;
        this.f419909f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f419907d;
        di5.a aVar = this.f419909f;
        String str = this.f419908e;
        try {
            if (!l0.f419878a.a(bitmap, "", str)) {
                m2.j("MicroMsg.TaskBar.PluginTaskBar", "saveBitmapToImageProtected convertBmp2Wxam fail, saveBitmapToImage ret:%b", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, false)));
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
