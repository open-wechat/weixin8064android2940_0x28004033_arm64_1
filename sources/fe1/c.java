package fe1;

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
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.view.SmileyPanelImpl;

/* loaded from: classes10.dex */
public final class c extends FrameLayout implements o, p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f227997d;

    /* renamed from: e, reason: collision with root package name */
    public final ChatFooterPanel f227998e;

    /* renamed from: f, reason: collision with root package name */
    public int f227999f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, boolean z16) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f227997d = new q();
        ((u0) ((a6) n0.c(a6.class))).getClass();
        SmileyPanelImpl smileyPanelImpl = new SmileyPanelImpl(context, z16);
        this.f227998e = smileyPanelImpl;
        smileyPanelImpl.setShowSmiley(true);
        smileyPanelImpl.p(false, false);
        smileyPanelImpl.o(false, false);
        smileyPanelImpl.setShowStore(false);
        smileyPanelImpl.setShowSend(false);
        smileyPanelImpl.setShowClose(false);
        smileyPanelImpl.setShowSearch(true);
        smileyPanelImpl.i();
        addView(smileyPanelImpl, new FrameLayout.LayoutParams(-1, -1));
        setClickable(true);
    }

    private final int getAppropriateHeightInPort() {
        int i16 = this.f227999f;
        return i16 > 0 ? i16 : getPanelDefaultHeightInPort();
    }

    public int getForcedPanelHeight() {
        return this.f227999f;
    }

    public int getPanelDefaultHeightInPort() {
        q qVar = this.f227997d;
        if (qVar.f228011f < 0) {
            qVar.f228011f = d2.g(a3.f181960a);
        }
        int i16 = qVar.f228011f;
        if (i16 > 0) {
            return i16;
        }
        int[] iArrA = qVar.a();
        int iMax = (Math.max(iArrA[0], iArrA[1]) / 2) - a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36415ac);
        qVar.f228011f = iMax;
        return iMax;
    }

    public int getPanelHeightInLandscape() {
        q qVar = this.f227997d;
        int[] iArrA = qVar.a();
        int i16 = qVar.f228010e;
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
        if (i16 <= 0 || this.f227999f == i16) {
            return false;
        }
        this.f227999f = i16;
        setForceHeight(i16);
        return true;
    }

    @Override // fe1.o
    public void o() {
        this.f227998e.setVisibility(0);
        setBackground(null);
    }

    @Override // fe1.o
    public void onDestroy() {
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
        this.f227998e.h();
    }

    @Override // fe1.o
    public void onResume() {
        this.f227998e.i();
    }

    @Override // fe1.o
    public void p(boolean z16) {
        this.f227998e.setShowStore(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        getHeight();
        getMeasuredHeight();
        int i16 = this.f227999f;
        return i16 > 0 && i16 == getMeasuredHeight();
    }

    @Override // fe1.o
    public void r(boolean z16) {
        this.f227998e.setShowSearch(z16);
    }

    @Override // fe1.o
    public void s(boolean z16) {
        ChatFooterPanel chatFooterPanel = this.f227998e;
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

    @Override // fe1.p
    public void setForceHeight(int i16) {
        this.f227997d.f228010e = i16;
    }

    @Override // fe1.o
    public void setOnEmoticonOperationListener(t tVar) {
        this.f227998e.setCallback(new a(tVar));
    }

    @Override // fe1.o
    public void setOnTextOperationListener(u uVar) {
        this.f227998e.setOnTextOperationListener(uVar == null ? null : new b(uVar));
    }

    @Override // fe1.o
    public boolean t() {
        return isInLayout();
    }
}
