package com.tencent.mm.ui.base;

import a45.f;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.wj;
import com.tencent.mm.view.MaxHeightFrameLayout;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import fi5.d;
import g4.w1;
import is4.a;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l55.h;
import oa.b;
import tw4.n3;
import tw4.o3;
import tw4.p3;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010D\u001a\u00020C\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E\u00a2\u0006\u0004\bG\u0010HJ\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010(\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010,\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"\"\u0004\b+\u0010$R*\u00101\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00038\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\"\u00105\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\"\u00107\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u0011\u0010:\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u001aR$\u0010?\u001a\u00020;2\u0006\u0010-\u001a\u00020;8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b\f\u0010>R(\u0010B\u001a\u0004\u0018\u00010;2\b\u0010-\u001a\u0004\u0018\u00010;8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b@\u0010=\"\u0004\bA\u0010>\u00a8\u0006I"}, d2 = {"Lcom/tencent/mm/ui/base/MMLimitedClearEditText;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/tools/w3;", "", "getLayoutId", "Landroid/view/View$OnFocusChangeListener;", "l", "Loh5/f0;", "setOnFocusChangeListener", "", "getActualText", "s", "setText", b.INDEX, "setSelection", "", "getTextSize", "Lcom/tencent/mm/ui/base/NestedScrollEditText;", "e", "Lcom/tencent/mm/ui/base/NestedScrollEditText;", "getEditText", "()Lcom/tencent/mm/ui/base/NestedScrollEditText;", "editText", "h", "I", "getTextLimitLength", "()I", "setTextLimitLength", "(I)V", "textLimitLength", "", "i", "Z", "isFilterExceed", "()Z", "setFilterExceed", "(Z)V", "m", "getHintToText", "setHintToText", "hintToText", "n", "getShowClearBtn", "setShowClearBtn", "showClearBtn", "value", "o", "getMaxHeight", "setMaxHeight", "maxHeight", "p", "getMaxLines", "setMaxLines", "maxLines", "q", "isEdited", "setEdited", "getLeftLengthToShowRemainTips", "leftLengthToShowRemainTips", "", "getText", "()Ljava/lang/CharSequence;", "(Ljava/lang/CharSequence;)V", MimeTypes.BASE_TYPE_TEXT, "getHint", "setHint", "hint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class MMLimitedClearEditText extends LinearLayout implements w3 {

    /* renamed from: d */
    public final MaxHeightFrameLayout f185853d;

    /* renamed from: e, reason: from kotlin metadata */
    public final NestedScrollEditText editText;

    /* renamed from: f */
    public final ImageView f185855f;

    /* renamed from: g */
    public final TextView f185856g;

    /* renamed from: h, reason: from kotlin metadata */
    public int textLimitLength;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isFilterExceed;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean hintToText;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean showClearBtn;

    /* renamed from: o, reason: from kotlin metadata */
    public int maxHeight;

    /* renamed from: p, reason: from kotlin metadata */
    public int maxLines;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isEdited;

    /* renamed from: r */
    public View.OnFocusChangeListener f185864r;

    public /* synthetic */ MMLimitedClearEditText(Context context, AttributeSet attributeSet, int i16, i iVar) {
        this(context, (i16 & 2) != 0 ? null : attributeSet);
    }

    public static final void a(MMLimitedClearEditText mMLimitedClearEditText) {
        int iG;
        boolean z16 = mMLimitedClearEditText.showClearBtn;
        ImageView imageView = mMLimitedClearEditText.f185855f;
        NestedScrollEditText nestedScrollEditText = mMLimitedClearEditText.editText;
        if (z16 && !o.b(String.valueOf(nestedScrollEditText.getText()), "") && nestedScrollEditText.isFocused()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        boolean zIsFocused = nestedScrollEditText.isFocused();
        TextView textView = mMLimitedClearEditText.f185856g;
        if (!zIsFocused) {
            if (mMLimitedClearEditText.c()) {
                textView.setVisibility(0);
                return;
            } else {
                textView.setVisibility(8);
                return;
            }
        }
        if ((mMLimitedClearEditText.textLimitLength > 0 && mMLimitedClearEditText.textLimitLength - mMLimitedClearEditText.getLeftLengthToShowRemainTips() <= (iG = q3.g(String.valueOf(nestedScrollEditText.getText()))) && iG <= mMLimitedClearEditText.textLimitLength) || mMLimitedClearEditText.c()) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public final void b(TextWatcher watcher) {
        o.g(watcher, "watcher");
        this.editText.addTextChangedListener(watcher);
    }

    public final boolean c() {
        return this.textLimitLength > 0 && q3.g(String.valueOf(this.editText.getText())) > this.textLimitLength;
    }

    public final int d(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        int height = 0;
        if (viewGroup == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null && layoutParams.height == -2) {
            return d(viewGroup);
        }
        w1 w1Var = new w1(viewGroup);
        boolean z16 = false;
        while (w1Var.hasNext()) {
            View view2 = (View) w1Var.next();
            if (o.b(view, view2)) {
                z16 = true;
            } else if (z16) {
                height += view2.getHeight() + wj.b(view2) + wj.a(view2);
            }
        }
        return height;
    }

    public final void e(TextWatcher watcher) {
        o.g(watcher, "watcher");
        this.editText.removeTextChangedListener(watcher);
    }

    public final String getActualText() {
        String string;
        NestedScrollEditText nestedScrollEditText = this.editText;
        CharSequence text = nestedScrollEditText.getText();
        if (text != null) {
            if (text.length() == 0) {
                text = nestedScrollEditText.getHint();
            }
            if (text != null && (string = text.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    public final NestedScrollEditText getEditText() {
        return this.editText;
    }

    public final CharSequence getHint() {
        return this.editText.getHint();
    }

    public final boolean getHintToText() {
        return this.hintToText;
    }

    public int getLayoutId() {
        return R.layout.e1s;
    }

    public final int getLeftLengthToShowRemainTips() {
        return p.f(this.textLimitLength / 20, 3, 50);
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    public final boolean getShowClearBtn() {
        return this.showClearBtn;
    }

    public final CharSequence getText() {
        Editable text = this.editText.getText();
        return text == null ? "" : text;
    }

    public final int getTextLimitLength() {
        return this.textLimitLength;
    }

    public final float getTextSize() {
        return this.editText.getTextSize();
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) throws Resources.NotFoundException {
        int iH = h.a(getContext())[1] + nk.h(getContext());
        int[] iArr = new int[2];
        MaxHeightFrameLayout maxHeightFrameLayout = this.f185853d;
        maxHeightFrameLayout.getLocationOnScreen(iArr);
        int iD = (((iH - iArr[1]) - d(maxHeightFrameLayout)) - a.f(getContext(), R.dimen.cn)) - i16;
        if (iD < 0) {
            iD = 0;
        }
        maxHeightFrameLayout.setMaxHeight(iD);
        maxHeightFrameLayout.requestLayout();
    }

    public final void setEdited(boolean z16) {
        this.isEdited = z16;
    }

    public final void setFilterExceed(boolean z16) {
        this.isFilterExceed = z16;
    }

    public final void setHint(CharSequence charSequence) {
        this.editText.setHint(charSequence);
    }

    public final void setHintToText(boolean z16) {
        this.hintToText = z16;
    }

    public final void setMaxHeight(int i16) {
        this.maxHeight = i16;
        if (i16 != -1) {
            this.editText.setMaxHeight(i16);
        }
    }

    public final void setMaxLines(int i16) {
        this.maxLines = i16;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f185864r = onFocusChangeListener;
    }

    public final void setSelection(int i16) {
        this.editText.setSelection(i16);
    }

    public final void setShowClearBtn(boolean z16) {
        this.showClearBtn = z16;
    }

    public final void setText(CharSequence value) {
        o.g(value, "value");
        this.editText.setText(value);
    }

    public final void setTextLimitLength(int i16) {
        this.textLimitLength = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMLimitedClearEditText(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        o.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261586p);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.textLimitLength = typedArrayObtainStyledAttributes.getInt(8, 100000);
        this.isFilterExceed = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.hintToText = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.showClearBtn = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.maxHeight = d.b(typedArrayObtainStyledAttributes.getDimension(0, -1.0f));
        this.maxLines = typedArrayObtainStyledAttributes.getInt(2, -1);
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        View viewFindViewById = findViewById(R.id.d6q);
        o.f(viewFindViewById, "findViewById(...)");
        NestedScrollEditText nestedScrollEditText = (NestedScrollEditText) viewFindViewById;
        this.editText = nestedScrollEditText;
        View viewFindViewById2 = findViewById(R.id.sss);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f185853d = (MaxHeightFrameLayout) viewFindViewById2;
        nestedScrollEditText.setInputType(typedArrayObtainStyledAttributes.getInt(3, 0));
        nestedScrollEditText.setImeOptions(typedArrayObtainStyledAttributes.getInt(4, 0));
        nestedScrollEditText.setHint(typedArrayObtainStyledAttributes.getString(1));
        nestedScrollEditText.setTextSize(0, a.h(context, R.dimen.r));
        int i16 = this.maxHeight;
        if (i16 != -1) {
            nestedScrollEditText.setMaxHeight(i16);
        }
        int i17 = this.maxLines;
        if (i17 != -1) {
            nestedScrollEditText.setMaxLines(i17);
        }
        View viewFindViewById3 = findViewById(R.id.ssx);
        ImageView imageView = (ImageView) viewFindViewById3;
        Drawable drawableE = gk.e(imageView.getContext(), R.drawable.c6x, imageView.getResources().getColor(R.color.ah3));
        drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
        imageView.setImageDrawable(drawableE);
        imageView.setOnClickListener(new n3(this));
        imageView.setVisibility(8);
        o.f(viewFindViewById3, "apply(...)");
        this.f185855f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ssy);
        ((TextView) viewFindViewById4).setVisibility(8);
        o.f(viewFindViewById4, "apply(...)");
        this.f185856g = (TextView) viewFindViewById4;
        nestedScrollEditText.addTextChangedListener(new o3(this, context));
        nestedScrollEditText.setOnFocusChangeListener(new p3(this));
        if (this.isFilterExceed) {
            f fVarB = f.b(nestedScrollEditText);
            int i18 = this.textLimitLength * 2;
            fVarB.f1004f = 0;
            fVarB.f1003e = i18;
            fVarB.d(null);
        }
    }

    public final void setText(String str) {
        this.editText.setText(str);
    }
}
