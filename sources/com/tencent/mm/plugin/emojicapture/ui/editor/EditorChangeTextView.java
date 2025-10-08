package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.TextColorSelector;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.InsectRelativeLayout;
import di5.l;
import fv1.g;
import fv1.n;
import fv1.p;
import fv1.q;
import fv1.r;
import fv1.s;
import fv1.t;
import fv1.u;
import fv1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import vu1.c;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000fB!\u0012\u0006\u0010&\u001a\u00020%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010)\u001a\u00020\t\u00a2\u0006\u0004\b*\u0010+B\u001b\b\u0016\u0012\u0006\u0010&\u001a\u00020%\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u00a2\u0006\u0004\b*\u0010,J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u001e\u0010\u000e\u001a\u00020\u00052\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0016R$\u0010\r\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001c\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#\u00a8\u0006-"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView;", "Lcom/tencent/mm/ui/widget/InsectRelativeLayout;", "", "", "visible", "Loh5/f0;", "setImeVisibility", "show", "setShow", "", "visibility", "setVisibility", "Lkotlin/Function1;", "callback", "setOnVisibleChangeCallback", "Lfv1/u;", "s", "Lfv1/u;", "getCallback", "()Lfv1/u;", "setCallback", "(Lfv1/u;)V", BaseSwitches.V, "Z", "getTextChanged", "()Z", "setTextChanged", "(Z)V", "textChanged", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "w", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "getReporter", "()Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "setReporter", "(Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;)V", "reporter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorChangeTextView extends InsectRelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public final View f93171m;

    /* renamed from: n, reason: collision with root package name */
    public final View f93172n;

    /* renamed from: o, reason: collision with root package name */
    public final EditText f93173o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f93174p;

    /* renamed from: q, reason: collision with root package name */
    public final TextColorSelector f93175q;

    /* renamed from: r, reason: collision with root package name */
    public int f93176r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public u callback;

    /* renamed from: t, reason: collision with root package name */
    public int f93178t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f93179u;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public boolean textChanged;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public EmojiCaptureReporter reporter;

    /* renamed from: x, reason: collision with root package name */
    public final Runnable f93182x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorChangeTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        new Rect();
        View.inflate(context, R.layout.f44823a60, this);
        View viewFindViewById = findViewById(R.id.bes);
        o.f(viewFindViewById, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById;
        this.f93173o = editText;
        View viewFindViewById2 = findViewById(R.id.bep);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f93171m = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ber);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f93172n = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f43460o42);
        o.f(viewFindViewById4, "findViewById(...)");
        TextColorSelector textColorSelector = (TextColorSelector) viewFindViewById4;
        this.f93175q = textColorSelector;
        View viewFindViewById5 = findViewById(R.id.cth);
        o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f93174p = imageView;
        editText.setOnFocusChangeListener(new n(this));
        editText.addTextChangedListener(new fv1.o(this));
        viewFindViewById2.setOnClickListener(new p(this));
        viewFindViewById3.setOnClickListener(new q(this));
        imageView.setOnClickListener(new r(this));
        textColorSelector.setColorList(cv1.n.f206416a);
        textColorSelector.setSelected(0);
        textColorSelector.setColorSelectedCallback(new s(this));
        setOnClickListener(new t(this));
        setLayerType(1, null);
        this.f93182x = new v(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImeVisibility(boolean z16) {
        Runnable runnable = this.f93182x;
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
        this.f93178t = i16;
        boolean z16 = i16 > nk.c(getContext());
        if (!this.f93179u) {
            return false;
        }
        if (!z16) {
            return true;
        }
        this.f93179u = false;
        return false;
    }

    public final void e() {
        u uVar = this.callback;
        if (uVar != null) {
            CaptureEditorContainer captureEditorContainer = ((g) uVar).f233817a;
            c presenter = captureEditorContainer.getPresenter();
            if (presenter != null) {
                ((av1.v) presenter).j(null, 0, false);
            }
            captureEditorContainer.f93157m.setShow(false);
        }
        this.f93173o.clearFocus();
        if (this.textChanged) {
            EmojiCaptureReporter.b(16, getReporter().f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, getReporter().G);
        }
        EmojiCaptureReporter.b(14, getReporter().f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, getReporter().G);
    }

    public final u getCallback() {
        return this.callback;
    }

    public final EmojiCaptureReporter getReporter() {
        EmojiCaptureReporter emojiCaptureReporter = this.reporter;
        if (emojiCaptureReporter != null) {
            return emojiCaptureReporter;
        }
        o.o("reporter");
        throw null;
    }

    public final boolean getTextChanged() {
        return this.textChanged;
    }

    public final void setCallback(u uVar) {
        this.callback = uVar;
    }

    public void setOnVisibleChangeCallback(l lVar) {
    }

    public final void setReporter(EmojiCaptureReporter emojiCaptureReporter) {
        o.g(emojiCaptureReporter, "<set-?>");
        this.reporter = emojiCaptureReporter;
    }

    public void setShow(boolean z16) {
        if (z16) {
            setVisibility(0);
            setPadding(0, 0, 0, this.f93178t);
        } else {
            this.f93179u = true;
            setVisibility(8);
        }
    }

    public final void setTextChanged(boolean z16) {
        this.textChanged = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            this.f93173o.requestFocus();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorChangeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
