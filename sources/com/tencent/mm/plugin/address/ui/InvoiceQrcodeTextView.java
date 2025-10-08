package com.tencent.mm.plugin.address.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class InvoiceQrcodeTextView extends RelativeLayout implements View.OnFocusChangeListener {

    /* renamed from: d */
    public View.OnFocusChangeListener f70066d;

    /* renamed from: e */
    public TextView f70067e;

    /* renamed from: f */
    public TextView f70068f;

    /* renamed from: g */
    public ImageView f70069g;

    /* renamed from: h */
    public final String f70070h;

    /* renamed from: i */
    public final String f70071i;

    /* renamed from: m */
    public final int f70072m;

    /* renamed from: n */
    public boolean f70073n;

    /* renamed from: o */
    public boolean f70074o;

    /* renamed from: p */
    public int f70075p;

    /* renamed from: q */
    public int f70076q;

    public InvoiceQrcodeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f70070h = "";
        this.f70071i = "";
        this.f70072m = -1;
        this.f70073n = true;
        this.f70074o = false;
        i0 i0Var = new i0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yi.t.f437019e, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        if (resourceId != 0) {
            this.f70070h = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        if (resourceId2 != 0) {
            this.f70071i = context.getString(resourceId2);
        }
        typedArrayObtainStyledAttributes.getInteger(3, 1);
        this.f70072m = typedArrayObtainStyledAttributes.getInteger(5, 0);
        this.f70073n = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getInt(0, 19);
        int integer = typedArrayObtainStyledAttributes.getInteger(4, 5);
        typedArrayObtainStyledAttributes.getResourceId(1, R.drawable.b84);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(10, -1);
        typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.b84);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(12, true);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bli, (ViewGroup) this, true);
        TextView textView = (TextView) viewInflate.findViewById(R.id.h0c);
        this.f70068f = textView;
        textView.setTextSize(0, is4.a.h(context, R.dimen.ia));
        this.f70067e = (TextView) viewInflate.findViewById(R.id.o_q);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.hco);
        this.f70069g = imageView;
        imageView.setOnClickListener(i0Var);
        this.f70068f.setImeOptions(integer);
        String str = this.f70070h;
        if (!x8.K0(str)) {
            this.f70068f.setHint(str);
        }
        String str2 = this.f70071i;
        if (!x8.K0(str2)) {
            this.f70067e.setText(str2);
        }
        Rect rect = new Rect();
        a(this.f70068f, rect);
        this.f70068f.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        setPadding(is4.a.b(getContext(), 8), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        if (resourceId3 != -1) {
            this.f70069g.setImageResource(resourceId3);
        }
        if (!z16) {
            this.f70068f.setSingleLine(false);
        }
        this.f70068f.setOnTouchListener(new d0(this));
        this.f70068f.setOnLongClickListener(new h0(this));
    }

    private Rect getValidRectOfInfoIv() {
        Rect rect = new Rect();
        this.f70069g.getHitRect(rect);
        rect.left -= 50;
        rect.right += 50;
        rect.top -= 25;
        rect.bottom += 25;
        return rect;
    }

    public final void a(View view, Rect rect) {
        rect.left = view.getPaddingLeft();
        rect.right = view.getPaddingRight();
        rect.top = view.getPaddingTop();
        rect.bottom = view.getPaddingBottom();
    }

    public void b() {
        setBackgroundResource(0);
        this.f70067e.setTextColor(getResources().getColor(R.color.tk));
        this.f70068f.setTextColor(getResources().getColor(R.color.a0c));
        this.f70068f.setInputType(0);
        this.f70068f.clearFocus();
        this.f70068f.setSingleLine(false);
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f70068f.getWindowToken(), 0);
    }

    public final void c(boolean z16) {
        boolean z17 = this.f70073n;
        int i16 = this.f70072m;
        if (!z17 || x8.K0(getText())) {
            if (i16 != 0 && i16 != 1) {
                if (i16 == 2) {
                    this.f70069g.setVisibility(0);
                    this.f70069g.setContentDescription(getContext().getString(R.string.e1));
                    return;
                } else if (i16 == 3) {
                    this.f70069g.setVisibility(0);
                    this.f70069g.setContentDescription(getContext().getString(R.string.fb));
                    return;
                } else if (i16 != 4) {
                    this.f70069g.setVisibility(8);
                    return;
                }
            }
            this.f70069g.setVisibility(8);
            return;
        }
        this.f70069g.setImageResource(R.drawable.aj3);
        this.f70069g.setContentDescription(getContext().getString(R.string.b91));
        if (i16 != 0 && i16 != 1) {
            if (i16 == 2) {
                this.f70069g.setVisibility(0);
                this.f70069g.setContentDescription(getContext().getString(R.string.e1));
                return;
            } else if (i16 == 3) {
                this.f70069g.setVisibility(0);
                this.f70069g.setContentDescription(getContext().getString(R.string.fb));
                return;
            } else if (i16 != 4 && i16 != 5) {
                this.f70069g.setVisibility(8);
                return;
            }
        }
        if (z16) {
            this.f70069g.setVisibility(0);
        } else {
            this.f70069g.setVisibility(8);
        }
    }

    public String getText() {
        return this.f70068f.getText().toString();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f70066d;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        if (this.f70074o) {
            this.f70067e.setEnabled(true);
        } else {
            this.f70067e.setEnabled(false);
        }
        if (view == this.f70068f) {
            Rect rect = new Rect();
            a(this, rect);
            if (z16) {
                setBackgroundResource(R.drawable.c7a);
            } else {
                setBackgroundResource(R.drawable.c7b);
            }
            setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        c(z16);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f70073n) {
            if (!((this.f70069g.getVisibility() == 0) && getValidRectOfInfoIv().contains((int) motionEvent.getX(), (int) motionEvent.getY()))) {
                return true;
            }
        }
        return false;
    }

    public void setBankNumberValStr(String str) {
        if (this.f70072m == 5) {
            String strReplace = str.replace(" ", "");
            if (strReplace.length() >= 4) {
                StringBuilder sb6 = new StringBuilder();
                int i16 = 0;
                while (i16 < strReplace.length() / 4) {
                    int i17 = i16 * 4;
                    i16++;
                    sb6.append(strReplace.substring(i17, i16 * 4));
                    sb6.append(" ");
                }
                sb6.append(strReplace.substring((strReplace.length() / 4) * 4, strReplace.length()));
                str = sb6.toString();
            }
        }
        this.f70068f.setText(str);
    }

    public void setEditBG(int i16) {
        if (this.f70068f != null) {
            Rect rect = new Rect();
            a(this.f70068f, rect);
            this.f70068f.setBackgroundResource(i16);
            this.f70068f.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f70068f.setEllipsize(truncateAt);
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.f70073n = z16;
        this.f70069g.setEnabled(true);
    }

    public void setHintStr(String str) {
        this.f70068f.setHint(str);
    }

    public void setImeOptions(int i16) {
        this.f70068f.setImeOptions(i16);
    }

    public void setInfoIvOnClickListener(j0 j0Var) {
    }

    public void setInfoIvVisible(int i16) {
        this.f70069g.setVisibility(i16);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(onFocusChangeListener);
        this.f70066d = onFocusChangeListener;
    }

    public void setOnInputInvoiceTypeChangeListener(k0 k0Var) {
    }

    public void setOnInputValidChangeListener(l0 l0Var) {
    }

    public void setTipStr(String str) {
        this.f70067e.setText(str);
    }

    public void setTipTextColor(int i16) {
        TextView textView = this.f70067e;
        if (textView != null) {
            textView.setTextColor(i16);
        }
    }

    public void setValStr(String str) {
        this.f70068f.setText(str);
    }

    public InvoiceQrcodeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
