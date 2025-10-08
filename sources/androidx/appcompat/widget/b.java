package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class b extends ViewGroup {

    /* renamed from: d, reason: collision with root package name */
    public final a f5370d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f5371e;

    /* renamed from: f, reason: collision with root package name */
    public ActionMenuView f5372f;

    /* renamed from: g, reason: collision with root package name */
    public q f5373g;

    /* renamed from: h, reason: collision with root package name */
    public int f5374h;

    /* renamed from: i, reason: collision with root package name */
    public g4.b2 f5375i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5376m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5377n;

    public b(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f5370d = new a(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.f34904l, typedValue, true) || typedValue.resourceId == 0) {
            this.f5371e = context;
        } else {
            this.f5371e = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int c(View view, int i16, int i17, int i18) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i16, Integer.MIN_VALUE), i17);
        return Math.max(0, (i16 - view.getMeasuredWidth()) - i18);
    }

    public int d(View view, int i16, int i17, int i18, boolean z16) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i19 = i17 + ((i18 - measuredHeight) / 2);
        if (z16) {
            view.layout(i16 - measuredWidth, i19, i16, measuredHeight + i19);
        } else {
            view.layout(i16, i19, i16 + measuredWidth, measuredHeight + i19);
        }
        return z16 ? -measuredWidth : measuredWidth;
    }

    public g4.b2 e(int i16, long j16) {
        g4.b2 b2Var = this.f5375i;
        if (b2Var != null) {
            b2Var.b();
        }
        a aVar = this.f5370d;
        if (i16 != 0) {
            g4.b2 b2VarA = g4.o1.a(this);
            b2VarA.a(0.0f);
            b2VarA.c(j16);
            aVar.f5366c.f5375i = b2VarA;
            aVar.f5365b = i16;
            b2VarA.d(aVar);
            return b2VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        g4.b2 b2VarA2 = g4.o1.a(this);
        b2VarA2.a(1.0f);
        b2VarA2.c(j16);
        aVar.f5366c.f5375i = b2VarA2;
        aVar.f5365b = i16;
        b2VarA2.d(aVar);
        return b2VarA2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, g0.a.f234455a, R.attr.f34907o, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        q qVar = this.f5373g;
        if (qVar != null) {
            Configuration configuration2 = qVar.f294857e.getResources().getConfiguration();
            int i16 = configuration2.screenWidthDp;
            int i17 = configuration2.screenHeightDp;
            qVar.f5537w = (configuration2.smallestScreenWidthDp > 600 || i16 > 600 || (i16 > 960 && i17 > 720) || (i16 > 720 && i17 > 960)) ? 5 : (i16 >= 500 || (i16 > 640 && i17 > 480) || (i16 > 480 && i17 > 640)) ? 4 : i16 >= 360 ? 3 : 2;
            l0.r rVar = qVar.f294858f;
            if (rVar != null) {
                rVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5377n = false;
        }
        if (!this.f5377n) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f5377n = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f5377n = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5376m = false;
        }
        if (!this.f5376m) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f5376m = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f5376m = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i16);

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (i16 != getVisibility()) {
            g4.b2 b2Var = this.f5375i;
            if (b2Var != null) {
                b2Var.b();
            }
            super.setVisibility(i16);
        }
    }
}
