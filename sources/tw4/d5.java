package tw4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class d5 extends PopupWindow {

    /* renamed from: a, reason: collision with root package name */
    public View.OnTouchListener f367600a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f367601b;

    public d5(Context context) {
        super(context);
        this.f367601b = null;
        this.f367601b = context;
        super.setBackgroundDrawable(null);
        setContentView(new c5(this, context));
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            kk.b("MicroMsg.MMPopupWindow", "dismiss exception, e = " + e16.getMessage(), new Object[0]);
        }
    }

    @Override // android.widget.PopupWindow
    public Drawable getBackground() {
        View contentView = getContentView();
        if (contentView != null && (contentView instanceof c5)) {
            return contentView.getBackground();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    @Override // android.widget.PopupWindow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.getContentView()
            if (r0 != 0) goto L7
            return
        L7:
            android.content.Context r1 = r0.getContext()
            boolean r2 = r0 instanceof tw4.c5
            if (r2 == 0) goto L13
            r0.setBackgroundDrawable(r6)
            return
        L13:
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            r3 = -1
            if (r2 == 0) goto L20
            int r2 = r2.height
            r4 = -2
            if (r2 != r4) goto L20
            goto L21
        L20:
            r4 = r3
        L21:
            tw4.c5 r2 = new tw4.c5
            r2.<init>(r5, r1)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r1.<init>(r3, r4)
            r2.setBackgroundDrawable(r6)
            r2.addView(r0, r1)
            super.setContentView(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw4.d5.setBackgroundDrawable(android.graphics.drawable.Drawable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    @Override // android.widget.PopupWindow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setContentView(android.view.View r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.getContentView()
            if (r0 != 0) goto La
            super.setContentView(r5)
            goto L33
        La:
            boolean r1 = r0 instanceof tw4.c5
            if (r1 == 0) goto L33
            tw4.c5 r0 = (tw4.c5) r0
            r0.removeAllViews()
            if (r5 != 0) goto L19
            super.setContentView(r0)
            return
        L19:
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            r2 = -1
            if (r1 == 0) goto L26
            int r1 = r1.height
            r3 = -2
            if (r1 != r3) goto L26
            goto L27
        L26:
            r3 = r2
        L27:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r1.<init>(r2, r3)
            r0.addView(r5, r1)
            super.setContentView(r0)
            return
        L33:
            super.setContentView(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tw4.d5.setContentView(android.view.View):void");
    }

    @Override // android.widget.PopupWindow
    public void setTouchInterceptor(View.OnTouchListener onTouchListener) {
        this.f367600a = onTouchListener;
    }

    public d5(View view) {
        super(view);
        this.f367601b = null;
        super.setBackgroundDrawable(null);
    }

    public d5(View view, int i16, int i17) {
        super(view, i16, i17);
        this.f367601b = null;
        super.setBackgroundDrawable(null);
    }

    public d5(View view, int i16, int i17, boolean z16) {
        super(view, i16, i17, z16);
        this.f367601b = null;
        super.setBackgroundDrawable(null);
    }
}
