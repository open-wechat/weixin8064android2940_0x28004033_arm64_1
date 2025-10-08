package com.tencent.mm.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q35.a0;
import q35.x;
import q35.y;
import q35.z;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\b\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\b8\u00109B%\b\u0016\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\u0006\u0010:\u001a\u00020\u0003\u00a2\u0006\u0004\b8\u0010;J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\r8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020\u00018\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102\u00a8\u0006<"}, d2 = {"Lcom/tencent/mm/ui/search/WeAppWebSearchView;", "Landroid/widget/LinearLayout;", "Lq35/y;", "", "visible", "Loh5/f0;", "setCancelBtnVisible", "Lq35/x;", "searchViewListener", "setSearchViewListener", "setVisible", "Lcom/tencent/mm/ui/search/FTSEditTextView;", "getFtsEditText", "Landroid/widget/TextView;", "getCancelBtn", "d", "Lcom/tencent/mm/ui/search/FTSEditTextView;", "getMFtsEditText", "()Lcom/tencent/mm/ui/search/FTSEditTextView;", "setMFtsEditText", "(Lcom/tencent/mm/ui/search/FTSEditTextView;)V", "mFtsEditText", "Landroid/view/View;", "e", "Landroid/view/View;", "getBackBtn", "()Landroid/view/View;", "setBackBtn", "(Landroid/view/View;)V", "backBtn", "f", "Landroid/widget/TextView;", "getMCancelBtn", "()Landroid/widget/TextView;", "setMCancelBtn", "(Landroid/widget/TextView;)V", "mCancelBtn", "g", "Landroid/widget/LinearLayout;", "getSearchContainer", "()Landroid/widget/LinearLayout;", "setSearchContainer", "(Landroid/widget/LinearLayout;)V", "searchContainer", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "h", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getSearchIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "setSearchIcon", "(Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "searchIcon", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WeAppWebSearchView extends LinearLayout implements y {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public FTSEditTextView mFtsEditText;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View backBtn;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView mCancelBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public LinearLayout searchContainer;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public WeImageView searchIcon;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f196633i;

    /* renamed from: m, reason: collision with root package name */
    public x f196634m;

    public WeAppWebSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        Object systemService = getContext().getSystemService("layout_inflater");
        o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        boolean z16 = this.f196633i;
        layoutInflater.inflate(z16 ? R.layout.bbq : R.layout.bbp, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.mdr);
        o.f(viewFindViewById, "findViewById(...)");
        setSearchContainer((LinearLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.b5i);
        o.f(viewFindViewById2, "findViewById(...)");
        setMCancelBtn((TextView) viewFindViewById2);
        getMCancelBtn().setTextSize(0, a.f(getContext(), R.dimen.f36392r) * a.m(getContext()));
        getMCancelBtn().setOnClickListener(new z(this));
        View viewFindViewById3 = findViewById(R.id.gfl);
        o.f(viewFindViewById3, "findViewById(...)");
        setMFtsEditText((FTSEditTextView) viewFindViewById3);
        getFtsEditText().g();
        if (z16) {
            getFtsEditText().getTagPanel().setBackground(null);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f41563qt2);
            if (linearLayout != null) {
                linearLayout.setBackground(null);
            }
            View viewFindViewById4 = findViewById(R.id.f41564qt3);
            o.f(viewFindViewById4, "findViewById(...)");
            ((RelativeLayout) viewFindViewById4).setBackground(null);
        }
        getMFtsEditText().setSearchIconGone(8);
        View viewFindViewById5 = findViewById(R.id.meb);
        o.f(viewFindViewById5, "findViewById(...)");
        setSearchIcon((WeImageView) viewFindViewById5);
        getSearchIcon().setVisibility(0);
        getSearchIcon().setOnClickListener(new a0(this));
    }

    public final View getBackBtn() {
        View view = this.backBtn;
        if (view != null) {
            return view;
        }
        o.o("backBtn");
        throw null;
    }

    @Override // q35.y
    public TextView getCancelBtn() {
        return getMCancelBtn();
    }

    @Override // q35.y
    public FTSEditTextView getFtsEditText() {
        return getMFtsEditText();
    }

    public final TextView getMCancelBtn() {
        TextView textView = this.mCancelBtn;
        if (textView != null) {
            return textView;
        }
        o.o("mCancelBtn");
        throw null;
    }

    public final FTSEditTextView getMFtsEditText() {
        FTSEditTextView fTSEditTextView = this.mFtsEditText;
        if (fTSEditTextView != null) {
            return fTSEditTextView;
        }
        o.o("mFtsEditText");
        throw null;
    }

    public final LinearLayout getSearchContainer() {
        LinearLayout linearLayout = this.searchContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        o.o("searchContainer");
        throw null;
    }

    public final WeImageView getSearchIcon() {
        WeImageView weImageView = this.searchIcon;
        if (weImageView != null) {
            return weImageView;
        }
        o.o("searchIcon");
        throw null;
    }

    public final void setBackBtn(View view) {
        o.g(view, "<set-?>");
        this.backBtn = view;
    }

    @Override // q35.y
    public void setCancelBtnVisible(int i16) {
        if (getMCancelBtn() != null) {
            getMCancelBtn().setVisibility(i16);
        }
    }

    public final void setMCancelBtn(TextView textView) {
        o.g(textView, "<set-?>");
        this.mCancelBtn = textView;
    }

    public final void setMFtsEditText(FTSEditTextView fTSEditTextView) {
        o.g(fTSEditTextView, "<set-?>");
        this.mFtsEditText = fTSEditTextView;
    }

    public final void setSearchContainer(LinearLayout linearLayout) {
        o.g(linearLayout, "<set-?>");
        this.searchContainer = linearLayout;
    }

    public final void setSearchIcon(WeImageView weImageView) {
        o.g(weImageView, "<set-?>");
        this.searchIcon = weImageView;
    }

    @Override // q35.y
    public void setSearchViewListener(x searchViewListener) {
        o.g(searchViewListener, "searchViewListener");
        this.f196634m = searchViewListener;
    }

    @Override // q35.y
    public void setVisible(int i16) {
        setVisibility(i16);
    }

    public WeAppWebSearchView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }

    public WeAppWebSearchView(Context context, boolean z16) {
        super(context);
        this.f196633i = z16;
        a();
    }
}
