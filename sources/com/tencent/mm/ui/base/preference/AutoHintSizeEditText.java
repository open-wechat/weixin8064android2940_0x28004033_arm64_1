package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.graphics.Paint;
import android.text.Editable;
import android.util.AttributeSet;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class AutoHintSizeEditText extends EditText {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f186148i = 0;

    /* renamed from: d, reason: collision with root package name */
    public float f186149d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f186150e;

    /* renamed from: f, reason: collision with root package name */
    public String f186151f;

    /* renamed from: g, reason: collision with root package name */
    public int f186152g;

    /* renamed from: h, reason: collision with root package name */
    public float f186153h;

    public AutoHintSizeEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186151f = "";
        this.f186152g = Integer.MIN_VALUE;
        float textSize = getTextSize();
        this.f186149d = textSize;
        this.f186153h = textSize;
        this.f186150e = new Paint(getPaint());
        addTextChangedListener(new a(this));
    }

    public final void a(Editable editable, CharSequence charSequence, int i16) {
        float f16;
        if (editable != null && !x8.K0(editable.toString())) {
            if (getTextSize() != this.f186149d) {
                setTextSize(0, this.f186149d);
                return;
            }
            return;
        }
        if (charSequence == null || x8.K0(charSequence.toString())) {
            if (getTextSize() != this.f186149d) {
                setTextSize(0, this.f186149d);
                return;
            }
            return;
        }
        String string = charSequence.toString();
        if (this.f186151f.equals(string) && this.f186152g == i16) {
            if (getTextSize() != this.f186153h) {
                setTextSize(0, this.f186153h);
                return;
            }
            return;
        }
        this.f186151f = string;
        this.f186152g = i16;
        float f17 = i16;
        if (getPaint().measureText(string) > f17) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f36742ja);
            int iB = is4.a.b(getContext(), 1);
            int i17 = (int) this.f186149d;
            do {
                i17 -= iB;
                if (i17 <= dimensionPixelSize) {
                    return;
                }
                f16 = i17;
                this.f186150e.setTextSize(f16);
            } while (this.f186150e.measureText(string) >= f17);
            this.f186153h = f16;
            setTextSize(0, f16);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            a(getText(), getHint(), ((i18 - i16) - getPaddingLeft()) - getPaddingRight());
        }
    }

    public AutoHintSizeEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186151f = "";
        this.f186152g = Integer.MIN_VALUE;
        float textSize = getTextSize();
        this.f186149d = textSize;
        this.f186153h = textSize;
        this.f186150e = new Paint(getPaint());
        addTextChangedListener(new a(this));
    }
}
