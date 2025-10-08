package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;

@Deprecated
/* loaded from: classes13.dex */
public class CropImageNewUI extends MMActivity {

    /* renamed from: u */
    public static final /* synthetic */ int f196775u = 0;

    /* renamed from: e */
    public int f196776e;

    /* renamed from: g */
    public FilterImageView f196778g;

    /* renamed from: h */
    public LinearLayout f196779h;

    /* renamed from: i */
    public CropImageView f196780i;

    /* renamed from: m */
    public ImageView f196781m;

    /* renamed from: n */
    public View f196782n;

    /* renamed from: p */
    public String f196784p;

    /* renamed from: f */
    public int f196777f = 0;

    /* renamed from: o */
    public int f196783o = 0;

    /* renamed from: q */
    public boolean f196785q = false;

    /* renamed from: r */
    public boolean f196786r = false;

    /* renamed from: s */
    public boolean f196787s = false;

    /* renamed from: t */
    public int f196788t = 0;

    /* JADX WARN: Removed duplicated region for block: B:377:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0473  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean K6(com.tencent.mm.ui.tools.CropImageNewUI r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.CropImageNewUI.K6(com.tencent.mm.ui.tools.CropImageNewUI):boolean");
    }

    public static void L6(CropImageNewUI cropImageNewUI, CropImageView cropImageView, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapN6;
        int width;
        int height;
        Bitmap bitmapCreateBitmap;
        boolean z16 = cropImageNewUI.f196787s;
        if (cropImageView == null || view == null || z16) {
            return;
        }
        cropImageNewUI.f196787s = true;
        Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.k(cropImageView.getBmp().getWidth(), cropImageView.getBmp().getHeight(), Bitmap.Config.RGB_565, false);
        if (bitmapK == null) {
            cropImageNewUI.setResult(-1);
            cropImageNewUI.finish();
            return;
        }
        Canvas canvas = new Canvas(bitmapK);
        canvas.translate(cropImageView.getScrollX(), cropImageView.getScrollY());
        cropImageView.draw(canvas);
        float[] fArr = new float[9];
        cropImageView.getImageMatrix().getValues(fArr);
        int left = view.getLeft();
        int top = view.getTop();
        int width2 = view.getWidth();
        float f16 = fArr[0];
        if (f16 == 0.0f) {
            f16 = fArr[1];
        }
        Math.abs(f16);
        Matrix imageMatrix = cropImageView.getImageMatrix();
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 3, 3);
        float[] fArr3 = new float[9];
        imageMatrix.getValues(fArr3);
        for (int i16 = 0; i16 < 3; i16++) {
            for (int i17 = 0; i17 < 3; i17++) {
                fArr2[i16][i17] = fArr3[(i16 * 3) + i17];
            }
        }
        float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 3, 3);
        int i18 = 0;
        while (i18 < 3) {
            int i19 = 0;
            while (i19 < 3) {
                fArr4[i18][i19] = i18 == i19 ? 1.0f : 0.0f;
                i19++;
            }
            i18++;
        }
        for (int i26 = 0; i26 < 3; i26++) {
            float f17 = fArr2[i26][i26];
            if (f17 == 0.0f) {
                int i27 = i26 + 1;
                while (true) {
                    if (i27 >= 3) {
                        break;
                    }
                    if (fArr2[i27][i26] == 0.0f) {
                        i27++;
                    } else {
                        for (int i28 = 0; i28 < 3; i28++) {
                            float[] fArr5 = fArr2[i27];
                            float f18 = fArr5[i28];
                            float[] fArr6 = fArr2[i26];
                            fArr5[i28] = fArr6[i28];
                            fArr6[i28] = f18;
                            float[] fArr7 = fArr4[i27];
                            float f19 = fArr7[i28];
                            float[] fArr8 = fArr4[i26];
                            fArr7[i28] = fArr8[i28];
                            fArr8[i28] = f19;
                        }
                    }
                }
                f17 = fArr2[i26][i26];
            }
            for (int i29 = 0; i29 < 3; i29++) {
                float[] fArr9 = fArr2[i26];
                fArr9[i29] = fArr9[i29] / f17;
                float[] fArr10 = fArr4[i26];
                fArr10[i29] = fArr10[i29] / f17;
            }
            for (int i36 = 0; i36 < 3; i36++) {
                if (i36 != i26) {
                    float f26 = fArr2[i36][i26];
                    for (int i37 = 0; i37 < 3; i37++) {
                        float[] fArr11 = fArr2[i36];
                        fArr11[i37] = fArr11[i37] - (fArr2[i26][i37] * f26);
                        float[] fArr12 = fArr4[i36];
                        fArr12[i37] = fArr12[i37] - (fArr4[i26][i37] * f26);
                    }
                }
            }
        }
        try {
            if (cropImageNewUI.f196788t == 1) {
                int i38 = (int) (width2 * 0.125d);
                bitmapN6 = N6(fArr4, left, top + i38, left + width2, (top + width2) - i38, cropImageView);
            } else {
                bitmapN6 = N6(fArr4, left, top, left + width2, top + width2, cropImageView);
            }
        } catch (Throwable unused) {
            bitmapN6 = null;
        }
        if (bitmapN6 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CropImageUI", "doCropImage: error", null);
            cropImageNewUI.setResult(-1);
            cropImageNewUI.finish();
            return;
        }
        bitmapN6.getWidth();
        bitmapN6.getHeight();
        if (cropImageNewUI.f196788t != 1 && (width = bitmapN6.getWidth()) != (height = bitmapN6.getHeight())) {
            if (width > height) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(height));
                arrayList.add(0);
                arrayList.add(Integer.valueOf((width - height) / 2));
                arrayList.add(bitmapN6);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "doCropImage", "(Lcom/tencent/mm/ui/tools/CropImageView;Landroid/view/View;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/tools/CropImageNewUI", "doCropImage", "(Lcom/tencent/mm/ui/tools/CropImageView;Landroid/view/View;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(width));
                arrayList2.add(Integer.valueOf(width));
                arrayList2.add(Integer.valueOf((height - width) / 2));
                arrayList2.add(0);
                arrayList2.add(bitmapN6);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "doCropImage", "(Lcom/tencent/mm/ui/tools/CropImageView;Landroid/view/View;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/ui/tools/CropImageNewUI", "doCropImage", "(Lcom/tencent/mm/ui/tools/CropImageView;Landroid/view/View;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            }
            bitmapN6 = bitmapCreateBitmap;
        }
        String stringExtra = cropImageNewUI.getIntent().getStringExtra("CropImage_OutputPath");
        if (stringExtra == null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(vj0.b.m());
            sb6.append(rj.k.g((cropImageNewUI.f196784p + System.currentTimeMillis()).getBytes()));
            sb6.append("_crop.jpg");
            stringExtra = sb6.toString();
        }
        if (cropImageNewUI.P6(bitmapN6, stringExtra, true)) {
            Intent intent = new Intent();
            intent.putExtra("CropImage_OutputPath", stringExtra);
            FilterImageView filterImageView = cropImageNewUI.f196778g;
            if (filterImageView != null) {
                intent.putExtra("CropImage_filterId", filterImageView.getFilterId());
            }
            cropImageNewUI.setResult(-1, intent);
        } else {
            cropImageNewUI.setResult(-1);
        }
        cropImageNewUI.finish();
    }

    public static void M6(CropImageNewUI cropImageNewUI, boolean z16) throws Throwable {
        String stringExtra = cropImageNewUI.getIntent().getStringExtra("CropImage_OutputPath");
        if (yy0.t1.b(stringExtra)) {
            stringExtra = cropImageNewUI.f196784p;
        } else {
            byte[] bArrO = com.tencent.mm.vfs.w6.O(cropImageNewUI.f196784p, 0, -1);
            com.tencent.mm.vfs.w6.T(stringExtra, bArrO, 0, bArrO.length);
        }
        Intent intent = new Intent();
        intent.putExtra("CropImage_Compress_Img", z16);
        intent.putExtra("CropImage_OutputPath", stringExtra);
        intent.putExtra("CropImage_rotateCount", cropImageNewUI.f196780i.getRotateCount() % 4);
        FilterImageView filterImageView = cropImageNewUI.f196778g;
        if (filterImageView != null) {
            intent.putExtra("CropImage_filterId", filterImageView.getFilterId());
        }
        intent.putExtra("from_source", cropImageNewUI.getIntent().getIntExtra("from_source", 0));
        cropImageNewUI.setResult(-1, intent);
        cropImageNewUI.finish();
    }

    public static Bitmap N6(float[][] fArr, float f16, float f17, float f18, float f19, CropImageView cropImageView) {
        if (cropImageView == null) {
            return null;
        }
        float[] fArr2 = {f16, f17, 1.0f};
        float[] fArr3 = {f18, f19, 1.0f};
        float[] fArr4 = new float[3];
        int i16 = 0;
        while (true) {
            float f26 = 0.0f;
            if (i16 >= 3) {
                break;
            }
            for (int i17 = 0; i17 < 3; i17++) {
                f26 += fArr[i16][i17] * fArr2[i17];
            }
            fArr4[i16] = f26;
            i16++;
        }
        float[] fArr5 = new float[3];
        for (int i18 = 0; i18 < 3; i18++) {
            float f27 = 0.0f;
            for (int i19 = 0; i19 < 3; i19++) {
                f27 += fArr[i18][i19] * fArr3[i19];
            }
            fArr5[i18] = f27;
        }
        int iMin = (int) Math.min(fArr4[0], fArr5[0]);
        int iMin2 = (int) Math.min(fArr4[1], fArr5[1]);
        if (iMin < 0) {
            iMin = 0;
        }
        if (iMin2 < 0) {
            iMin2 = 0;
        }
        int iAbs = (int) Math.abs(fArr4[0] - fArr5[0]);
        int iAbs2 = (int) Math.abs(fArr4[1] - fArr5[1]);
        Matrix matrix = new Matrix();
        int rotateCount = cropImageView.getRotateCount() % 4;
        if (rotateCount == 0) {
            matrix.setRotate(0.0f, iAbs / 2, iAbs2 / 2);
        } else if (rotateCount == 1) {
            matrix.setRotate(90.0f, iAbs / 2, iAbs2 / 2);
        } else if (rotateCount == 2) {
            matrix.setRotate(180.0f, iAbs / 2, iAbs2 / 2);
        } else if (rotateCount == 3) {
            matrix.setRotate(270.0f, iAbs / 2, iAbs2 / 2);
        }
        Bitmap bmp = cropImageView.getBmp();
        if (iMin + iAbs > bmp.getWidth()) {
            iAbs = bmp.getWidth() - iMin;
        }
        if (iMin2 + iAbs2 > bmp.getHeight()) {
            iAbs2 = bmp.getHeight() - iMin2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropImageUI", "rawWidth:%d, rawHeigth:%d, originalLX:%d, originalTY:%d, realWidth:%d, realHeight:%d", Integer.valueOf(bmp.getWidth()), Integer.valueOf(bmp.getHeight()), Integer.valueOf(iMin), Integer.valueOf(iMin2), Integer.valueOf(iAbs), Integer.valueOf(iAbs2));
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(iAbs2));
        aVar.c(Integer.valueOf(iAbs));
        aVar.c(Integer.valueOf(iMin2));
        aVar.c(Integer.valueOf(iMin));
        aVar.c(bmp);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/ui/tools/CropImageNewUI", "corpByMaptoOriginalImg", "([[FFFFFLcom/tencent/mm/ui/tools/CropImageView;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/tools/CropImageNewUI", "corpByMaptoOriginalImg", "([[FFFFFLcom/tencent/mm/ui/tools/CropImageView;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    public final Bitmap O6(int i16, int i17) throws Throwable {
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(this.f196784p, i17, i16, true);
        if (this.f196783o == 0) {
            return bitmapO;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setRotate(this.f196783o, bitmapO.getWidth() / 2, bitmapO.getHeight() / 2);
        int width = bitmapO.getWidth();
        int height = bitmapO.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapO);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/ui/tools/CropImageNewUI", "getCopeBackImg", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/tools/CropImageNewUI", "getCopeBackImg", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        if (bitmapO != bitmapCreateBitmap) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropImageUI", "recycle bitmap:%s", bitmapO.toString());
            bitmapO.recycle();
        }
        return bitmapCreateBitmap;
    }

    public final boolean P6(Bitmap bitmap, String str, boolean z16) {
        if (str != null && !str.equals("")) {
            try {
                int i16 = this.f196788t;
                if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 30, Bitmap.CompressFormat.JPEG, str, z16);
                } else if (i16 == 2) {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 80, Bitmap.CompressFormat.JPEG, str, z16);
                } else {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str, z16);
                }
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CropImageUI", e16, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CropImageUI", "saveBitmapToImage failed:" + e16.toString(), null);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void activateBroadcast(boolean z16) {
        if (z16) {
            tw4.m9.a(z16, new Intent().putExtra("classname", getClass().getName()).putExtra("main_process", false));
        } else {
            super.activateBroadcast(z16);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a3b;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        this.f196779h = (LinearLayout) findViewById(R.id.cng);
        this.f196781m = (ImageView) findViewById(R.id.cne);
        this.f196782n = findViewById(R.id.cn_);
        int intExtra = getIntent().getIntExtra("CropImageMode", 0);
        this.f196776e = intExtra;
        nh5.a.g("the image mode must be set", intExtra != 0);
        this.f196788t = getIntent().getIntExtra("CropImage_from_scene", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("CropImage_Filter", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("CropImage_DirectlyIntoFilter", false);
        if (booleanExtra) {
            b2 b2Var = new b2(this);
            c2 c2Var = new c2(this);
            FilterImageView filterImageView = (FilterImageView) findViewById(R.id.cn7);
            this.f196778g = filterImageView;
            filterImageView.setOnConfirmImp(b2Var);
            this.f196778g.setOnExitImp(c2Var);
        }
        this.f196787s = false;
        CropImageView cropImageView = (CropImageView) findViewById(R.id.cnh);
        this.f196780i = cropImageView;
        cropImageView.post(new o1(this));
        this.f196780i.setOnShortClick(new t1(this));
        ((Button) findViewById(R.id.cni)).setOnClickListener(new g1(this));
        Button button = (Button) findViewById(R.id.cnj);
        button.setOnClickListener(new h1(this));
        Button button2 = (Button) findViewById(R.id.cnk);
        button2.setOnClickListener(new i1(this));
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new j1(this), true);
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(new k1(this), true);
        button.setOnTouchListener(new l1(this, e4Var));
        button2.setOnTouchListener(new m1(this, e4Var2));
        int i16 = this.f196776e;
        if (i16 == 1) {
            e1 e1Var = new e1(this);
            f1 f1Var = new f1(this);
            FilterImageView filterImageView2 = (FilterImageView) findViewById(R.id.cn7);
            this.f196778g = filterImageView2;
            filterImageView2.setOnConfirmImp(e1Var);
            this.f196778g.setOnExitImp(f1Var);
            this.f196778g.setLimitZoomIn(false);
            FilterImageView filterImageView3 = this.f196778g;
            CropImageView cropImageView2 = filterImageView3.f196824h;
            if (cropImageView2 != null) {
                cropImageView2.setScaleType(ImageView.ScaleType.MATRIX);
                CropImageView cropImageView3 = filterImageView3.f196824h;
                cropImageView3.setOnTouchListener(cropImageView3.C);
            }
            this.f196778g.setCropMaskVisible(0);
            if (this.f196788t == 1) {
                this.f196778g.setCropMaskBackground(R.drawable.bko);
            }
        } else if (i16 == 2) {
            this.f196780i.setEnableOprate(false);
            View viewFindViewById = findViewById(R.id.cn2);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.cna);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (i16 == 3) {
            this.f196779h.setVisibility(8);
        } else if (i16 == 5) {
            int intExtra2 = getIntent().getIntExtra("CropImage_CompressType", 1);
            boolean booleanExtra3 = getIntent().getBooleanExtra("CropImage_BHasHD", false);
            if (intExtra2 == 1 || !booleanExtra3) {
                View viewFindViewById3 = findViewById(R.id.cna);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initFooterBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/ui/tools/CropImageNewUI", "initFooterBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View viewFindViewById4 = findViewById(R.id.cna);
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initFooterBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/ui/tools/CropImageNewUI", "initFooterBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Button button3 = (Button) findViewById(R.id.cnb);
                button3.setBackgroundResource(R.drawable.k3);
                button3.setPadding(25, 8, 25, 8);
                button3.setOnClickListener(new n1(this));
            }
        }
        int i17 = this.f196776e;
        u1 u1Var = new u1(this, booleanExtra, booleanExtra2);
        com.tencent.mm.ui.xa xaVar = com.tencent.mm.ui.xa.GREEN;
        if (i17 == 5) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, u1Var);
        } else if (i17 == 4) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, u1Var);
            View viewFindViewById5 = findViewById(R.id.cna);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Button button4 = (Button) findViewById(R.id.cnb);
            button4.setText(R.string.bm0);
            button4.setOnClickListener(new v1(this));
        } else {
            addTextOptionMenu(0, getString(R.string.bm4), u1Var, null, xaVar);
        }
        if (booleanExtra && booleanExtra2) {
            addTextOptionMenu(0, getString(R.string.bm0), u1Var, null, xaVar);
        }
        setBackBtn(new w1(this));
        if (this.f196776e == 6) {
            View viewFindViewById6 = findViewById(R.id.cna);
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/ui/tools/CropImageNewUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            addTextOptionMenu(0, getString(R.string.bm4), new z1(this), null, xaVar);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        if (i16 == 1 || i16 == 2) {
            this.f196780i.post(new a2(this));
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        CropImageView cropImageView = this.f196780i;
        if (cropImageView != null) {
            Bitmap bitmap = cropImageView.f196790e;
            if (bitmap != null && !bitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropImageView", "recycle bitmap:%s", cropImageView.f196790e.toString());
                cropImageView.f196790e.recycle();
            }
            de5.c cVar = cropImageView.f196804v;
            if (cVar != null) {
                cVar.cancel(false);
                cropImageView.f196804v = null;
            }
            cropImageView.f196805w.removeCallbacksAndMessages(null);
            cropImageView.f196806x.removeCallbacksAndMessages(null);
        }
        FilterImageView filterImageView = this.f196778g;
        if (filterImageView != null) {
            filterImageView.f196821e = null;
            Bitmap bitmap2 = filterImageView.f196825i;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilterView", "recycle bitmap:%s", filterImageView.f196825i.toString());
                filterImageView.f196825i.recycle();
            }
            filterImageView.f196825i = null;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setRequestedOrientation(1);
    }
}
