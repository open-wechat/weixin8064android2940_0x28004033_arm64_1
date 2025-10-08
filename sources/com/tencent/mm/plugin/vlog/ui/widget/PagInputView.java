package com.tencent.mm.plugin.vlog.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uc4.a;
import uc4.b;
import uc4.c;
import uc4.d;
import uc4.e;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB\u001b\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\b\u001b\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002R6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/widget/PagInputView;", "Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "", "visible", "Loh5/f0;", "setImeVisibility", "", MimeTypes.BASE_TYPE_TEXT, "setup", "getResult", "show", "setShow", "Lkotlin/Function1;", "Lcom/tencent/mm/plugin/vlog/ui/widget/ChangeTextCallback;", "r", "Ldi5/l;", "getTextChangeCallback", "()Ldi5/l;", "setTextChangeCallback", "(Ldi5/l;)V", "textChangeCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class PagInputView extends InsectRelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public final View f166065m;

    /* renamed from: n, reason: collision with root package name */
    public final View f166066n;

    /* renamed from: o, reason: collision with root package name */
    public final EditText f166067o;

    /* renamed from: p, reason: collision with root package name */
    public int f166068p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f166069q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public l textChangeCallback;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f166071s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.a5o, this);
        setBackgroundResource(R.color.a7p);
        View viewFindViewById = findViewById(R.id.d6_);
        o.f(viewFindViewById, "findViewById(...)");
        this.f166065m = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.d6a);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f166066n = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.d6v);
        o.f(viewFindViewById3, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById3;
        this.f166067o = editText;
        editText.setOnFocusChangeListener(new a(this));
        viewFindViewById.setOnClickListener(new b(this));
        viewFindViewById2.setOnClickListener(new c(this));
        setOnClickListener(new d(this));
        this.f166071s = new e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImeVisibility(boolean z16) {
        Runnable runnable = this.f166071s;
        if (z16) {
            post(runnable);
            return;
        }
        removeCallbacks(runnable);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    @Override // com.tencent.mm.ui.widget.InsectRelativeLayout
    public boolean a(int i16) {
        this.f166068p = i16;
        boolean z16 = i16 > nk.c(getContext());
        if (!this.f166069q) {
            return false;
        }
        if (!z16) {
            return true;
        }
        this.f166069q = false;
        return false;
    }

    public final String getResult() {
        return this.f166067o.getText().toString();
    }

    public final l getTextChangeCallback() {
        return this.textChangeCallback;
    }

    public final void setShow(boolean z16) {
        EditText editText = this.f166067o;
        if (z16) {
            setVisibility(0);
            setPadding(0, 0, 0, this.f166068p);
            editText.requestFocus();
        } else {
            editText.clearFocus();
            this.f166069q = true;
            setVisibility(8);
        }
    }

    public final void setTextChangeCallback(l lVar) {
        this.textChangeCallback = lVar;
    }

    public final void setup(String text) {
        o.g(text, "text");
        EditText editText = this.f166067o;
        editText.setText(text);
        editText.setSelection(0, text.length());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PagInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
