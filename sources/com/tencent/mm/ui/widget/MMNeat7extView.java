package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Selection;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.viewitems.xp;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Collections;
import vs4.c;
import y45.k1;
import y45.l1;
import y45.m1;
import y45.n1;
import y45.o1;

/* loaded from: classes7.dex */
public class MMNeat7extView extends NeatTextView {
    public static boolean S;
    public static final String T = "^[\\u0001-\\u00b7\\u4E00-\\u9FA5\\ue001-\\ue537\\u2005-\\u2027\\u3001-\\u3011\\uff01-\\uffe5\\u2100-\\u2900[\\ud83c\\udc00-\\ud83c\\udfff]|[\\ud83d\\udc00-\\ud83d\\udfff]]+$".substring(1, u1.CTRL_INDEX);
    public static boolean U = true;
    public GestureDetector M;
    public View.OnLongClickListener N;
    public n1 P;
    public o1 Q;
    public final View.AccessibilityDelegate R;

    public MMNeat7extView(Context context) {
        super(context);
        this.R = new m1(this);
        n();
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView
    public void b(CharSequence charSequence) throws Exception {
        o1 o1Var;
        try {
            super.b(charSequence);
            if (this.f201801e && (o1Var = this.Q) != null) {
                charSequence.toString();
                o1Var.getClass();
            }
            setContentDescription(charSequence);
        } catch (Exception e16) {
            String strReplaceAll = a().toString().replaceAll(T, "*");
            m2.e("MicroMsg.MMNeat7extView", "[_setText] replaceContent:%s exception:%s", strReplaceAll, e16);
            o1 o1Var2 = this.Q;
            if (o1Var2 == null) {
                throw e16;
            }
            ((xp) o1Var2).a(e16, strReplaceAll, "_setText");
        }
        n1 n1Var = this.P;
        if (n1Var != null) {
            n1Var.a(charSequence, charSequence instanceof Spannable ? TextView.BufferType.SPANNABLE : TextView.BufferType.NORMAL);
        }
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView
    public void c(CharSequence charSequence, TextView.BufferType bufferType, Boolean bool) throws Exception {
        o1 o1Var;
        try {
            super.c(charSequence, bufferType, bool);
            if (this.f201801e && (o1Var = this.Q) != null) {
                charSequence.toString();
                o1Var.getClass();
            }
            setContentDescription(charSequence);
        } catch (Exception e16) {
            String strReplaceAll = a().toString().replaceAll(T, "*");
            m2.e("MicroMsg.MMNeat7extView", "[_setText] replaceContent:%s exception:%s", strReplaceAll, e16);
            o1 o1Var2 = this.Q;
            if (o1Var2 == null) {
                throw e16;
            }
            ((xp) o1Var2).a(e16, strReplaceAll, "_setText");
        }
        n1 n1Var = this.P;
        if (n1Var != null) {
            n1Var.a(charSequence, bufferType);
        }
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return TextView.class.getName();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        return ((accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) || c.a()) ? a() : "";
    }

    public int getSelectionEnd() {
        return Selection.getSelectionEnd(a());
    }

    public int getSelectionStart() {
        return Selection.getSelectionStart(a());
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView, com.tencent.neattextview.textview.view.a
    public float getVerticalOffset() {
        if (!S) {
            return super.getVerticalOffset();
        }
        float verticalOffset = super.getVerticalOffset();
        getMeasuredHeight();
        return verticalOffset;
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView
    public boolean h() {
        return U;
    }

    public final void n() {
        this.M = new GestureDetector(getContext(), new k1(this), new Handler(Looper.getMainLooper()));
        setAccessibilityDelegate(this.R);
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView, android.view.View
    public void onDraw(Canvas canvas) throws Exception {
        try {
            super.onDraw(canvas);
        } catch (Exception e16) {
            String strReplaceAll = a().toString().replaceAll(T, "*");
            m2.e("MicroMsg.MMNeat7extView", "[onDraw] replaceContent:%s exception:%s", strReplaceAll, e16);
            if (this.Q == null) {
                throw e16;
            }
            ((xp) this.Q).a(e16, strReplaceAll, "onDraw");
        }
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView, android.view.View
    public void onMeasure(int i16, int i17) throws Exception {
        try {
            super.onMeasure(i16, i17);
        } catch (Exception e16) {
            String strReplaceAll = a().toString().replaceAll(T, "*");
            m2.e("MicroMsg.MMNeat7extView", "[onMeasure] replaceContent:%s exception:%s", strReplaceAll, e16);
            if (this.Q == null) {
                throw e16;
            }
            ((xp) this.Q).a(e16, strReplaceAll, "onMeasure");
        }
    }

    @Override // com.tencent.neattextview.textview.view.NeatTextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!U || (this.f201801e && this.M != null)) {
            GestureDetector gestureDetector = this.M;
            ArrayList arrayList = new ArrayList();
            arrayList.add(motionEvent);
            Collections.reverse(arrayList);
            ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/ui/widget/MMNeat7extView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/ui/widget/MMNeat7extView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        if (getWrappedTextView() != null) {
            getWrappedTextView().setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        if (getWrappedTextView() != null) {
            getWrappedTextView().setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void setIsOpen(boolean z16) {
        U = z16;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.N = onLongClickListener;
        super.setOnLongClickListener(new l1(this));
    }

    public void setTextCrashListener(o1 o1Var) {
        this.Q = o1Var;
    }

    public void setTextListener(n1 n1Var) {
        this.P = n1Var;
    }

    public MMNeat7extView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new m1(this);
        n();
    }
}
