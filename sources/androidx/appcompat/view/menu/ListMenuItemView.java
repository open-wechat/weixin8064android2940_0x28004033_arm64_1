package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.q2;
import com.tencent.mm.R;
import g0.a;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;
import l0.h0;
import l0.u;

/* loaded from: classes12.dex */
public class ListMenuItemView extends LinearLayout implements h0, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: d, reason: collision with root package name */
    public u f5130d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f5131e;

    /* renamed from: f, reason: collision with root package name */
    public RadioButton f5132f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f5133g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBox f5134h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f5135i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f5136m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f5137n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f5138o;

    /* renamed from: p, reason: collision with root package name */
    public final Drawable f5139p;

    /* renamed from: q, reason: collision with root package name */
    public final int f5140q;

    /* renamed from: r, reason: collision with root package name */
    public final Context f5141r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5142s;

    /* renamed from: t, reason: collision with root package name */
    public final Drawable f5143t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f5144u;

    /* renamed from: v, reason: collision with root package name */
    public LayoutInflater f5145v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5146w;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35157gi);
    }

    private LayoutInflater getInflater() {
        if (this.f5145v == null) {
            this.f5145v = LayoutInflater.from(getContext());
        }
        return this.f5145v;
    }

    private void setSubMenuArrowVisible(boolean z16) {
        ImageView imageView = this.f5136m;
        if (imageView != null) {
            imageView.setVisibility(z16 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f5137n;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5137n.getLayoutParams();
        rect.top += this.f5137n.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    @Override // l0.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(l0.u r10, int r11) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.b(l0.u, int):void");
    }

    @Override // l0.h0
    public u getItemData() {
        return this.f5130d;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = o1.f235921a;
        x0.q(this, this.f5139p);
        TextView textView = (TextView) findViewById(R.id.obc);
        this.f5133g = textView;
        int i16 = this.f5140q;
        if (i16 != -1) {
            textView.setTextAppearance(this.f5141r, i16);
        }
        this.f5135i = (TextView) findViewById(R.id.f43150mv4);
        ImageView imageView = (ImageView) findViewById(R.id.f43367nr0);
        this.f5136m = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f5143t);
        }
        this.f5137n = (ImageView) findViewById(R.id.gu7);
        this.f5138o = (LinearLayout) findViewById(R.id.cgi);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f5131e != null && this.f5142s) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f5131e.getLayoutParams();
            int i18 = layoutParams.height;
            if (i18 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i18;
            }
        }
        super.onMeasure(i16, i17);
    }

    public void setCheckable(boolean z16) {
        CompoundButton compoundButton;
        View view;
        if (!z16 && this.f5132f == null && this.f5134h == null) {
            return;
        }
        if ((this.f5130d.D & 4) != 0) {
            if (this.f5132f == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.f43990av, (ViewGroup) this, false);
                this.f5132f = radioButton;
                LinearLayout linearLayout = this.f5138o;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5132f;
            view = this.f5134h;
        } else {
            if (this.f5134h == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.f43987as, (ViewGroup) this, false);
                this.f5134h = checkBox;
                LinearLayout linearLayout2 = this.f5138o;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5134h;
            view = this.f5132f;
        }
        if (z16) {
            compoundButton.setChecked(this.f5130d.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f5134h;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f5132f;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z16) {
        CompoundButton compoundButton;
        if ((this.f5130d.D & 4) != 0) {
            if (this.f5132f == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.f43990av, (ViewGroup) this, false);
                this.f5132f = radioButton;
                LinearLayout linearLayout = this.f5138o;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5132f;
        } else {
            if (this.f5134h == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.f43987as, (ViewGroup) this, false);
                this.f5134h = checkBox;
                LinearLayout linearLayout2 = this.f5138o;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5134h;
        }
        compoundButton.setChecked(z16);
    }

    public void setForceShowIcon(boolean z16) {
        this.f5146w = z16;
        this.f5142s = z16;
    }

    public void setGroupDividerEnabled(boolean z16) {
        ImageView imageView = this.f5137n;
        if (imageView != null) {
            imageView.setVisibility((this.f5144u || !z16) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5130d.f294982t.getClass();
        boolean z16 = this.f5146w;
        if (z16 || this.f5142s) {
            ImageView imageView = this.f5131e;
            if (imageView == null && drawable == null && !this.f5142s) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.f43988at, (ViewGroup) this, false);
                this.f5131e = imageView2;
                LinearLayout linearLayout = this.f5138o;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f5142s) {
                this.f5131e.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f5131e;
            if (!z16) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f5131e.getVisibility() != 0) {
                this.f5131e.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f5133g.getVisibility() != 8) {
                this.f5133g.setVisibility(8);
            }
        } else {
            this.f5133g.setText(charSequence);
            if (this.f5133g.getVisibility() != 0) {
                this.f5133g.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        q2 q2VarL = q2.l(getContext(), attributeSet, a.f234473s, i16, 0);
        this.f5139p = q2VarL.e(5);
        this.f5140q = q2VarL.i(1, -1);
        this.f5142s = q2VarL.a(7, false);
        this.f5141r = context;
        this.f5143t = q2VarL.e(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.f35073e8, 0);
        this.f5144u = typedArrayObtainStyledAttributes.hasValue(0);
        q2VarL.m();
        typedArrayObtainStyledAttributes.recycle();
    }
}
