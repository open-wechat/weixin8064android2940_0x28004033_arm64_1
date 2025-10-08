package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import cv1.n;
import di5.a;
import fv1.b;
import fv1.e;
import fv1.f;
import fv1.g;
import fv1.h;
import fv1.i;
import fv1.j;
import fv1.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;
import vj.x9;
import vj.y9;
import vu1.c;
import vu1.d;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\u000b\u00a2\u0006\u0004\b#\u0010$B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b#\u0010%J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer;", "Landroid/widget/RelativeLayout;", "Lvu1/d;", "Lcom/tencent/mm/plugin/emojicapture/api/EmojiCaptureReporter;", "reporter", "Loh5/f0;", "setReporter", "Lcom/tencent/mm/plugin/emojicapture/ui/EmojiVideoPlayTextureView;", "getVideoPlayView", "Lcom/tencent/mm/plugin/emojicapture/ui/editor/EditorItemContainer;", "getItemContainer", "", "visibility", "setVisibility", "Lvu1/c;", "e", "Lvu1/c;", "getPresenter", "()Lvu1/c;", "setPresenter", "(Lvu1/c;)V", "presenter", "", "B", "J", "getStartTick", "()J", "setStartTick", "(J)V", "startTick", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CaptureEditorContainer extends RelativeLayout implements d {
    public final Drawable A;

    /* renamed from: B, reason: from kotlin metadata */
    public long startTick;
    public a C;
    public final m D;

    /* renamed from: d */
    public final String f93151d;

    /* renamed from: e, reason: from kotlin metadata */
    public c presenter;

    /* renamed from: f */
    public EmojiCaptureReporter f93153f;

    /* renamed from: g */
    public final ViewGroup f93154g;

    /* renamed from: h */
    public EmojiVideoPlayTextureView f93155h;

    /* renamed from: i */
    public final EditorItemContainer f93156i;

    /* renamed from: m */
    public final EditorChangeTextView f93157m;

    /* renamed from: n */
    public final View f93158n;

    /* renamed from: o */
    public final View f93159o;

    /* renamed from: p */
    public final View f93160p;

    /* renamed from: q */
    public final View f93161q;

    /* renamed from: r */
    public final ImageView f93162r;

    /* renamed from: s */
    public final ImageView f93163s;

    /* renamed from: t */
    public final ImageView f93164t;

    /* renamed from: u */
    public final ChatFooterPanel f93165u;

    /* renamed from: v */
    public final Drawable f93166v;

    /* renamed from: w */
    public final Drawable f93167w;

    /* renamed from: x */
    public final Drawable f93168x;

    /* renamed from: y */
    public final Drawable f93169y;

    /* renamed from: z */
    public final Drawable f93170z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureEditorContainer(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93151d = "MicroMsg.CaptureEditorContainer";
        new Matrix();
        View.inflate(context, R.layout.a6m, this);
        View viewFindViewById = findViewById(R.id.dag);
        o.f(viewFindViewById, "findViewById(...)");
        this.f93154g = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.d8g);
        o.f(viewFindViewById2, "findViewById(...)");
        EditorItemContainer editorItemContainer = (EditorItemContainer) viewFindViewById2;
        this.f93156i = editorItemContainer;
        View viewFindViewById3 = findViewById(R.id.bet);
        o.f(viewFindViewById3, "findViewById(...)");
        EditorChangeTextView editorChangeTextView = (EditorChangeTextView) viewFindViewById3;
        this.f93157m = editorChangeTextView;
        View viewFindViewById4 = findViewById(R.id.d96);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f93158n = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.d8s);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f93159o = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.d8w);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f93160p = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.d7f);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f93161q = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.d8t);
        o.f(viewFindViewById8, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById8;
        this.f93162r = imageView;
        View viewFindViewById9 = findViewById(R.id.d8x);
        o.f(viewFindViewById9, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById9;
        this.f93163s = imageView2;
        View viewFindViewById10 = findViewById(R.id.d7g);
        o.f(viewFindViewById10, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById10;
        this.f93164t = imageView3;
        View viewFindViewById11 = findViewById(R.id.odz);
        o.f(viewFindViewById11, "findViewById(...)");
        View viewFindViewById12 = findViewById(R.id.jl1);
        o.f(viewFindViewById12, "findViewById(...)");
        Drawable drawableE = gk.e(context, R.raw.icons_filled_remove_bg, n.c(this));
        o.f(drawableE, "getColorDrawable(...)");
        this.f93166v = drawableE;
        Drawable drawableE2 = gk.e(context, R.raw.icons_outlined_remove_bg, n.b(this));
        o.f(drawableE2, "getColorDrawable(...)");
        this.f93167w = drawableE2;
        Drawable drawableE3 = gk.e(context, R.raw.icons_filled_play_quickly, n.c(this));
        o.f(drawableE3, "getColorDrawable(...)");
        this.f93168x = drawableE3;
        Drawable drawableE4 = gk.e(context, R.raw.icons_outlined_play_quickly, n.b(this));
        o.f(drawableE4, "getColorDrawable(...)");
        this.f93169y = drawableE4;
        Drawable drawableE5 = gk.e(context, R.raw.icons_filled_add_emoji, n.c(this));
        o.f(drawableE5, "getColorDrawable(...)");
        this.f93170z = drawableE5;
        Drawable drawableE6 = gk.e(context, R.raw.icons_outlined_add_emoji, n.b(this));
        o.f(drawableE6, "getColorDrawable(...)");
        this.A = drawableE6;
        imageView.setImageDrawable(drawableE2);
        imageView2.setImageDrawable(drawableE4);
        imageView3.setImageDrawable(drawableE6);
        ((ImageView) viewFindViewById11).setImageDrawable(gk.e(context, R.raw.icons_outlined_previous, n.b(this)));
        ((ImageView) viewFindViewById12).setImageDrawable(gk.e(context, R.raw.icons_filled_done, n.c(this)));
        viewFindViewById5.setOnClickListener(new fv1.a(this));
        viewFindViewById6.setOnClickListener(new b(this));
        viewFindViewById7.setOnClickListener(new fv1.c(this));
        findViewById(R.id.d_x).setOnClickListener(new fv1.d(this));
        findViewById(R.id.d_w).setOnClickListener(new e(this));
        setOnClickListener(new f(this));
        editorChangeTextView.setCallback(new g(this));
        editorItemContainer.setStateChangeListener(new h(this));
        SmileyPanel smileyPanelB = y9.b(context);
        this.f93165u = smileyPanelB;
        m2.j("MicroMsg.CaptureEditorContainer", "initSmileyPanel " + smileyPanelB, null);
        int i17 = ChatFooterPanel.f179466e;
        smileyPanelB.setEntranceScene(3);
        smileyPanelB.setSearchSource(6);
        smileyPanelB.setShowSmiley(false);
        smileyPanelB.setShowClose(true);
        smileyPanelB.setVisibility(8);
        smileyPanelB.i();
        x9 x9VarD = y9.d();
        x9VarD.f383329a = new i(this);
        smileyPanelB.setCallback(x9VarD);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, y9.a(getContext()));
        layoutParams.addRule(12);
        addView(smileyPanelB, layoutParams);
        smileyPanelB.setTranslationY(layoutParams.height);
        this.D = new m(this);
    }

    public void a(boolean z16) {
        ChatFooterPanel chatFooterPanel = this.f93165u;
        float f16 = chatFooterPanel.getLayoutParams().height;
        View view = this.f93161q;
        if (z16) {
            view.setSelected(true);
            chatFooterPanel.setVisibility(0);
            chatFooterPanel.animate().translationY(0.0f).start();
        } else {
            view.setSelected(false);
            chatFooterPanel.animate().translationY(f16).withEndAction(new j(this)).start();
        }
        this.f93164t.setImageDrawable(view.isSelected() ? this.f93170z : this.A);
    }

    public void b(boolean z16, CharSequence charSequence, int i16) {
        int safeInsetTop;
        EditorChangeTextView editorChangeTextView = this.f93157m;
        if (!z16) {
            editorChangeTextView.e();
            return;
        }
        editorChangeTextView.setVisibility(0);
        EditText editText = editorChangeTextView.f93173o;
        editText.setText(charSequence);
        if (charSequence != null) {
            editText.setSelection(charSequence.length());
        }
        int[] iArr = n.f206416a;
        int iR = z.R(iArr, i16);
        if (iR == -1) {
            iR = 0;
        }
        editorChangeTextView.f93175q.setSelected(iR);
        int i17 = iArr[iR];
        editorChangeTextView.f93176r = i17;
        int i18 = n.f206417b[iR];
        editText.setTextColor(i17);
        editorChangeTextView.textChanged = false;
        if (eo.h.c(28)) {
            WindowInsets rootWindowInsets = editorChangeTextView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
            if (displayCutout == null || (safeInsetTop = displayCutout.getSafeInsetTop()) <= 0 || editorChangeTextView.getPaddingTop() == safeInsetTop) {
                return;
            }
            editorChangeTextView.setPadding(0, safeInsetTop, 0, 0);
        }
    }

    @Override // vu1.d
    /* renamed from: getItemContainer, reason: from getter */
    public EditorItemContainer getF93156i() {
        return this.f93156i;
    }

    public final c getPresenter() {
        return this.presenter;
    }

    public final long getStartTick() {
        return this.startTick;
    }

    @Override // vu1.d
    /* renamed from: getVideoPlayView, reason: from getter */
    public EmojiVideoPlayTextureView getF93155h() {
        return this.f93155h;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (windowInsets != null) {
            findViewById(R.id.dah).setPadding(0, windowInsets.getSystemWindowInsetTop(), 0, 0);
        }
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        o.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets;
    }

    public final void setPresenter(c cVar) {
        this.presenter = cVar;
    }

    public final void setReporter(EmojiCaptureReporter reporter) {
        o.g(reporter, "reporter");
        this.f93153f = reporter;
        this.f93157m.setReporter(reporter);
    }

    public final void setStartTick(long j16) {
        this.startTick = j16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f93155h;
        if (emojiVideoPlayTextureView == null) {
            return;
        }
        emojiVideoPlayTextureView.setVisibility(i16);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureEditorContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
