package com.tencent.mm.pluginsdk.ui;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import java.util.HashSet;

@tw4.a(3)
/* loaded from: classes9.dex */
public class ProfileHdHeadImg extends MMSecDataActivity {

    /* renamed from: i */
    public static final /* synthetic */ int f179518i = 0;

    /* renamed from: e */
    public GetHdHeadImageGalleryView f179519e;

    /* renamed from: f */
    public String f179520f = null;

    /* renamed from: g */
    public String f179521g = null;

    /* renamed from: h */
    public com.tencent.mm.modelavatar.l0 f179522h;

    public final void L6(Bitmap bitmap, String str) {
        try {
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, 0.1f);
            ((x03.m0) zq4.e.a()).fa(this.f179520f, bitmapO0);
            if (bitmap.getWidth() < 480) {
                float width = 480 / bitmap.getWidth();
                Matrix matrix = new Matrix();
                matrix.postScale(width, width);
                int width2 = bitmap.getWidth();
                int height = bitmap.getHeight();
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(Boolean.TRUE);
                aVar.c(matrix);
                aVar.c(Integer.valueOf(height));
                aVar.c(Integer.valueOf(width2));
                aVar.c(0);
                aVar.c(0);
                aVar.c(bitmap);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/pluginsdk/ui/ProfileHdHeadImg", "showHDAvatar", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/pluginsdk/ui/ProfileHdHeadImg", "showHDAvatar", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapO0 = bitmapCreateBitmap;
            }
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapO0.getWidth();
            bitmapO0.getHeight();
            this.f179519e.setHdHeadImage(bitmapO0);
            this.f179519e.setHdHeadImagePath(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ProfileHdHeadImg", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bic;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0209  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(kq4.d.class);
    }
}
