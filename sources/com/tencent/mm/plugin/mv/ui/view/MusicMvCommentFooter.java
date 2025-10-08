package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\b\u0011\u0010\u0014J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/view/MusicMvCommentFooter;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/ui/tools/w3;", "Lcom/tencent/mm/plugin/mv/ui/view/f1;", "imp", "Loh5/f0;", "setOnCommentSendImp", "", "visibility", "setVisibility", "getTrueHeight", gl.d4.COL_ID, "setEditViewBackground", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MusicMvCommentFooter extends LinearLayout implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d */
    public MMEditText f142835d;

    /* renamed from: e */
    public WeImageView f142836e;

    /* renamed from: f */
    public ChatFooterPanel f142837f;

    /* renamed from: g */
    public int f142838g;

    /* renamed from: h */
    public int f142839h;

    /* renamed from: i */
    public int f142840i;

    /* renamed from: m */
    public boolean f142841m;

    /* renamed from: n */
    public f1 f142842n;

    /* renamed from: o */
    public int f142843o;

    /* renamed from: p */
    public boolean f142844p;

    public MusicMvCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f142838g = 200;
        this.f142839h = 200;
        this.f142840i = -1;
        b();
    }

    public final void a() {
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "hideSmileyPanel", null);
        WeImageView weImageView = this.f142836e;
        if (weImageView != null) {
            weImageView.setImageResource(R.raw.icons_outlined_emoji);
        }
        WeImageView weImageView2 = this.f142836e;
        if (weImageView2 != null) {
            weImageView2.setIconColor(getContext().getResources().getColor(R.color.an));
        }
        ChatFooterPanel chatFooterPanel = this.f142837f;
        if (chatFooterPanel == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel.animate().cancel();
        ChatFooterPanel chatFooterPanel2 = this.f142837f;
        if (chatFooterPanel2 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        if (chatFooterPanel2.getVisibility() == 0) {
            ChatFooterPanel chatFooterPanel3 = this.f142837f;
            if (chatFooterPanel3 == null) {
                kotlin.jvm.internal.o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel3.h();
            ChatFooterPanel chatFooterPanel4 = this.f142837f;
            if (chatFooterPanel4 != null) {
                chatFooterPanel4.animate().alpha(0.0f).setDuration(175L).withEndAction(new g1(this)).start();
            } else {
                kotlin.jvm.internal.o.o("smileyPanel");
                throw null;
            }
        }
    }

    public final void b() {
        MMEditText mMEditText;
        Bundle inputExtras;
        MMEditText mMEditText2;
        View.inflate(getContext(), R.layout.c4p, this);
        WeImageView weImageView = (WeImageView) findViewById(R.id.c7o);
        this.f142836e = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(new i1(this));
        }
        View viewFindViewById = findViewById(R.id.c6q);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMEditText");
        MMEditText mMEditText3 = (MMEditText) viewFindViewById;
        this.f142835d = mMEditText3;
        mMEditText3.setEnableSendBtn(true);
        if (oj.w() && (mMEditText2 = this.f142835d) != null) {
            mMEditText2.setImeOptions(268435456);
        }
        MMEditText mMEditText4 = this.f142835d;
        if (mMEditText4 != null) {
            mMEditText4.setImeOptions(4);
        }
        MMEditText mMEditText5 = this.f142835d;
        if (mMEditText5 != null) {
            Integer numValueOf = Integer.valueOf(mMEditText5.getInputType() & (-65));
            kotlin.jvm.internal.o.d(numValueOf);
            mMEditText5.setInputType(numValueOf.intValue());
        }
        a45.f fVarB = a45.f.b(this.f142835d);
        fVarB.f1004f = 0;
        fVarB.f1003e = 80;
        fVarB.d(null);
        MMEditText mMEditText6 = this.f142835d;
        if (mMEditText6 != null && (inputExtras = mMEditText6.getInputExtras(true)) != null) {
            inputExtras.putBoolean("IS_CHAT_EDITOR", true);
        }
        if (Build.VERSION.SDK_INT == 28 && (mMEditText = this.f142835d) != null) {
            mMEditText.setBreakStrategy(1);
        }
        MMEditText mMEditText7 = this.f142835d;
        if (mMEditText7 != null) {
            mMEditText7.setOnEditorActionListener(new h1(this));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7o);
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(getContext());
        this.f142837f = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(0);
        ChatFooterPanel chatFooterPanel = this.f142837f;
        if (chatFooterPanel == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel.setSearchSource(4);
        ChatFooterPanel chatFooterPanel2 = this.f142837f;
        if (chatFooterPanel2 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel2.setBackgroundResource(R.drawable.lt);
        ChatFooterPanel chatFooterPanel3 = this.f142837f;
        if (chatFooterPanel3 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel3.c();
        ChatFooterPanel chatFooterPanel4 = this.f142837f;
        if (chatFooterPanel4 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel4.setShowSend(true);
        ChatFooterPanel chatFooterPanel5 = this.f142837f;
        if (chatFooterPanel5 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        chatFooterPanel5.setVisibility(4);
        int iA = com.tencent.mm.sdk.platformtools.d2.a(getContext());
        this.f142840i = iA;
        ChatFooterPanel chatFooterPanel6 = this.f142837f;
        if (chatFooterPanel6 == null) {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
        linearLayout.addView(chatFooterPanel6, -1, iA);
        ChatFooterPanel chatFooterPanel7 = this.f142837f;
        if (chatFooterPanel7 != null) {
            chatFooterPanel7.setOnTextOperationListener(new j1(this));
        } else {
            kotlin.jvm.internal.o.o("smileyPanel");
            throw null;
        }
    }

    public final int getTrueHeight() {
        return this.f142840i + is4.a.b(getContext(), 48);
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "onKeyboardHeightChanged: " + i16, null);
        if (this.f142841m) {
            boolean z17 = i16 > 0;
            if (this.f142844p == z17) {
                return;
            }
            if (this.f142843o == 0) {
                this.f142843o = i16;
            }
            if (this.f142840i != i16 && i16 != 0) {
                this.f142840i = i16;
                com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "refreshBottomPanelHeight, " + this.f142840i, null);
                if (this.f142840i > 0) {
                    eo.w.m(getContext(), this.f142840i);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.f142840i);
                    ChatFooterPanel chatFooterPanel = this.f142837f;
                    if (chatFooterPanel == null) {
                        kotlin.jvm.internal.o.o("smileyPanel");
                        throw null;
                    }
                    chatFooterPanel.setLayoutParams(layoutParams);
                }
            }
            if (z17) {
                this.f142838g = 201;
                a();
            } else {
                int i17 = this.f142839h;
                if (i17 == 200) {
                    f1 f1Var = this.f142842n;
                    if (f1Var != null) {
                        ((com.tencent.mm.plugin.mv.ui.uic.g0) f1Var).a(null, null);
                    }
                    this.f142838g = 200;
                    a();
                } else if (i17 == 202) {
                    this.f142838g = 202;
                    com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", d51.i.NAME, null);
                    WeImageView weImageView = this.f142836e;
                    if (weImageView != null) {
                        weImageView.setImageResource(R.raw.icons_outlined_keyboard);
                    }
                    WeImageView weImageView2 = this.f142836e;
                    if (weImageView2 != null) {
                        weImageView2.setIconColor(getContext().getResources().getColor(R.color.an));
                    }
                    ChatFooterPanel chatFooterPanel2 = this.f142837f;
                    if (chatFooterPanel2 == null) {
                        kotlin.jvm.internal.o.o("smileyPanel");
                        throw null;
                    }
                    chatFooterPanel2.setVisibility(0);
                    ChatFooterPanel chatFooterPanel3 = this.f142837f;
                    if (chatFooterPanel3 == null) {
                        kotlin.jvm.internal.o.o("smileyPanel");
                        throw null;
                    }
                    chatFooterPanel3.i();
                    ChatFooterPanel chatFooterPanel4 = this.f142837f;
                    if (chatFooterPanel4 == null) {
                        kotlin.jvm.internal.o.o("smileyPanel");
                        throw null;
                    }
                    chatFooterPanel4.animate().cancel();
                    ChatFooterPanel chatFooterPanel5 = this.f142837f;
                    if (chatFooterPanel5 == null) {
                        kotlin.jvm.internal.o.o("smileyPanel");
                        throw null;
                    }
                    chatFooterPanel5.animate().alpha(1.0f).setDuration(175L).start();
                }
                this.f142839h = 200;
            }
            this.f142839h = 200;
            this.f142844p = z17;
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "onWindowFocusChanged: " + z16, null);
        this.f142841m = z16;
        if (getVisibility() == 0 && z16 && this.f142838g == 201) {
            post(new k1(this));
        }
    }

    public final void setEditViewBackground(int i16) {
        MMEditText mMEditText = this.f142835d;
        if (mMEditText == null) {
            return;
        }
        mMEditText.setBackground(getContext().getDrawable(i16));
    }

    public final void setOnCommentSendImp(f1 imp) {
        kotlin.jvm.internal.o.g(imp, "imp");
        this.f142842n = imp;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        com.tencent.mm.ui.tools.z3 z3Var;
        super.setVisibility(i16);
        this.f142838g = 200;
        boolean z16 = i16 == 0;
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "setVisibility, cutEditMode:" + this.f142838g + ", isShow:" + z16, null);
        StringBuilder sb6 = new StringBuilder("showState ");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", sb6.toString(), null);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "allGone", null);
            this.f142839h = 200;
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).hideVKB();
            ChatFooterPanel chatFooterPanel = this.f142837f;
            if (chatFooterPanel == null) {
                kotlin.jvm.internal.o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel.setAlpha(0.0f);
            ChatFooterPanel chatFooterPanel2 = this.f142837f;
            if (chatFooterPanel2 == null) {
                kotlin.jvm.internal.o.o("smileyPanel");
                throw null;
            }
            chatFooterPanel2.setVisibility(4);
        }
        if (!z16) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            zl2.x0 x0Var = (zl2.x0) zVar.a((AppCompatActivity) context2).a(zl2.x0.class);
            ArrayList arrayList = x0Var.f446150e;
            kotlin.jvm.internal.m0.a(arrayList).remove(this);
            if (!arrayList.isEmpty() || (z3Var = x0Var.f446149d) == null) {
                return;
            }
            z3Var.d();
            return;
        }
        this.f142844p = false;
        this.f142841m = true;
        Context context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        zl2.x0 x0Var2 = (zl2.x0) zVar2.a((AppCompatActivity) context3).a(zl2.x0.class);
        x0Var2.f446150e.add(this);
        com.tencent.mm.ui.tools.z3 z3Var2 = x0Var2.f446149d;
        if (z3Var2 != null) {
            z3Var2.e();
        }
        MMEditText mMEditText = this.f142835d;
        if (mMEditText != null) {
            mMEditText.requestFocus();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvCommentFooter", "onlyShowVKB", null);
        this.f142839h = 201;
        Context context4 = getContext();
        kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context4).showVKB();
    }

    public MusicMvCommentFooter(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f142838g = 200;
        this.f142839h = 200;
        this.f142840i = -1;
        b();
    }
}
