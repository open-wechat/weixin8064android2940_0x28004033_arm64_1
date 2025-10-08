package d51;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.a6;
import com.tencent.mm.feature.emoji.u0;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.view.SmileyPanelImpl;
import fe1.o;
import fe1.t;
import fe1.u;

/* loaded from: classes10.dex */
public final class b extends FrameLayout implements o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f208177d;

    /* renamed from: e, reason: collision with root package name */
    public final ChatFooterPanel f208178e;

    /* renamed from: f, reason: collision with root package name */
    public int f208179f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, boolean z16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f208177d = new c();
        ((u0) ((a6) n0.c(a6.class))).getClass();
        SmileyPanelImpl smileyPanelImpl = new SmileyPanelImpl(context, z16);
        this.f208178e = smileyPanelImpl;
        int i16 = ChatFooterPanel.f179466e;
        smileyPanelImpl.setEntranceScene(112);
        smileyPanelImpl.setShowSmiley(true);
        smileyPanelImpl.setShowSend(true);
        smileyPanelImpl.p(false, false);
        smileyPanelImpl.o(false, false);
        smileyPanelImpl.setShowStore(false);
        smileyPanelImpl.setShowClose(false);
        smileyPanelImpl.setShowSearch(false);
        smileyPanelImpl.setShowGame(false);
        smileyPanelImpl.i();
        smileyPanelImpl.k();
        smileyPanelImpl.j();
        addView(smileyPanelImpl, new FrameLayout.LayoutParams(-1, -1));
        setClickable(true);
    }

    private final int getAppropriateHeightInPort() {
        int i16 = this.f208179f;
        return i16 > 0 ? i16 : getPanelDefaultHeightInPort();
    }

    public int getForcedPanelHeight() {
        return this.f208179f;
    }

    public final ChatFooterPanel getMSmileyPanel() {
        return this.f208178e;
    }

    public int getPanelDefaultHeightInPort() {
        c cVar = this.f208177d;
        if (cVar.f208182c < 0) {
            cVar.f208182c = d2.g(a3.f181960a);
        }
        int i16 = cVar.f208182c;
        if (i16 > 0) {
            return i16;
        }
        int[] iArrA = cVar.a();
        int iMax = (Math.max(iArrA[0], iArrA[1]) / 2) - a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36415ac);
        cVar.f208182c = iMax;
        return iMax;
    }

    public int getPanelHeightInLandscape() {
        c cVar = this.f208177d;
        int[] iArrA = cVar.a();
        int i16 = cVar.f208181b;
        return (i16 <= 0 || i16 >= iArrA[1]) ? (Math.min(iArrA[0], iArrA[1]) / 2) - a3.f181964e.getDimensionPixelSize(R.dimen.f36415ac) : i16;
    }

    @Override // fe1.o
    public View getPanelView() {
        return this;
    }

    @Override // fe1.o
    public boolean l() {
        return true;
    }

    @Override // fe1.o
    public boolean n(int i16) {
        if (i16 <= 0 || this.f208179f == i16) {
            return false;
        }
        this.f208179f = i16;
        return true;
    }

    @Override // fe1.o
    public void o() {
        this.f208178e.setVisibility(0);
        setBackground(null);
    }

    @Override // fe1.o
    public void onDestroy() {
        removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        if (isShown()) {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(!d2.j(getContext()) ? getPanelHeightInLandscape() : getAppropriateHeightInPort(), 1073741824));
        } else {
            super.onMeasure(i16, View.MeasureSpec.makeMeasureSpec(0, Integer.MIN_VALUE));
        }
    }

    @Override // fe1.o
    public void onPause() {
        this.f208178e.h();
    }

    @Override // fe1.o
    public void onResume() {
        this.f208178e.i();
    }

    @Override // fe1.o
    public void p(boolean z16) {
        this.f208178e.setShowStore(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        getHeight();
        getMeasuredHeight();
        int i16 = this.f208179f;
        return i16 > 0 && i16 == getMeasuredHeight();
    }

    @Override // fe1.o
    public void r(boolean z16) {
        this.f208178e.setShowSearch(z16);
    }

    @Override // fe1.o
    public void s(boolean z16) {
        ChatFooterPanel chatFooterPanel = this.f208178e;
        chatFooterPanel.setVisibility(4);
        if (z16) {
            setBackground(null);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = chatFooterPanel.getContext().obtainStyledAttributes(new int[]{R.attr.f35085ek});
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            setBackground(drawable);
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    public final void setFinishButtonText(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f208178e.setFinishButtonTitle(text);
    }

    public void setForceHeight(int i16) {
        this.f208177d.f208181b = i16;
    }

    @Override // fe1.o
    public void setOnEmoticonOperationListener(t tVar) {
    }

    @Override // fe1.o
    public void setOnTextOperationListener(u uVar) {
    }

    @Override // fe1.o
    public boolean t() {
        return isInLayout();
    }

    public final void setOnTextOperationListener(k0 k0Var) {
        this.f208178e.setOnTextOperationListener(k0Var == null ? null : new a(k0Var));
    }
}
