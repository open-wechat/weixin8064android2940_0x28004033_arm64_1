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
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.InputPanelFrameLayout;
import com.tencent.mm.ui.widget.MMEditText;
import di5.p;
import e24.j;
import g24.q;
import i24.a0;
import i24.b0;
import i24.c0;
import i24.d0;
import i24.e0;
import i24.f0;
import i24.g0;
import i24.i0;
import i24.z;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import vj.y9;
import w90.e;
import x90.x;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\b\u001f\u0010 B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001f\u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bR6\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R6\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryCommentInputView;", "Lcom/tencent/mm/ui/widget/InputPanelFrameLayout;", "", "visible", "Loh5/f0;", "setKeyboardVisibility", "", "getContent", "Le24/j;", "storyInfo", "setHostStory", "Lkotlin/Function2;", "", "z", "Ldi5/p;", "getCommentInputCallback", "()Ldi5/p;", "setCommentInputCallback", "(Ldi5/p;)V", "commentInputCallback", "Lx14/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getCommentReplyCallback", "setCommentReplyCallback", "commentReplyCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryCommentInputView extends InputPanelFrameLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public p commentReplyCallback;
    public final Runnable B;

    /* renamed from: f, reason: collision with root package name */
    public final FrameLayout f162048f;

    /* renamed from: g, reason: collision with root package name */
    public final MMEditText f162049g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f162050h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f162051i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f162052m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f162053n;

    /* renamed from: o, reason: collision with root package name */
    public final RecyclerView f162054o;

    /* renamed from: p, reason: collision with root package name */
    public final q f162055p;

    /* renamed from: q, reason: collision with root package name */
    public final View f162056q;

    /* renamed from: r, reason: collision with root package name */
    public final View f162057r;

    /* renamed from: s, reason: collision with root package name */
    public final ChatFooterPanel f162058s;

    /* renamed from: t, reason: collision with root package name */
    public int f162059t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f162060u;

    /* renamed from: v, reason: collision with root package name */
    public int f162061v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f162062w;

    /* renamed from: x, reason: collision with root package name */
    public final int f162063x;

    /* renamed from: y, reason: collision with root package name */
    public final int f162064y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public p commentInputCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryCommentInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.cw_, this);
        setClickable(true);
        View viewFindViewById = findViewById(R.id.nko);
        o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f162048f = frameLayout;
        View viewFindViewById2 = findViewById(R.id.nkq);
        o.f(viewFindViewById2, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById2;
        this.f162049g = mMEditText;
        mMEditText.setEnableSendBtn(true);
        View viewFindViewById3 = findViewById(R.id.nkn);
        o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f162050h = imageView;
        View viewFindViewById4 = findViewById(R.id.nkr);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.nky);
        o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f162051i = textView;
        View viewFindViewById6 = findViewById(R.id.nkv);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f162052m = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.nku);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f162053n = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.nkw);
        o.f(viewFindViewById8, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById8;
        this.f162054o = recyclerView;
        View viewFindViewById9 = findViewById(R.id.nkx);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f162056q = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.nkt);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f162057r = viewFindViewById10;
        q qVar = new q();
        this.f162055p = qVar;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(qVar);
        recyclerView.setVisibility(8);
        recyclerView.setFocusable(false);
        qVar.f235277g = new z(this);
        qVar.f235276f = new a0(this, context);
        this.f162063x = getResources().getColor(R.color.f36350a80);
        this.f162064y = getResources().getColor(R.color.f35373ac);
        ((w) ((rt.z) n0.c(rt.z.class))).ga((ImageView) viewFindViewById4, v14.w.f377876t.e());
        SmileyPanel smileyPanelC = y9.c(context, true);
        this.f162058s = smileyPanelC;
        this.f162061v = d2.g(getContext());
        frameLayout.addView(smileyPanelC, new FrameLayout.LayoutParams(-1, this.f162061v));
        smileyPanelC.setPortHeightPx(this.f162061v);
        int i17 = ChatFooterPanel.f179466e;
        smileyPanelC.setEntranceScene(0);
        smileyPanelC.setSearchSource(6);
        smileyPanelC.c();
        smileyPanelC.setVisibility(0);
        smileyPanelC.setShowSend(true);
        smileyPanelC.i();
        smileyPanelC.setOnTextOperationListener(new g0(this));
        mMEditText.addTextChangedListener(new b0(this));
        viewFindViewById9.setOnClickListener(new c0(this, context));
        imageView.setOnClickListener(new d0(this, context));
        mMEditText.setOnEditorActionListener(new e0(this));
        setOnClickListener(new f0(this));
        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_sticker, -1));
        frameLayout.setVisibility(0);
        this.f162062w = false;
        x xVar = (x) n0.c(x.class);
        Object objL = j1.u().d().l(4, null);
        o.e(objL, "null cannot be cast to non-null type kotlin.String");
        float textSize = textView.getTextSize();
        ((e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, (String) objL, textSize));
        this.f162059t = 2;
        this.B = new i0(this);
    }

    public static final void a(StoryCommentInputView storyCommentInputView) {
        InputMethodManager inputMethodManager = (InputMethodManager) storyCommentInputView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(storyCommentInputView.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setKeyboardVisibility(boolean z16) {
        Runnable runnable = this.B;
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
        this.f162060u = z16;
        FrameLayout frameLayout = this.f162048f;
        if (z16) {
            this.f162059t = 2;
            frameLayout.setVisibility(4);
        } else if (this.f162059t == 0) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
            this.f162059t = -1;
        }
        if (this.f162061v == i16 || i16 == 0) {
            return;
        }
        this.f162061v = i16;
        eo.w.m(getContext(), i16);
        int iG = d2.g(getContext());
        ChatFooterPanel chatFooterPanel = this.f162058s;
        chatFooterPanel.setPortHeightPx(iG);
        ViewGroup.LayoutParams layoutParams = chatFooterPanel.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iG;
        }
    }

    public final void c(CharSequence charSequence, String toUser, boolean z16) throws Resources.NotFoundException {
        String string;
        String string2;
        CharSequence charSequenceJ;
        o.g(toUser, "toUser");
        x xVar = (x) n0.c(x.class);
        Context context = getContext();
        MMEditText mMEditText = this.f162049g;
        float textSize = mMEditText.getTextSize();
        ((e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, charSequence, textSize));
        if (charSequence != null) {
            mMEditText.setSelection(charSequence.length());
        }
        TextView textView = this.f162051i;
        if (z16) {
            string = getResources().getString(R.string.jn_);
            o.f(string, "getString(...)");
            string2 = getResources().getString(R.string.jn9);
            o.f(string2, "getString(...)");
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(getResources().getString(R.string.jn9));
            sb6.append(' ');
            x xVar2 = (x) n0.c(x.class);
            Context context2 = textView.getContext();
            String strL2 = d3VarN != null ? d3VarN.l2() : null;
            if (strL2 == null) {
                strL2 = "";
            }
            float textSize2 = textView.getTextSize();
            ((e) xVar2).getClass();
            sb6.append((Object) com.tencent.mm.pluginsdk.ui.span.a0.j(context2, strL2, textSize2));
            charSequenceJ = sb6.toString();
        } else {
            string = getResources().getString(R.string.jlr);
            o.f(string, "getString(...)");
            string2 = getResources().getString(R.string.jlq);
            o.f(string2, "getString(...)");
            x xVar3 = (x) n0.c(x.class);
            Context context3 = getContext();
            Object objL = j1.u().d().l(4, null);
            o.e(objL, "null cannot be cast to non-null type kotlin.String");
            float textSize3 = textView.getTextSize();
            ((e) xVar3).getClass();
            charSequenceJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context3, (String) objL, textSize3);
            o.f(charSequenceJ, "spanForSmiley(...)");
        }
        mMEditText.setHint(string2);
        this.f162053n.setText(string);
        textView.setText(charSequenceJ);
    }

    public final p getCommentInputCallback() {
        return this.commentInputCallback;
    }

    public final p getCommentReplyCallback() {
        return this.commentReplyCallback;
    }

    public final CharSequence getContent() {
        Editable text = this.f162049g.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final void setCommentInputCallback(p pVar) {
        this.commentInputCallback = pVar;
    }

    public final void setCommentReplyCallback(p pVar) {
        this.commentReplyCallback = pVar;
    }

    public final void setHostStory(j jVar) {
        this.f162055p.f235275e = jVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryCommentInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
