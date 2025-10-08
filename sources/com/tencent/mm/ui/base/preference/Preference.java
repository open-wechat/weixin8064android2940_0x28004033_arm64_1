package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.ad;

/* loaded from: classes9.dex */
public class Preference implements Comparable<Preference> {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public TextUtils.TruncateAt E;
    public final boolean F;
    public int G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public final int f186179J;

    /* renamed from: d */
    public final Context f186180d;

    /* renamed from: e */
    public q0 f186181e;

    /* renamed from: f */
    public r0 f186182f;

    /* renamed from: g */
    public final int f186183g;

    /* renamed from: h */
    public CharSequence f186184h;

    /* renamed from: i */
    public int f186185i;

    /* renamed from: m */
    public CharSequence f186186m;

    /* renamed from: n */
    public int f186187n;

    /* renamed from: o */
    public final int f186188o;

    /* renamed from: p */
    public Drawable f186189p;

    /* renamed from: q */
    public String f186190q;

    /* renamed from: r */
    public Bundle f186191r;

    /* renamed from: s */
    public boolean f186192s;

    /* renamed from: t */
    public boolean f186193t;

    /* renamed from: u */
    public boolean f186194u;

    /* renamed from: v */
    public boolean f186195v;

    /* renamed from: w */
    public final String f186196w;

    /* renamed from: x */
    public boolean f186197x;

    /* renamed from: y */
    public int f186198y;

    /* renamed from: z */
    public ImageView f186199z;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new p0();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i16) {
        this.f186183g = Integer.MAX_VALUE;
        this.f186188o = 0;
        this.f186192s = true;
        this.f186193t = true;
        this.f186195v = true;
        this.f186197x = true;
        this.f186198y = -1;
        this.f186199z = null;
        this.A = 0;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = null;
        this.F = true;
        this.G = R.layout.byv;
        this.I = false;
        this.f186179J = 0;
        this.f186180d = context;
        this.f186179J = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.ho);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261589s, i16, 0);
        for (int indexCount = typedArrayObtainStyledAttributes.getIndexCount(); indexCount >= 0; indexCount--) {
            int index = typedArrayObtainStyledAttributes.getIndex(indexCount);
            if (index == 4) {
                this.f186187n = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 5) {
                this.f186188o = typedArrayObtainStyledAttributes.getColor(index, 0);
            } else if (index == 6) {
                this.f186190q = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == 13) {
                this.f186185i = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                this.f186184h = typedArrayObtainStyledAttributes.getString(index);
                int i17 = this.f186185i;
                if (i17 != 0) {
                    this.f186184h = context.getString(i17);
                }
            } else if (index == 12) {
                this.f186186m = typedArrayObtainStyledAttributes.getString(index);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId != 0) {
                    this.f186186m = context.getString(resourceId);
                }
            } else if (index == 8) {
                this.f186183g = typedArrayObtainStyledAttributes.getInt(index, this.f186183g);
            } else if (index == 3) {
                typedArrayObtainStyledAttributes.getString(index);
            } else if (index == 7) {
                this.G = typedArrayObtainStyledAttributes.getResourceId(index, this.G);
            } else if (index == 14) {
                this.H = typedArrayObtainStyledAttributes.getResourceId(index, this.H);
            } else if (index == 2) {
                this.f186192s = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 10) {
                this.f186193t = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == 9) {
                this.f186195v = typedArrayObtainStyledAttributes.getBoolean(index, this.f186195v);
            } else if (index == 1) {
                this.f186196w = typedArrayObtainStyledAttributes.getString(index);
            } else if (index != 0 && index == 11) {
                this.F = typedArrayObtainStyledAttributes.getBoolean(index, this.F);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        getClass().getName().startsWith("android.preference");
    }

    private void I(View view, boolean z16) {
        view.setEnabled(z16);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                I(viewGroup.getChildAt(childCount), z16);
            }
        }
    }

    public View B(View view, ViewGroup viewGroup) {
        if (view == null) {
            view = G(viewGroup);
        }
        F(view);
        return view;
    }

    public boolean D() {
        return this.f186192s && this.f186197x;
    }

    public void E() {
    }

    public void F(View view) {
        View viewFindViewById = view.findViewById(R.id.cgi);
        Context context = this.f186180d;
        if (viewFindViewById != null) {
            int i16 = this.f186179J;
            if (i16 > 0) {
                viewFindViewById.setMinimumHeight((int) (i16 * is4.a.A(context)));
            }
            if (this.I) {
                viewFindViewById.setPadding(0, viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
            }
        }
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        if (textView != null) {
            CharSequence charSequenceZ = z();
            if (charSequenceZ == null || !(charSequenceZ instanceof Spannable)) {
                textView.setMovementMethod(null);
            } else {
                if (this.C) {
                    textView.setClickable(true);
                }
                if (textView.isClickable()) {
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
            textView.setText(charSequenceZ);
        }
        TextView textView2 = (TextView) view.findViewById(android.R.id.summary);
        if (textView2 != null) {
            if (!TextUtils.isEmpty(y())) {
                if (textView2.getVisibility() != 0) {
                    textView2.setVisibility(0);
                }
                if (this.B) {
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    textView2.setClickable(true);
                    textView2.setText(y(), TextView.BufferType.SPANNABLE);
                } else {
                    textView2.setText(y());
                }
                int i17 = this.f186198y;
                if (i17 != -1) {
                    textView2.setTextColor(i17);
                }
                if (this.D) {
                    textView2.setSingleLine();
                }
                TextUtils.TruncateAt truncateAt = this.E;
                if (truncateAt != null) {
                    textView2.setEllipsize(truncateAt);
                }
            } else if (textView2.getVisibility() != 8) {
                textView2.setVisibility(8);
            }
        }
        ImageView imageView = (ImageView) view.findViewById(android.R.id.icon);
        if (imageView != null) {
            if (this.f186187n != 0 || this.f186189p != null) {
                if (this.f186189p == null) {
                    this.f186189p = context.getResources().getDrawable(this.f186187n);
                }
                Drawable drawable = this.f186189p;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    int i18 = this.f186188o;
                    if (i18 != 0) {
                        imageView.getDrawable().setColorFilter(i18, PorterDuff.Mode.SRC_ATOP);
                    }
                }
            }
            imageView.setVisibility(this.f186189p == null ? 8 : 0);
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.m38);
        this.f186199z = imageView2;
        if (imageView2 != null) {
            imageView2.setVisibility(this.A);
        }
        if (this.F) {
            I(view, D());
        }
    }

    public View G(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterB = ad.b(this.f186180d);
        View viewInflate = layoutInflaterB.inflate(this.G, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(android.R.id.widget_frame);
        if (viewGroup2 != null) {
            int i16 = this.H;
            if (i16 != 0) {
                layoutInflaterB.inflate(i16, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return viewInflate;
    }

    public void H(boolean z16) {
        if (this.f186192s != z16) {
            this.f186192s = z16;
            E();
        }
    }

    public void J(String str) {
        this.f186190q = str;
        if (!this.f186194u || (!TextUtils.isEmpty(str))) {
            return;
        }
        if (this.f186190q == null) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.f186194u = true;
    }

    public void L(q0 q0Var) {
        this.f186181e = q0Var;
    }

    public void M(int i16) {
        this.A = i16;
        ImageView imageView = this.f186199z;
        if (imageView != null) {
            imageView.setVisibility(i16);
        }
    }

    public void O(int i16) {
        P(this.f186180d.getString(i16));
    }

    public void P(CharSequence charSequence) {
        if ((charSequence != null || this.f186186m == null) && (charSequence == null || charSequence.equals(this.f186186m))) {
            return;
        }
        this.f186186m = charSequence;
        E();
    }

    public void Q(int i16) {
        this.f186198y = i16;
    }

    public void R(int i16) {
        S(this.f186180d.getString(i16));
        this.f186185i = i16;
    }

    public void S(CharSequence charSequence) {
        if ((charSequence != null || this.f186184h == null) && (charSequence == null || charSequence.equals(this.f186184h))) {
            return;
        }
        this.f186185i = 0;
        this.f186184h = charSequence;
        E();
    }

    @Override // java.lang.Comparable
    public int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i16 = this.f186183g;
        if (i16 != Integer.MAX_VALUE || (i16 == Integer.MAX_VALUE && preference2.f186183g != Integer.MAX_VALUE)) {
            return i16 - preference2.f186183g;
        }
        CharSequence charSequence = this.f186184h;
        if (charSequence == null) {
            return 1;
        }
        CharSequence charSequence2 = preference2.f186184h;
        if (charSequence2 == null) {
            return -1;
        }
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int i17 = length < length2 ? length : length2;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i17) {
            int i26 = i18 + 1;
            int i27 = i19 + 1;
            int lowerCase = Character.toLowerCase(charSequence.charAt(i18)) - Character.toLowerCase(charSequence2.charAt(i19));
            if (lowerCase != 0) {
                return lowerCase;
            }
            i18 = i26;
            i19 = i27;
        }
        return length - length2;
    }

    public Bundle s() {
        if (this.f186191r == null) {
            this.f186191r = new Bundle();
        }
        return this.f186191r;
    }

    public String t() {
        return this.f186190q;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        CharSequence charSequenceZ = z();
        if (!TextUtils.isEmpty(charSequenceZ)) {
            sb6.append(charSequenceZ);
            sb6.append(' ');
        }
        CharSequence charSequenceY = y();
        if (!TextUtils.isEmpty(charSequenceY)) {
            sb6.append(charSequenceY);
            sb6.append(' ');
        }
        if (sb6.length() > 0) {
            sb6.setLength(sb6.length() - 1);
        }
        return sb6.toString();
    }

    public int u() {
        return this.G;
    }

    public String w() {
        CharSequence charSequence = this.f186186m;
        return charSequence != null ? charSequence.toString() : "";
    }

    public int x() {
        return 0;
    }

    public CharSequence y() {
        return this.f186186m;
    }

    public CharSequence z() {
        return this.f186184h;
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.preferenceStyle);
    }

    public Preference(Context context) {
        this(context, null);
    }
}
