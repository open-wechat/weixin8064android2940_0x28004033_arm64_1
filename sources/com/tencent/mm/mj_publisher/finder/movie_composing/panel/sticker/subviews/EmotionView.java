package com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.nk;
import di5.l;
import g4.e1;
import g4.o1;
import g4.v2;
import is4.a;
import java.util.WeakHashMap;
import js4.m;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.n;
import vj.x9;
import x3.d;
import xp0.b;
import xp0.c;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0012\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/panel/sticker/subviews/EmotionView;", "Landroid/widget/FrameLayout;", "Lkotlin/Function1;", "Lcom/tencent/mm/api/IEmojiInfo;", "Loh5/f0;", "selectedCallback", "setEmotionTabData", "Lcom/tencent/mm/api/SmileyPanel;", "d", "Loh5/g;", "getSmileyPanel", "()Lcom/tencent/mm/api/SmileyPanel;", "smileyPanel", "Lvj/x9;", "kotlin.jvm.PlatformType", "e", "getCallbackWrapper", "()Lvj/x9;", "callbackWrapper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class EmotionView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final g smileyPanel;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g callbackWrapper;

    /* renamed from: f, reason: collision with root package name */
    public l f65227f;

    /* renamed from: g, reason: collision with root package name */
    public final b f65228g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmotionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        o.g(context, "context");
    }

    private final x9 getCallbackWrapper() {
        return (x9) ((n) this.callbackWrapper).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmileyPanel getSmileyPanel() {
        Object value = ((n) this.smileyPanel).getValue();
        o.f(value, "getValue(...)");
        return (SmileyPanel) value;
    }

    public final void b() {
        getSmileyPanel().a();
    }

    public final void c(SmileyPanel smileyPanel) {
        smileyPanel.setBackgroundColor(a.d(getContext(), R.color.a9e));
        int i16 = ChatFooterPanel.f179466e;
        smileyPanel.setEntranceScene(3);
        smileyPanel.setSearchSource(6);
        smileyPanel.setShowSmiley(false);
        smileyPanel.setShowClose(false);
        smileyPanel.setTabBackgroundResource(R.drawable.u_);
        smileyPanel.setEmojiPanelBackground(R.drawable.u_);
        smileyPanel.i();
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(this);
        d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        Integer numValueOf = Integer.valueOf(dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(getContext()));
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : m.a(getContext()).getDimensionPixelSize(R.dimen.ajd);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i17 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i18 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        layoutParams.setMargins(i17, i18, marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0, iIntValue);
        addView(smileyPanel, layoutParams);
        getCallbackWrapper().f383329a = this.f65228g;
        smileyPanel.setCallback(getCallbackWrapper());
    }

    public final void setEmotionTabData(l selectedCallback) {
        o.g(selectedCallback, "selectedCallback");
        this.f65227f = selectedCallback;
    }

    public /* synthetic */ EmotionView(Context context, AttributeSet attributeSet, int i16, int i17, i iVar) {
        this(context, (i17 & 2) != 0 ? null : attributeSet, (i17 & 4) != 0 ? 0 : i16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmotionView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.smileyPanel = h.a(new c(context));
        this.callbackWrapper = h.a(xp0.a.f425776d);
        this.f65228g = new b(this);
        try {
            Result.Companion companion = Result.INSTANCE;
            c(getSmileyPanel());
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
