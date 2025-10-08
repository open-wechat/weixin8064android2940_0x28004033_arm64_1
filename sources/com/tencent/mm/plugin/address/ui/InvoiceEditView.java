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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class InvoiceEditView extends RelativeLayout implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f70043d;

    /* renamed from: e, reason: collision with root package name */
    public t f70044e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnFocusChangeListener f70045f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f70046g;

    /* renamed from: h, reason: collision with root package name */
    public EditText f70047h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f70048i;

    /* renamed from: m, reason: collision with root package name */
    public final String f70049m;

    /* renamed from: n, reason: collision with root package name */
    public final String f70050n;

    /* renamed from: o, reason: collision with root package name */
    public int f70051o;

    /* renamed from: p, reason: collision with root package name */
    public final int f70052p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f70053q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f70054r;

    /* renamed from: s, reason: collision with root package name */
    public final int f70055s;

    /* renamed from: t, reason: collision with root package name */
    public String f70056t;

    public InvoiceEditView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f70043d = false;
        this.f70049m = "";
        this.f70050n = "";
        this.f70051o = 0;
        this.f70052p = -1;
        this.f70053q = true;
        this.f70054r = false;
        this.f70055s = 100;
        q qVar = new q(this);
        this.f70056t = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yi.t.f437019e, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        if (resourceId != 0) {
            this.f70049m = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(13, 0);
        if (resourceId2 != 0) {
            this.f70050n = context.getString(resourceId2);
        }
        int integer = typedArrayObtainStyledAttributes.getInteger(3, 1);
        this.f70052p = typedArrayObtainStyledAttributes.getInteger(5, 0);
        this.f70053q = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getInt(0, 19);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(4, 5);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(1, R.drawable.f38936b84);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(10, -1);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.f38936b84);
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(12, true);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.blf, (ViewGroup) this, true);
        EditText editText = (EditText) viewInflate.findViewById(R.id.h0c);
        this.f70047h = editText;
        editText.setTextSize(0, is4.a.h(context, R.dimen.f36708ia));
        this.f70046g = (TextView) viewInflate.findViewById(R.id.o_q);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.hco);
        this.f70048i = imageView;
        imageView.setOnClickListener(qVar);
        this.f70047h.setImeOptions(integer2);
        this.f70047h.setInputType(integer);
        if (integer == 2) {
            this.f70047h.setKeyListener(new n(this));
        } else if (integer == 3) {
            this.f70047h.setKeyListener(new o(this));
        } else {
            this.f70047h.setInputType(integer);
        }
        d(this.f70047h.isFocused());
        this.f70047h.addTextChangedListener(new p(this));
        this.f70047h.setOnFocusChangeListener(this);
        String str = this.f70049m;
        if (!x8.K0(str)) {
            this.f70047h.setHint(str);
        }
        String str2 = this.f70050n;
        if (!x8.K0(str2)) {
            this.f70046g.setText(str2);
        }
        Rect rect = new Rect();
        a(this.f70047h, rect);
        if (this.f70053q) {
            this.f70054r = false;
            this.f70047h.setBackgroundResource(resourceId5);
            setBackgroundResource(resourceId3);
        } else {
            this.f70047h.setEnabled(false);
            this.f70047h.setTextColor(getResources().getColor(R.color.f35453c9));
            this.f70047h.setFocusable(false);
            this.f70047h.setClickable(false);
            this.f70047h.setBackgroundResource(R.drawable.f38936b84);
            setBackgroundResource(R.drawable.f38111q2);
            setPadding(is4.a.b(getContext(), 8), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        this.f70047h.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        if (resourceId4 != -1) {
            this.f70048i.setImageResource(resourceId4);
        }
        if (z16) {
            return;
        }
        this.f70047h.setSingleLine(false);
    }

    private Rect getValidRectOfInfoIv() {
        Rect rect = new Rect();
        this.f70048i.getHitRect(rect);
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

    public boolean b() {
        String string = this.f70047h.getText().toString();
        int i16 = this.f70055s;
        int i17 = this.f70052p;
        return i17 != 0 ? i17 != 1 ? i17 != 4 ? i17 != 5 ? string.length() >= 0 && string.length() <= i16 : string.length() <= 48 : string.length() <= 100 : string.length() == 0 || (string.length() >= 0 && string.length() <= i16) : string.length() >= 0 && string.length() <= i16;
    }

    public boolean c() {
        String text = getText();
        String str = this.f70056t;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return !text.equals(str);
    }

    public final void d(boolean z16) {
        boolean z17 = this.f70053q;
        int i16 = this.f70052p;
        if (!z17 || x8.K0(getText())) {
            if (i16 != 0 && i16 != 1) {
                if (i16 == 2) {
                    this.f70048i.setVisibility(0);
                    this.f70048i.setContentDescription(getContext().getString(R.string.f45843e1));
                    return;
                } else if (i16 == 3) {
                    this.f70048i.setVisibility(0);
                    this.f70048i.setContentDescription(getContext().getString(R.string.f45885fb));
                    return;
                } else if (i16 != 4) {
                    this.f70048i.setVisibility(8);
                    return;
                }
            }
            this.f70048i.setVisibility(8);
            return;
        }
        this.f70048i.setImageResource(R.drawable.f38680aj3);
        this.f70048i.setContentDescription(getContext().getString(R.string.f46888b91));
        if (i16 != 0 && i16 != 1) {
            if (i16 == 2) {
                this.f70048i.setVisibility(0);
                this.f70048i.setContentDescription(getContext().getString(R.string.f45843e1));
                return;
            } else if (i16 == 3) {
                this.f70048i.setVisibility(0);
                this.f70048i.setContentDescription(getContext().getString(R.string.f45885fb));
                return;
            } else if (i16 != 4 && i16 != 5) {
                this.f70048i.setVisibility(8);
                return;
            }
        }
        if (z16) {
            this.f70048i.setVisibility(0);
        } else {
            this.f70048i.setVisibility(8);
        }
    }

    public String getText() {
        return this.f70047h.getText().toString();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f70045f;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z16);
        }
        t tVar = this.f70044e;
        if (tVar != null) {
            ((AddInvoiceUI) tVar).K6();
        }
        if (this.f70054r) {
            this.f70046g.setEnabled(true);
        } else {
            this.f70046g.setEnabled(false);
        }
        if (view == this.f70047h) {
            Rect rect = new Rect();
            a(this, rect);
            if (z16) {
                setBackgroundResource(R.drawable.c7a);
            } else {
                setBackgroundResource(R.drawable.c7b);
            }
            setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
        d(z16);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f70053q) {
            if (!((this.f70048i.getVisibility() == 0) && getValidRectOfInfoIv().contains((int) motionEvent.getX(), (int) motionEvent.getY()))) {
                return true;
            }
        }
        return false;
    }

    public void setBankNumberValStr(String str) {
        if (this.f70052p == 5) {
            String strReplace = str.replace(" ", "");
            if (strReplace.length() >= 4) {
                StringBuilder sb6 = new StringBuilder();
                int i16 = 0;
                if (strReplace.length() % 4 == 0) {
                    while (i16 < (strReplace.length() / 4) - 1) {
                        int i17 = i16 * 4;
                        i16++;
                        sb6.append(strReplace.substring(i17, i16 * 4));
                        sb6.append(" ");
                    }
                } else {
                    while (i16 < strReplace.length() / 4) {
                        int i18 = i16 * 4;
                        i16++;
                        sb6.append(strReplace.substring(i18, i16 * 4));
                        sb6.append(" ");
                    }
                    sb6.append(strReplace.substring((strReplace.length() / 4) * 4, strReplace.length()));
                    str = sb6.toString();
                }
            }
        }
        this.f70047h.setText(str);
        EditText editText = this.f70047h;
        editText.setSelection(editText.getText().length());
    }

    public void setEditBG(int i16) {
        if (this.f70047h != null) {
            Rect rect = new Rect();
            a(this.f70047h, rect);
            this.f70047h.setBackgroundResource(i16);
            this.f70047h.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        this.f70047h.setEllipsize(truncateAt);
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        super.setEnabled(z16);
        this.f70053q = z16;
        this.f70048i.setEnabled(true);
    }

    public void setHintStr(String str) {
        this.f70047h.setHint(str);
    }

    public void setImeOptions(int i16) {
        this.f70047h.setImeOptions(i16);
    }

    public void setInfoIvOnClickListener(r rVar) {
    }

    public void setInfoIvVisible(int i16) {
        this.f70048i.setVisibility(i16);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(onFocusChangeListener);
        this.f70045f = onFocusChangeListener;
    }

    public void setOnInputInvoiceTypeChangeListener(s sVar) {
    }

    public void setOnInputValidChangeListener(t tVar) {
        this.f70044e = tVar;
    }

    public void setTipStr(String str) {
        this.f70046g.setText(str);
    }

    public void setTipTextColor(int i16) {
        TextView textView = this.f70046g;
        if (textView != null) {
            textView.setTextColor(i16);
        }
    }

    public void setValStr(String str) {
        this.f70047h.setText(str);
        EditText editText = this.f70047h;
        editText.setSelection(editText.getText().length());
        this.f70056t = str;
    }

    public InvoiceEditView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
