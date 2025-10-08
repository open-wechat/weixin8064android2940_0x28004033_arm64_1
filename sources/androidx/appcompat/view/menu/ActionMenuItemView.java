package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.a3;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.r;
import g0.a;
import l0.b;
import l0.c;
import l0.h0;
import l0.q;
import l0.u;

/* loaded from: classes12.dex */
public class ActionMenuItemView extends AppCompatTextView implements h0, View.OnClickListener, r {

    /* renamed from: g */
    public u f5117g;

    /* renamed from: h */
    public CharSequence f5118h;

    /* renamed from: i */
    public Drawable f5119i;

    /* renamed from: m */
    public q f5120m;

    /* renamed from: n */
    public f1 f5121n;

    /* renamed from: o */
    public c f5122o;

    /* renamed from: p */
    public boolean f5123p;

    /* renamed from: q */
    public boolean f5124q;

    /* renamed from: r */
    public final int f5125r;

    /* renamed from: s */
    public int f5126s;

    /* renamed from: t */
    public final int f5127t;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        return !TextUtils.isEmpty(getF123717i());
    }

    @Override // l0.h0
    public void b(u uVar, int i16) {
        this.f5117g = uVar;
        setIcon(uVar.getIcon());
        setTitle(uVar.getTitleCondensed());
        setId(uVar.f294969d);
        setVisibility(uVar.isVisible() ? 0 : 8);
        setEnabled(uVar.isEnabled());
        if (uVar.hasSubMenu() && this.f5121n == null) {
            this.f5121n = new b(this);
        }
    }

    @Override // androidx.appcompat.widget.r
    public boolean c() {
        return a();
    }

    @Override // androidx.appcompat.widget.r
    public boolean d() {
        return a() && this.f5117g.getIcon() == null;
    }

    public final boolean f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i16 = configuration.screenWidthDp;
        return i16 >= 480 || (i16 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void g() {
        boolean z16 = true;
        boolean z17 = !TextUtils.isEmpty(this.f5118h);
        if (this.f5119i != null) {
            if (!((this.f5117g.E & 4) == 4) || (!this.f5123p && !this.f5124q)) {
                z16 = false;
            }
        }
        boolean z18 = z17 & z16;
        setText(z18 ? this.f5118h : null);
        CharSequence charSequence = this.f5117g.f294985w;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z18 ? null : this.f5117g.f294973h);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f5117g.f294986x;
        if (TextUtils.isEmpty(charSequence2)) {
            a3.a(this, z18 ? null : this.f5117g.f294973h);
        } else {
            a3.a(this, charSequence2);
        }
    }

    @Override // l0.h0
    public u getItemData() {
        return this.f5117g;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        q qVar = this.f5120m;
        if (qVar != null) {
            qVar.d(this.f5117g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5123p = f();
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        boolean zA = a();
        if (zA && (i18 = this.f5126s) >= 0) {
            super.setPadding(i18, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i16, i17);
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        int measuredWidth = getMeasuredWidth();
        int i19 = this.f5125r;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i19) : i19;
        if (mode != 1073741824 && i19 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i17);
        }
        if (zA || this.f5119i == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f5119i.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f1 f1Var;
        if (this.f5117g.hasSubMenu() && (f1Var = this.f5121n) != null && f1Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z16) {
    }

    public void setChecked(boolean z16) {
    }

    public void setExpandedFormat(boolean z16) {
        if (this.f5124q != z16) {
            this.f5124q = z16;
            u uVar = this.f5117g;
            if (uVar != null) {
                l0.r rVar = uVar.f294982t;
                rVar.f294955q = true;
                rVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5119i = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i16 = this.f5127t;
            if (intrinsicWidth > i16) {
                intrinsicHeight = (int) (intrinsicHeight * (i16 / intrinsicWidth));
                intrinsicWidth = i16;
            }
            if (intrinsicHeight > i16) {
                intrinsicWidth = (int) (intrinsicWidth * (i16 / intrinsicHeight));
            } else {
                i16 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i16);
        }
        setCompoundDrawables(drawable, null, null, null);
        g();
    }

    public void setItemInvoker(q qVar) {
        this.f5120m = qVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        this.f5126s = i16;
        super.setPadding(i16, i17, i18, i19);
    }

    public void setPopupCallback(c cVar) {
        this.f5122o = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f5118h = charSequence;
        g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        Resources resources = context.getResources();
        this.f5123p = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f234457c, i16, 0);
        this.f5125r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f5127t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f5126s = -1;
        setSaveEnabled(false);
    }
}
