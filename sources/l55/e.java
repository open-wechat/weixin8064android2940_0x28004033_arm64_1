package l55;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.happybubble.BubbleLayout;

/* loaded from: classes12.dex */
public abstract class e extends Dialog {

    /* renamed from: d */
    public BubbleLayout f296078d;

    /* renamed from: e */
    public View f296079e;

    /* renamed from: f */
    public Rect f296080f;

    /* renamed from: g */
    public final int f296081g;

    /* renamed from: h */
    public d f296082h;

    /* renamed from: i */
    public d[] f296083i;

    /* renamed from: m */
    public boolean f296084m;

    /* renamed from: n */
    public boolean f296085n;

    /* renamed from: o */
    public final int[] f296086o;

    /* renamed from: p */
    public Activity f296087p;

    /* renamed from: q */
    public ViewTreeObserver.OnGlobalLayoutListener f296088q;

    public e(Context context) {
        super(context, R.style.wd);
        this.f296082h = d.TOP;
        this.f296083i = new d[4];
        this.f296084m = false;
        this.f296086o = new int[2];
        setCancelable(true);
        this.f296087p = (Activity) context;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i16 = h.a(getContext())[0];
        this.f296081g = nk.h(getContext());
        getWindow().getDecorView().setOnTouchListener(new a(this, attributes, i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l55.e.b():void");
    }

    public final void d() {
        if (this.f296080f != null) {
            int i16 = 0;
            for (d dVar : this.f296083i) {
                if (dVar != null) {
                    i16++;
                }
            }
            if (i16 > 0) {
                int[] iArr = this.f296086o;
                int[] iArr2 = {iArr[0], iArr[1], (h.a(getContext())[0] - iArr[0]) - this.f296080f.width(), (h.a(getContext())[1] - iArr[1]) - this.f296080f.height()};
                int i17 = 0;
                for (d dVar2 : this.f296083i) {
                    if (dVar2 != null) {
                        i17++;
                    }
                }
                boolean z16 = i17 > 0;
                d dVar3 = d.BOTTOM;
                d dVar4 = d.RIGHT;
                d dVar5 = d.TOP;
                d dVar6 = d.LEFT;
                if (!z16) {
                    int i18 = 0;
                    for (int i19 = 0; i19 < 4; i19++) {
                        int i26 = iArr2[i19];
                        if (i26 > i18) {
                            i18 = i26;
                        }
                    }
                    if (i18 == iArr2[0]) {
                        this.f296082h = dVar6;
                        return;
                    }
                    if (i18 == iArr2[1]) {
                        this.f296082h = dVar5;
                        return;
                    } else if (i18 == iArr2[2]) {
                        this.f296082h = dVar4;
                        return;
                    } else {
                        if (i18 == iArr2[3]) {
                            this.f296082h = dVar3;
                            return;
                        }
                        return;
                    }
                }
                this.f296079e.measure(0, 0);
                for (d dVar7 : this.f296083i) {
                    if (dVar7 == null) {
                        return;
                    }
                    int iOrdinal = dVar7.ordinal();
                    if (iOrdinal == 0) {
                        if (iArr2[0] > this.f296079e.getMeasuredWidth()) {
                            this.f296082h = dVar6;
                            return;
                        }
                    } else if (iOrdinal == 1) {
                        if (iArr2[1] > this.f296079e.getMeasuredHeight()) {
                            this.f296082h = dVar5;
                            return;
                        }
                    } else if (iOrdinal != 2) {
                        if (iOrdinal == 3 && iArr2[3] > this.f296079e.getMeasuredHeight()) {
                            this.f296082h = dVar3;
                            return;
                        }
                    } else if (iArr2[2] > this.f296079e.getMeasuredWidth()) {
                        this.f296082h = dVar4;
                        return;
                    }
                }
                this.f296082h = this.f296083i[0];
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BubbleLayout bubbleLayout = this.f296078d;
        if (bubbleLayout != null) {
            bubbleLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this.f296088q);
        }
        super.dismiss();
    }

    public e e(int i16, int i17) {
        this.f296080f = new Rect(0, 0, 1, 1);
        int[] iArr = this.f296086o;
        iArr[0] = i16;
        iArr[1] = i17;
        d();
        if (this.f296088q != null) {
            g();
            b();
        }
        return this;
    }

    public final void g() {
        int iOrdinal = this.f296082h.ordinal();
        if (iOrdinal == 0) {
            this.f296078d.setLook(f.RIGHT);
        } else if (iOrdinal == 1) {
            this.f296078d.setLook(f.BOTTOM);
        } else if (iOrdinal == 2) {
            this.f296078d.setLook(f.LEFT);
        } else if (iOrdinal == 3) {
            this.f296078d.setLook(f.TOP);
        }
        this.f296078d.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f296078d == null) {
            this.f296078d = new BubbleLayout(getContext(), null);
        }
        View view = this.f296079e;
        if (view != null) {
            this.f296078d.addView(view);
        }
        setContentView(this.f296078d);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(-2, -2);
        d();
        g();
        this.f296078d.measure(0, 0);
        b();
        this.f296088q = new b(this);
        this.f296078d.getViewTreeObserver().addOnGlobalLayoutListener(this.f296088q);
        this.f296078d.setOnClickEdgeListener(new c(this));
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (!this.f296084m || i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        dismiss();
        this.f296087p.onBackPressed();
        this.f296087p = null;
        return true;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Window window = getWindow();
        if (window == null) {
            return false;
        }
        View decorView = window.getDecorView();
        if (this.f296085n && isShowing()) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            if (x16 <= 0 || y16 <= 0 || x16 > decorView.getWidth() || y16 > decorView.getHeight()) {
                cancel();
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        this.f296085n = z16;
    }
}
