package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.pluginsdk.ui.chat.d7;
import com.tencent.mm.pluginsdk.ui.chat.n7;
import com.tencent.mm.pluginsdk.ui.chat.u5;

/* loaded from: classes7.dex */
public abstract class ChatFooterPanel extends LinearLayout {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f179466e = 0;

    /* renamed from: d, reason: collision with root package name */
    public l0 f179467d;

    public static abstract class RecommendView extends LinearLayout {
        public RecommendView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public abstract void setProductID(String str);

        public RecommendView(Context context, AttributeSet attributeSet, int i16) {
            super(context, attributeSet, i16);
        }
    }

    public ChatFooterPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a() {
    }

    public abstract void b();

    public abstract void c();

    public abstract void d(boolean z16);

    public abstract void e(boolean z16, boolean z17);

    public void f(boolean z16) {
    }

    public void g(int i16, boolean z16) {
    }

    public n1 getPanelSlideIndicator() {
        return null;
    }

    public abstract void h();

    public abstract void i();

    public abstract void j();

    public void k() {
    }

    public abstract void l();

    public void m() {
    }

    public abstract void n();

    public abstract void o(boolean z16, boolean z17);

    public abstract void p(boolean z16, boolean z17);

    public abstract void q(Context context, int i16, Runnable runnable);

    public void setCallback(u5 u5Var) {
    }

    public abstract void setDefaultEmojiByDetail(String str);

    public abstract void setEmojiPanelBackground(int i16);

    public abstract void setEntranceScene(int i16);

    public abstract void setExpandedForReport(boolean z16);

    public abstract void setFinishButtonTitle(String str);

    public void setFooterType(int i16) {
    }

    public abstract void setHBScene(int i16);

    public abstract void setHideSearchJumpMoreEntrance(boolean z16);

    public abstract void setInitSelectTab(String str);

    public void setOnEmojiSelectTabChangeListener(j0 j0Var) {
    }

    public void setOnTextOperationListener(k0 k0Var) {
    }

    public void setPanelBackgroundColor(int i16) {
    }

    public void setPanelForeground(Drawable drawable) {
    }

    @Deprecated
    public abstract void setPortHeightPx(int i16);

    public abstract void setSearchDialogForceDarkMode(boolean z16);

    public abstract void setSearchIncludeCustom(boolean z16);

    public abstract void setSearchSource(int i16);

    public abstract void setSendButtonEnable(boolean z16);

    public abstract void setShowClose(boolean z16);

    public void setShowGame(boolean z16) {
    }

    public abstract void setShowSearch(boolean z16);

    public abstract void setShowSend(boolean z16);

    public abstract void setShowSmiley(boolean z16);

    public abstract void setShowStore(boolean z16);

    public void setSmileyPanelExpandable(boolean z16) {
    }

    public void setSmileyPanelExpandableOnSimpleMode(boolean z16) {
    }

    public void setTabBackgroundColor(int i16) {
    }

    public abstract void setTabBackgroundResource(int i16);

    public abstract void setTalkerName(String str);

    public abstract void setToSendText(String str);

    @Override // android.view.View
    public void setVisibility(int i16) {
        l0 l0Var;
        int visibility = getVisibility();
        super.setVisibility(i16);
        if (visibility == i16 || (l0Var = this.f179467d) == null) {
            return;
        }
        n7 n7Var = ((d7) l0Var).f179973a;
        if (n7Var.n()) {
            n7Var.u();
        }
    }

    public void setVisibleChangeListener(l0 l0Var) {
        this.f179467d = l0Var;
    }
}
