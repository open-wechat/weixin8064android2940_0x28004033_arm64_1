package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.GetHdHeadImageGalleryView;
import com.tencent.mm.ui.MMActivity;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class PreviewHdHeadImg extends MMActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f150786m = 0;

    /* renamed from: e, reason: collision with root package name */
    public GetHdHeadImageGalleryView f150787e;

    /* renamed from: f, reason: collision with root package name */
    public String f150788f;

    /* renamed from: g, reason: collision with root package name */
    public rt.h0 f150789g;

    /* renamed from: h, reason: collision with root package name */
    public String f150790h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f150791i = false;

    public static boolean K6(Bitmap bitmap, String str) {
        if (str != null && !str.equals("")) {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, str, true);
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreviewHdHeadImg", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreviewHdHeadImg", "saveBitmapToImage failed:" + e16.toString(), null);
            }
        }
        return false;
    }

    public final void L6(Bitmap bitmap, String str) {
        Bitmap bitmapCreateBitmap;
        if (bitmap == null) {
            return;
        }
        try {
            if (bitmap.getWidth() < 480) {
                float width = 480.0f / bitmap.getWidth();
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
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/setting/ui/setting/PreviewHdHeadImg", "showHDAvatar", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/setting/ui/setting/PreviewHdHeadImg", "showHDAvatar", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            } else {
                bitmapCreateBitmap = bitmap;
            }
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapCreateBitmap.getWidth();
            bitmapCreateBitmap.getHeight();
            this.f150787e.setHdHeadImage(bitmapCreateBitmap);
            this.f150787e.setHdHeadImagePath(str);
            this.f150790h = str;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreviewHdHeadImg", e16, "", new Object[0]);
        }
    }

    public final void M6() throws NoSuchAlgorithmException {
        if (!rg0.j1.u().l()) {
            tw4.u7.k(getContext(), null);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            L6(com.tencent.mm.modelavatar.b1.da().h(getContext()), null);
            return;
        }
        Bitmap bitmapBa = ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ba(this.f150788f, true);
        if (bitmapBa == null) {
            Resources resources = getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.bhm));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/PreviewHdHeadImg", "getDefaultAvatar", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/setting/ui/setting/PreviewHdHeadImg", "getDefaultAvatar", "()Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            bitmapBa = bitmapDecodeResource;
        }
        if (bitmapBa == null || bitmapBa.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "The avatar of %s is not in the cache, use default avatar", this.f150788f);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "The avatar of %s is in the cache", this.f150788f);
            this.f150787e.setThumbImage(bitmapBa);
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        Bitmap bitmapJ = com.tencent.mm.modelavatar.b1.da().j(this.f150788f);
        if (bitmapJ != null && !bitmapJ.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "The HDAvatar of %s is already exists", this.f150788f);
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            L6(bitmapJ, com.tencent.mm.modelavatar.b1.da().g(this.f150788f, true));
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
            this.f150789g = l0Var;
            l0Var.a(this.f150788f, new y2(this, bitmapBa));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bic;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws NoSuchAlgorithmException {
        setMMTitle(R.string.ipu);
        setActionbarColor(getResources().getColor(R.color.a9e));
        setNavigationbarColor(getResources().getColor(R.color.BW_0));
        this.f150788f = nt0.w1.s();
        this.f150791i = getIntent().getBooleanExtra("need_show_menu_choose", false);
        GetHdHeadImageGalleryView getHdHeadImageGalleryView = (GetHdHeadImageGalleryView) findViewById(R.id.ghs);
        this.f150787e = getHdHeadImageGalleryView;
        getHdHeadImageGalleryView.setUsername(this.f150788f);
        M6();
        addIconOptionMenu(0, R.raw.icons_outlined_more, new s2(this));
        setBackBtn(new t2(this));
        if (this.f150791i) {
            this.f150787e.postDelayed(new u2(this), 150L);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreviewHdHeadImg", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreviewHdHeadImg", "data is null!!!", null);
        }
        if (i17 != -1) {
            if (i16 == 2 || i16 == 4) {
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new z2(this));
                return;
            }
            return;
        }
        if (i16 != 2) {
            if (i16 != 4) {
                return;
            }
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new a3(this));
            if (intent == null) {
                return;
            }
            String stringExtra = intent.getStringExtra("CropImage_OutputPath");
            Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(this.f150790h);
            if (stringExtra == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreviewHdHeadImg", "crop picture failed", null);
                return;
            }
            L6(com.tencent.mm.sdk.platformtools.x.d0(stringExtra), null);
            boolean booleanExtra = intent.getBooleanExtra("CropImage_NeedCompress", true);
            rt.k0 k0Var = (rt.k0) bv4.n0.c(rt.k0.class);
            AppCompatActivity context = getContext();
            ((com.tencent.mm.feature.avatar.k0) k0Var).getClass();
            new com.tencent.mm.modelavatar.w0(context, stringExtra, false).b(1, new r2(this, bitmapD0), booleanExtra);
            return;
        }
        if (intent == null) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("CropImageMode", 1);
        intent2.putExtra("CropImage_Filter", true);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        intent2.putExtra("CropImage_OutputPath", com.tencent.mm.modelavatar.b1.da().g(nt0.w1.s() + ".crop", true));
        intent2.putExtra("CropImage_ImgPath", (String) null);
        intent2.putExtra("CropImage_from_scene", 3);
        ((com.tencent.mm.app.p7) hp3.g.b()).n(this, intent, intent2, py2.a.a(), 4, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        customfixStatusbar(true);
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        initView();
    }
}
