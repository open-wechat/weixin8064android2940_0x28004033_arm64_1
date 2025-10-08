package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.MMEditText;
import di5.p;
import eo.w;
import i24.h1;
import i24.i1;
import i24.j1;
import i24.k1;
import i24.l1;
import i24.m1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.chromium.base.BaseSwitches;
import r53.i3;
import vj.y9;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001d\u001a\u00020\b\u00a2\u0006\u0004\b\u001e\u0010\u001fB\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001e\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR6\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryMsgInputView;", "Lcom/tencent/mm/ui/widget/InputPanelFrameLayout;", "", "visible", "Loh5/f0;", "setKeyboardVisibility", "", "getContent", "", "p", "I", "getInputType", "()I", "setInputType", "(I)V", "inputType", "Lkotlin/Function2;", "", BaseSwitches.V, "Ldi5/p;", "getCommentInputCallback", "()Ldi5/p;", "setCommentInputCallback", "(Ldi5/p;)V", "commentInputCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryMsgInputView extends InputPanelFrameLayout {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f162096x = 0;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f162097f;

    /* renamed from: g, reason: collision with root package name */
    public final MMEditText f162098g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f162099h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f162100i;

    /* renamed from: m, reason: collision with root package name */
    public final View f162101m;

    /* renamed from: n, reason: collision with root package name */
    public final View f162102n;

    /* renamed from: o, reason: collision with root package name */
    public final ChatFooterPanel f162103o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int inputType;

    /* renamed from: q, reason: collision with root package name */
    public boolean f162105q;

    /* renamed from: r, reason: collision with root package name */
    public int f162106r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f162107s;

    /* renamed from: t, reason: collision with root package name */
    public final int f162108t;

    /* renamed from: u, reason: collision with root package name */
    public final int f162109u;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public p commentInputCallback;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f162111w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMsgInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.inputType = -1;
        View.inflate(context, R.layout.cwz, this);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.nko);
        o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f162097f = frameLayout;
        View viewFindViewById2 = findViewById(R.id.nkq);
        o.f(viewFindViewById2, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById2;
        this.f162098g = mMEditText;
        mMEditText.setEnableSendBtn(true);
        View viewFindViewById3 = findViewById(R.id.nkn);
        o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f162099h = imageView;
        View viewFindViewById4 = findViewById(R.id.nkv);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f162100i = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.nku);
        o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = findViewById(R.id.nkx);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f162101m = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.nkt);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f162102n = viewFindViewById7;
        this.f162108t = getResources().getColor(R.color.f36350a80);
        this.f162109u = getResources().getColor(R.color.f35373ac);
        SmileyPanel smileyPanelC = y9.c(context, true);
        this.f162103o = smileyPanelC;
        this.f162106r = d2.g(getContext());
        frameLayout.addView(smileyPanelC, new FrameLayout.LayoutParams(-1, this.f162106r));
        smileyPanelC.setPortHeightPx(this.f162106r);
        int i17 = ChatFooterPanel.f179466e;
        smileyPanelC.setEntranceScene(0);
        smileyPanelC.setSearchSource(6);
        smileyPanelC.c();
        smileyPanelC.setVisibility(0);
        smileyPanelC.setShowSend(true);
        smileyPanelC.i();
        smileyPanelC.setOnTextOperationListener(new l1(this));
        mMEditText.addTextChangedListener(new h1(this));
        viewFindViewById6.setOnClickListener(new i1(this, context));
        imageView.setOnClickListener(new j1(this, context));
        mMEditText.setOnEditorActionListener(new k1(this));
        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_sticker, -1));
        this.f162107s = false;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f162111w = new m1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setKeyboardVisibility(boolean z16) {
        Runnable runnable = this.f162111w;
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

    @Override // com.tencent.mm.ui.widget.InputPanelFrameLayout, y45.v
    public void C2(boolean z16, int i16) {
        super.C2(z16, i16);
        this.f162105q = z16;
        FrameLayout frameLayout = this.f162097f;
        if (z16) {
            this.inputType = 2;
            frameLayout.setVisibility(4);
        } else if (this.inputType == 0) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
            this.inputType = -1;
        }
        if (this.f162106r == i16 || i16 == 0) {
            return;
        }
        this.f162106r = i16;
        w.m(getContext(), i16);
        int iG = d2.g(getContext());
        ChatFooterPanel chatFooterPanel = this.f162103o;
        chatFooterPanel.setPortHeightPx(iG);
        ViewGroup.LayoutParams layoutParams = chatFooterPanel.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iG;
        }
    }

    public final void b() {
        int i16 = this.inputType;
        if (i16 == 0) {
            this.f162097f.setVisibility(8);
        } else if (i16 == 2) {
            c();
        }
        this.inputType = -1;
    }

    public final void c() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public final void d(CharSequence charSequence, String toUser, boolean z16) throws Resources.NotFoundException {
        String string;
        o.g(toUser, "toUser");
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        MMEditText mMEditText = this.f162098g;
        float textSize = mMEditText.getTextSize();
        ((e) xVar).getClass();
        mMEditText.setText(a0.j(context, charSequence, textSize));
        if (charSequence != null) {
            mMEditText.setSelection(charSequence.length());
        }
        if (z16) {
            o.f(getResources().getString(R.string.jn_), "getString(...)");
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(toUser, true);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(getResources().getString(R.string.jn9));
            sb6.append(' ');
            x xVar2 = (x) n0.c(x.class);
            Context context2 = mMEditText.getContext();
            String strL2 = d3VarN != null ? d3VarN.l2() : null;
            if (strL2 == null) {
                strL2 = "";
            }
            float textSize2 = mMEditText.getTextSize();
            ((e) xVar2).getClass();
            sb6.append((Object) a0.j(context2, strL2, textSize2));
            string = sb6.toString();
        } else {
            o.f(getResources().getString(R.string.jlr), "getString(...)");
            String string2 = getResources().getString(R.string.jlr);
            o.f(string2, "getString(...)");
            string = string2;
        }
        mMEditText.setHint(string);
    }

    public final void e(int i16, boolean z16) throws Resources.NotFoundException {
        if (z16 && i16 == 0) {
            this.f162098g.requestFocus();
            this.inputType = 2;
            this.f162099h.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_sticker, -1));
            this.f162097f.setVisibility(4);
            setKeyboardVisibility(true);
        }
        setVisibility(i16);
        if (z16) {
            return;
        }
        clearFocus();
    }

    public final p getCommentInputCallback() {
        return this.commentInputCallback;
    }

    public final CharSequence getContent() {
        Editable text = this.f162098g.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final int getInputType() {
        return this.inputType;
    }

    public final void setCommentInputCallback(p pVar) {
        this.commentInputCallback = pVar;
    }

    public final void setInputType(int i16) {
        this.inputType = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryMsgInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
