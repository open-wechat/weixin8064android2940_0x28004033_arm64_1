package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PIntArray;
import com.tencent.mm.ui.base.MMHorList;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;

/* loaded from: classes13.dex */
public class FilterImageView extends LinearLayout {

    /* renamed from: r */
    public static final u2[] f196819r = {new u2(new t2("\u539f\u56fe", "\u539f\u5716", "Normal"), "icon.png", 0, 0, "MatteOrigin.jpg", 0), new u2(new t2("LOMO", "LOMO", "LOMO"), "nuowei_mask%02d.jpg", 2, 1, "0004.jpg", 2), new u2(new t2("\u9ea6\u7530", "\u9ea5\u7530", "Wheat"), "0062_%02d.jpg", 2, 2, "0062.jpg", 20), new u2(new t2("\u73bb\u7483\u955c", "\u73bb\u7483\u93e1", "Glossy"), "habi_mask%02d.jpg", 1, 3, "0005.jpg", 4), new u2(new t2("\u62cd\u7acb\u5f97", "\u62cd\u7acb\u5f97", "Polaroid"), "0063_%02d.jpg", 2, 4, "0063.jpg", 21), new u2(new t2("\u6e56\u6c34", "\u6e56\u6c34", "Lake"), "0061_%02d.jpg", 1, 5, "0061.jpg", 19), new u2(new t2("\u9ec4\u660f", "\u9ec3\u660f", "Twilight"), "0030_mask%01d.jpg", 1, 6, "0030.jpg", 7), new u2(new t2("\u9ed1\u767d", "\u9ed1\u767d", "B&W"), "0065_%02d.jpg", 1, 7, "0065.jpg", 22), new u2(new t2("\u94dc\u7248\u753b", "\u9285\u7248\u756b", "Aquatint"), "0032_mask%01d.jpg", 1, 8, "0032.jpg", 9), new u2(new t2("\u5706\u73e0\u7b14", "\u5713\u73e0\u7b46", "Pen"), "0035_mask%01d.jpg", 1, 9, "0035.jpg", 18), new u2(new t2("\u6d77\u62a5", "\u6d77\u5831", "Poster"), "0036_mask%01d.jpg", 0, 10, "0036.jpg", 17), new u2(new t2("\u7d20\u63cf", "\u7d20\u63cf", "Portrait"), "icon.jpg", 0, 11, "0040.jpg", 12)};

    /* renamed from: d */
    public final Activity f196820d;

    /* renamed from: e */
    public int[] f196821e;

    /* renamed from: f */
    public View f196822f;

    /* renamed from: g */
    public ImageView f196823g;

    /* renamed from: h */
    public CropImageView f196824h;

    /* renamed from: i */
    public Bitmap f196825i;

    /* renamed from: m */
    public MMHorList f196826m;

    /* renamed from: n */
    public s2 f196827n;

    /* renamed from: o */
    public int f196828o;

    /* renamed from: p */
    public Runnable f196829p;

    /* renamed from: q */
    public Runnable f196830q;

    public FilterImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196828o = 0;
        Activity activity = (Activity) context;
        this.f196820d = activity;
        View viewInflate = View.inflate(activity, R.layout.a3a, this);
        this.f196824h = (CropImageView) viewInflate.findViewById(R.id.cn6);
        this.f196823g = (ImageView) viewInflate.findViewById(R.id.cne);
        this.f196822f = viewInflate.findViewById(R.id.cn_);
        this.f196824h.setOnTouchListener(null);
        this.f196826m = (MMHorList) viewInflate.findViewById(R.id.cn3);
        s2 s2Var = new s2(this);
        this.f196827n = s2Var;
        this.f196826m.setAdapter((ListAdapter) s2Var);
        this.f196826m.invalidate();
        this.f196826m.setOnItemClickListener(new q2(this));
    }

    public static boolean a(FilterImageView filterImageView, String str, int i16, int i17) throws IOException {
        if (i17 == 0) {
            Bitmap bitmap = filterImageView.f196825i;
            bitmap.setPixels(filterImageView.f196821e, 0, bitmap.getWidth(), 0, 0, filterImageView.f196825i.getWidth(), filterImageView.f196825i.getHeight());
            filterImageView.f196824h.invalidate();
            return true;
        }
        int width = filterImageView.f196825i.getWidth() * filterImageView.f196825i.getHeight();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i16, width);
        int i18 = 0;
        while (true) {
            InputStream inputStreamOpen = null;
            if (i18 >= i16) {
                PIntArray pIntArray = new PIntArray();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", "src.len:" + filterImageView.f196821e.length, null);
                for (int i19 = 0; i19 < iArr.length; i19++) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", "mask[" + i19 + "].len:" + iArr[i19].length, null);
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", "before filter", null);
                ImgFilter.FilterInt(i17, filterImageView.f196821e, iArr, i16, filterImageView.f196825i.getWidth(), filterImageView.f196825i.getHeight(), pIntArray);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", "after filter", null);
                Bitmap bitmap2 = filterImageView.f196825i;
                bitmap2.setPixels(pIntArray.value, 0, bitmap2.getWidth(), 0, 0, filterImageView.f196825i.getWidth(), filterImageView.f196825i.getHeight());
                filterImageView.f196824h.invalidate();
                return true;
            }
            String str2 = String.format(str, Integer.valueOf(i18));
            try {
                try {
                    inputStreamOpen = filterImageView.f196820d.getAssets().open("filter/" + str2);
                    byte[] bArr = new byte[width];
                    inputStreamOpen.read(bArr);
                    Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bArr);
                    inputStreamOpen.close();
                    inputStreamOpen.close();
                    if (bitmapC == null) {
                        break;
                    }
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapC, filterImageView.f196825i.getWidth(), filterImageView.f196825i.getHeight(), true);
                    if (bitmapC != bitmapCreateScaledBitmap) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilterView", "recycle bitmap:%s", bitmapC.toString());
                        bitmapC.recycle();
                    }
                    if (bitmapCreateScaledBitmap == null) {
                        break;
                    }
                    bitmapCreateScaledBitmap.getPixels(iArr[i18], 0, bitmapCreateScaledBitmap.getWidth(), 0, 0, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilterView", "recycle bitmap:%s", bitmapCreateScaledBitmap.toString());
                    bitmapCreateScaledBitmap.recycle();
                    i18++;
                } catch (Exception e16) {
                    throw e16;
                }
            } catch (Throwable th6) {
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                throw th6;
            }
        }
        return false;
    }

    public void b(String str, int i16) {
        int i17 = i16 % 180;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilterView", "filePath before fiterBmp:" + str, null);
        Bitmap bitmap = this.f196825i;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f196825i = com.tencent.mm.sdk.platformtools.x.s0(com.tencent.mm.sdk.platformtools.x.O(str, 480, 480, false), i16);
        }
        this.f196825i.getWidth();
        this.f196825i.getHeight();
        int[] iArr = new int[this.f196825i.getWidth() * this.f196825i.getHeight()];
        this.f196821e = iArr;
        Bitmap bitmap2 = this.f196825i;
        bitmap2.getPixels(iArr, 0, bitmap2.getWidth(), 0, 0, this.f196825i.getWidth(), this.f196825i.getHeight());
        this.f196824h.setImageBitmap(this.f196825i);
    }

    public View getCropAreaView() {
        return this.f196822f;
    }

    public CropImageView getCropImageIV() {
        return this.f196824h;
    }

    public Bitmap getFilterBmp() {
        return this.f196825i;
    }

    public int getFilterId() {
        return this.f196828o;
    }

    public void setCropMaskBackground(int i16) {
        ImageView imageView = this.f196823g;
        if (imageView != null) {
            imageView.setBackgroundResource(i16);
        }
    }

    public void setCropMaskVisible(int i16) {
        ImageView imageView = this.f196823g;
        if (imageView != null) {
            imageView.setVisibility(i16);
        }
    }

    public void setImage(Bitmap bitmap) {
        this.f196825i = bitmap;
    }

    public void setLimitZoomIn(boolean z16) {
        CropImageView cropImageView = this.f196824h;
        if (cropImageView != null) {
            cropImageView.setLimitZoomIn(z16);
        }
    }

    public void setMatrix(Matrix matrix) {
        CropImageView cropImageView = this.f196824h;
        if (cropImageView != null) {
            cropImageView.setImageMatrix(matrix);
        }
    }

    public void setOnConfirmImp(Runnable runnable) {
        this.f196829p = runnable;
    }

    public void setOnExitImp(Runnable runnable) {
        this.f196830q = runnable;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (i16 == 0) {
            this.f196827n.notifyDataSetChanged();
            this.f196826m.invalidate();
        }
        super.setVisibility(i16);
    }
}
