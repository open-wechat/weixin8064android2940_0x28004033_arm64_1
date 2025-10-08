package xf4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletScratchShakeView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class r1 extends View {
    public boolean A;
    public final float B;
    public final /* synthetic */ WalletScratchShakeView C;

    /* renamed from: d */
    public Bitmap f423134d;

    /* renamed from: e */
    public Canvas f423135e;

    /* renamed from: f */
    public Paint f423136f;

    /* renamed from: g */
    public Drawable f423137g;

    /* renamed from: h */
    public Paint f423138h;

    /* renamed from: i */
    public Paint f423139i;

    /* renamed from: m */
    public Path f423140m;

    /* renamed from: n */
    public Path f423141n;

    /* renamed from: o */
    public float f423142o;

    /* renamed from: p */
    public float f423143p;

    /* renamed from: q */
    public int f423144q;

    /* renamed from: r */
    public int[] f423145r;

    /* renamed from: s */
    public boolean f423146s;

    /* renamed from: t */
    public boolean f423147t;

    /* renamed from: u */
    public wp4.d f423148u;

    /* renamed from: v */
    public float f423149v;

    /* renamed from: w */
    public float f423150w;

    /* renamed from: x */
    public boolean f423151x;

    /* renamed from: y */
    public long f423152y;

    /* renamed from: z */
    public boolean f423153z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(WalletScratchShakeView walletScratchShakeView, Context context) {
        super(context);
        this.C = walletScratchShakeView;
        this.f423153z = false;
        this.B = 0.9f;
    }

    public boolean a(MotionEvent motionEvent) {
        if (this.f423134d == null) {
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3 && motionEvent.getAction() != 0) {
            return false;
        }
        int width = getWidth();
        getHeight();
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        int i16 = (width * y16) + x16;
        getWidth();
        getHeight();
        motionEvent.getX();
        motionEvent.getY();
        return i16 > 0 && x16 > 0 && y16 > 0 && x16 < getWidth() && y16 < getHeight() && this.f423134d.getPixel(x16, y16) == 0;
    }

    public final boolean b() {
        if (this.f423150w < getHeight()) {
            return false;
        }
        this.A = true;
        if (!this.f423147t) {
            l1 l1Var = this.C.f170696g;
            if (l1Var != null) {
                m2.j("MicroMsg.WalletSuccPageAwardWidget", "onFinishScratchOrShake", null);
                int i16 = ((v1) l1Var).f423191a.f170707p.f231576n;
            }
            this.f423147t = true;
        }
        if (this.f423135e != null) {
            this.f423141n.reset();
            this.f423141n.moveTo(0.0f, 0.0f);
            this.f423141n.lineTo(getWidth(), 0.0f);
            this.f423141n.lineTo(getWidth(), getHeight());
            this.f423141n.lineTo(0.0f, getHeight());
            this.f423135e.drawPath(this.f423141n, this.f423139i);
        }
        invalidate();
        return true;
    }

    public final void c() {
        if (this.f423135e != null) {
            this.f423141n.reset();
            this.f423141n.moveTo(0.0f, this.f423150w);
            this.f423141n.cubicTo(getWidth() / 2, getHeight(), getWidth() / 2, 0.0f, getWidth(), this.f423149v);
            this.f423141n.lineTo(getWidth(), 0.0f);
            this.f423141n.lineTo(0.0f, 0.0f);
            this.f423135e.drawPath(this.f423141n, this.f423139i);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        if (this.f423134d == null) {
            int width = getWidth();
            int height = getHeight();
            m2.j("MicroMsg.WalletScratchShakeView", "createMasker width: %s, height: %s, waterMark: %s", Integer.valueOf(width), Integer.valueOf(height), this.f423137g);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height));
            arrayList.add(Integer.valueOf(width));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/view/WalletScratchShakeView$WalletScratchShakeInnerView", "createMasker", "(II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/wallet_core/ui/view/WalletScratchShakeView$WalletScratchShakeInnerView", "createMasker", "(II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f423134d = bitmapCreateBitmap;
            this.f423135e = new Canvas(this.f423134d);
            if (this.f423137g != null) {
                this.f423137g.setBounds(new Rect(0, 0, width, height));
                this.f423137g.draw(this.f423135e);
            }
            this.f423145r = new int[width * height];
        }
        canvas.drawBitmap(this.f423134d, 0.0f, 0.0f, this.f423136f);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z16;
        if (!this.C.f170695f) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.f423142o = 0.0f;
                this.f423143p = 0.0f;
                this.f423140m.reset();
                ot4.d.b(new p1(this), "ScratchShakeView_calcErasePercentAndCallEnd");
                invalidate();
            } else if (action != 2) {
                if (action != 3) {
                    z16 = false;
                }
                this.f423142o = 0.0f;
                this.f423143p = 0.0f;
                this.f423140m.reset();
                ot4.d.b(new p1(this), "ScratchShakeView_calcErasePercentAndCallEnd");
                invalidate();
            } else {
                float x16 = motionEvent.getX();
                float y16 = motionEvent.getY();
                if (this.f423135e != null) {
                    int iAbs = (int) Math.abs(x16 - this.f423142o);
                    int iAbs2 = (int) Math.abs(y16 - this.f423143p);
                    int i16 = this.f423144q;
                    if (iAbs >= i16 || iAbs2 >= i16) {
                        this.f423142o = x16;
                        this.f423143p = y16;
                        this.f423140m.quadTo((x16 + x16) / 2.0f, (y16 + y16) / 2.0f, x16, y16);
                        this.f423135e.drawPath(this.f423140m, this.f423138h);
                        this.f423140m.reset();
                        this.f423140m.moveTo(this.f423142o, this.f423143p);
                    }
                }
                invalidate();
            }
            if (this.A && !a(motionEvent) && z16) {
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }
        float x17 = motionEvent.getX();
        float y17 = motionEvent.getY();
        this.f423140m.reset();
        this.f423140m.moveTo(x17, y17);
        this.f423142o = x17;
        this.f423143p = y17;
        invalidate();
        if (!this.f423146s) {
            x3.i(new o1(this), 50L);
            this.f423146s = true;
        }
        z16 = true;
        if (this.A) {
        }
        return super.onTouchEvent(motionEvent);
    }
}
