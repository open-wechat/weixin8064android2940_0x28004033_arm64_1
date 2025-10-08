package fa1;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.cf;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.utils.m3;
import q03.r;

/* loaded from: classes6.dex */
public class e extends s83.i {

    /* renamed from: q */
    public final k6 f227597q;

    /* renamed from: r */
    public final d f227598r;

    public e(k6 k6Var) {
        super(null);
        this.f227598r = new d(this);
        this.f227597q = k6Var;
    }

    public static Bitmap u(Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / 1.0f), (int) (bitmap.getHeight() / 1.0f), true);
        bitmap.recycle();
        Matrix matrix = new Matrix();
        matrix.postRotate(90.0f);
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        je0.a aVar = new je0.a();
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Boolean.TRUE);
        aVar.c(matrix);
        aVar.c(Integer.valueOf(height));
        aVar.c(Integer.valueOf(width));
        aVar.c(0);
        aVar.c(0);
        aVar.c(bitmapCreateScaledBitmap);
        Object obj = new Object();
        ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/appbrand/multitask/AppBrandMultiTaskPageAdapter", "getScaledRotateBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar.a(0), ((Integer) aVar.a(1)).intValue(), ((Integer) aVar.a(2)).intValue(), ((Integer) aVar.a(3)).intValue(), ((Integer) aVar.a(4)).intValue(), (Matrix) aVar.a(5), ((Boolean) aVar.a(6)).booleanValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/multitask/AppBrandMultiTaskPageAdapter", "getScaledRotateBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        bitmapCreateScaledBitmap.recycle();
        return bitmapCreateBitmap;
    }

    @Override // s83.i, s83.c
    public boolean c() {
        k6 k6Var = this.f227597q;
        return !(k6Var != null ? k6Var.L1() : false);
    }

    @Override // s83.i, s83.c
    public void f(s83.b bVar) {
        super.f(bVar);
        if (!m3.b(getActivity()) || getActivity().getResources().getConfiguration().orientation == 2) {
            return;
        }
        ((ViewGroup) getContentView().getParent()).setBackground(null);
    }

    @Override // s83.i, s83.c
    public boolean g() {
        if (!b.f227592a) {
            return super.g();
        }
        k6 k6Var = this.f227597q;
        return (k6Var.L1() || k6Var.w2() || k6Var.t0() || cf.a(k6Var)) ? false : true;
    }

    @Override // s83.i, s83.c
    public Activity getActivity() {
        k6 k6Var = this.f227597q;
        if (k6Var != null) {
            return k6Var.U();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0049  */
    @Override // s83.i, s83.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap getBitmap() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fa1.e.getBitmap():android.graphics.Bitmap");
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        k6 k6Var = this.f227597q;
        if (k6Var != null) {
            return k6Var.f70478r;
        }
        return null;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        return getContentView();
    }

    @Override // s83.i, s83.c
    public void h(s83.a aVar) {
        this.f353839h = aVar;
    }

    @Override // s83.i, s83.c
    public void k(boolean z16, b93.e eVar) {
        k6 k6Var = this.f227597q;
        if (k6Var != null) {
            if (getActivity() instanceof AppBrandUI) {
                ((AppBrandUI) getActivity()).B = !z16;
            }
            k6Var.a2();
        }
    }

    @Override // s83.i, s83.c
    public void l() {
    }

    @Override // s83.i
    public boolean q() {
        if (b.f227592a) {
            return true;
        }
        return this instanceof r;
    }
}
