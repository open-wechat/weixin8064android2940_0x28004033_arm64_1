package qt2;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public class f3 implements rj.h {

    /* renamed from: a */
    public final /* synthetic */ i3 f339808a;

    public f3(i3 i3Var) {
        this.f339808a = i3Var;
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        Bitmap bitmap = (Bitmap) obj2;
        if (bitmap == null || bitmap.isRecycled() || this.f339808a.f339868h.indexOfKey(bitmap.hashCode()) >= 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ImageAdapter", "bitmap recycle %s", bitmap.toString());
        bitmap.recycle();
    }
}
