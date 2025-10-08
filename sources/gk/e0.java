package gk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import qe0.u0;
import qe0.w0;
import qe0.z0;

/* loaded from: classes13.dex */
public class e0 extends b {

    /* renamed from: s */
    public float f247768s;

    /* renamed from: t */
    public float f247769t;

    /* renamed from: u */
    public float f247770u;

    /* renamed from: v */
    public float f247771v;

    /* renamed from: x */
    public Bitmap f247773x;

    /* renamed from: q */
    public boolean f247766q = true;

    /* renamed from: r */
    public boolean f247767r = false;

    /* renamed from: w */
    public final Path f247772w = new Path();

    /* renamed from: y */
    public final LinkedList f247774y = new LinkedList();

    /* renamed from: z */
    public gf0.i f247775z = gf0.i.ONE;
    public final qe0.y A = new qe0.y();
    public boolean B = false;
    public ArrayList C = new ArrayList();

    public static void F(e0 e0Var, gf0.k kVar) {
        if (e0Var.l() != null) {
            e0Var.l().M3();
        }
        super.D(true);
        e0Var.q();
    }

    @Override // gk.b
    public void B() {
        super.D(true);
    }

    @Override // gk.b
    public void D(boolean z16) {
        super.D(z16);
    }

    @Override // gk.b
    /* renamed from: G */
    public ul.s d() {
        return (ul.s) super.d();
    }

    public void H(boolean z16) {
        m2.j("MicroMsg.MosaicArtist", "setInEraser %b", Boolean.valueOf(z16));
        this.B = z16;
    }

    @Override // gk.b
    public a m() {
        return a.MOSAIC;
    }

    @Override // gk.b
    public void s() {
        Bitmap bitmapCreateBitmap;
        int iWidth;
        int iHeight;
        super.s();
        Bitmap bitmap = ((qq4.n) this.f247721a).f339134f;
        if (bitmap == null) {
            m2.e("MicroMsg.MosaicArtist", "[generateMosaicImage] bitmap is null", null);
            bitmapCreateBitmap = null;
        } else {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int iB = w55.g.b(6.0f);
            Bitmap.Config config = Bitmap.Config.RGB_565;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/artists/MosaicArtist", "generateMosaicImage", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/artists/MosaicArtist", "generateMosaicImage", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f16 = iB;
            int iCeil = (int) Math.ceil(width / f16);
            int iCeil2 = (int) Math.ceil(height / f16);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            for (int i16 = 0; i16 < iCeil; i16++) {
                int i17 = 0;
                while (i17 < iCeil2) {
                    int i18 = iB * i16;
                    int i19 = iB * i17;
                    int i26 = i18 + iB;
                    if (i26 > width) {
                        i26 = width;
                    }
                    int i27 = i19 + iB;
                    int i28 = width;
                    if (i27 > height) {
                        i27 = height;
                    }
                    int pixel = bitmap.getPixel(i18, i19);
                    Bitmap bitmap2 = bitmap;
                    Rect rect = new Rect(i18, i19, i26, i27);
                    paint.setColor(pixel);
                    canvas.drawRect(rect, paint);
                    i17++;
                    width = i28;
                    bitmap = bitmap2;
                }
            }
        }
        this.f247773x = bitmapCreateBitmap;
        Rect imageBitmapRect = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getImageBitmapRect();
        if (imageBitmapRect.isEmpty() || !((qq4.n) this.f247721a).f339129a.getBaseBoardView().e()) {
            iWidth = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getBoardRect().width();
            iHeight = ((qq4.n) this.f247721a).f339129a.getBaseBoardView().getBoardRect().height();
        } else {
            iWidth = imageBitmapRect.width();
            iHeight = imageBitmapRect.height();
        }
        if (iWidth > 0 && iHeight > 0) {
            ul.s sVarD = d();
            sVarD.f373972h = iWidth;
            sVarD.f373973i = iHeight;
        }
        e0$$a e0__a = new e0$$a(this);
        qe0.y yVar = this.A;
        yVar.getClass();
        m2.j("MicroMsg.ImproveEditEraserHelper", "setMosaicSelectCallback", null);
        yVar.f335984e = e0__a;
    }

    @Override // gk.b
    public void v() {
        super.v();
        Bitmap bitmap = this.f247773x;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f247773x.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x01d6  */
    @Override // gk.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean w(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk.e0.w(android.view.MotionEvent):boolean");
    }

    @Override // gk.b
    public void x(Canvas canvas) {
        canvas.save();
        canvas.clipRect(this.f247723c);
        gf0.i iVar = this.f247775z;
        if (iVar == gf0.i.ONE) {
            u(canvas);
            new gf0.k(this.f247775z, this.f247772w, 1.0f / k(), this.f247773x).a(canvas, false, false, null);
        } else if (iVar == gf0.i.TWO) {
            new gf0.k(this.f247775z, new LinkedList(this.f247774y), 1.0f / k()).a(new Canvas(e()), false, false, null);
            u(canvas);
        }
        canvas.restore();
    }

    @Override // gk.b
    public void z(String str) {
        m2.j("MicroMsg.MosaicArtist", "forwardUndo >> editId: %s", str);
        u0 u0VarL = l();
        if (u0VarL == null) {
            m2.e("MicroMsg.MosaicArtist", "forwardUndo but model is null", null);
            return;
        }
        w0 w0VarF = u0VarL.f335957i.f(str);
        if (w0VarF == null) {
            m2.e("MicroMsg.MosaicArtist", "forwardUndo editData is null", null);
            return;
        }
        z0 z0Var = z0.f336004g;
        gf0.k kVar = w0VarF.f335976d;
        if (w0VarF.f335975c != z0Var) {
            d().add(kVar);
            if (kVar.f237951d == gf0.i.TWO) {
                kVar.f237956i = true;
            }
            super.D(false);
            return;
        }
        if (kVar != null) {
            m2.j("MicroMsg.MosaicArtist", "onForwardUndo is item", null);
            d().b(kVar);
        } else {
            ArrayList arrayList = w0VarF.f335977e;
            if (arrayList != null) {
                m2.j("MicroMsg.MosaicArtist", "onForwardUndo is itemList", null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    d().b((gf0.k) it.next());
                }
            }
        }
        super.D(true);
    }
}
