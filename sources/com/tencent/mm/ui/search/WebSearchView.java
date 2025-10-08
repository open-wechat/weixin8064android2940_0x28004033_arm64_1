package com.tencent.mm.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import is4.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import q35.b0;
import q35.c0;
import q35.x;
import q35.y;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b.\u0010/B%\b\u0016\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u00100\u001a\u00020\u0003\u00a2\u0006\u0004\b.\u00101J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\"\u0010\u0016\u001a\u00020\f8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u00178\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010\u001d\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/ui/search/WebSearchView;", "Landroid/widget/LinearLayout;", "Lq35/y;", "", "visibile", "Loh5/f0;", "setCancelBtnVisible", "Lq35/x;", "searchViewListener", "setSearchViewListener", "visible", "setVisible", "Lcom/tencent/mm/ui/search/FTSEditTextView;", "getFtsEditText", "Landroid/widget/TextView;", "getCancelBtn", "d", "Lcom/tencent/mm/ui/search/FTSEditTextView;", "getMFtsEditText", "()Lcom/tencent/mm/ui/search/FTSEditTextView;", "setMFtsEditText", "(Lcom/tencent/mm/ui/search/FTSEditTextView;)V", "mFtsEditText", "Landroid/view/View;", "e", "Landroid/view/View;", "getBackBtn", "()Landroid/view/View;", "setBackBtn", "(Landroid/view/View;)V", "backBtn", "f", "Landroid/widget/TextView;", "getMCancelBtn", "()Landroid/widget/TextView;", "setMCancelBtn", "(Landroid/widget/TextView;)V", "mCancelBtn", "g", "getWebActionbarSearchviewContainer", "setWebActionbarSearchviewContainer", "webActionbarSearchviewContainer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WebSearchView extends LinearLayout implements y {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public FTSEditTextView mFtsEditText;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public View backBtn;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView mCancelBtn;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public View webActionbarSearchviewContainer;

    /* renamed from: h, reason: collision with root package name */
    public x f196639h;

    public WebSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public final void a() {
        Object systemService = getContext().getSystemService("layout_inflater");
        o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.d9i, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.f39063bc);
        o.f(viewFindViewById, "findViewById(...)");
        setBackBtn(viewFindViewById);
        x8.q(getBackBtn(), 200, 200, 200, 200);
        getBackBtn().setOnClickListener(new b0(this));
        View viewFindViewById2 = findViewById(R.id.b5i);
        o.f(viewFindViewById2, "findViewById(...)");
        setMCancelBtn((TextView) viewFindViewById2);
        getMCancelBtn().setTextSize(0, a.f(getContext(), R.dimen.f36392r) * a.m(getContext()));
        getMCancelBtn().setOnClickListener(new c0(this));
        View viewFindViewById3 = findViewById(R.id.phj);
        o.f(viewFindViewById3, "findViewById(...)");
        setWebActionbarSearchviewContainer(viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.gfl);
        o.f(viewFindViewById4, "findViewById(...)");
        setMFtsEditText((FTSEditTextView) viewFindViewById4);
        getMFtsEditText().g();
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

    public final View getWebActionbarSearchviewContainer() {
        View view = this.webActionbarSearchviewContainer;
        if (view != null) {
            return view;
        }
        o.o("webActionbarSearchviewContainer");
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

    @Override // q35.y
    public void setSearchViewListener(x searchViewListener) {
        o.g(searchViewListener, "searchViewListener");
        this.f196639h = searchViewListener;
    }

    @Override // q35.y
    public void setVisible(int i16) {
        setVisibility(i16);
    }

    public final void setWebActionbarSearchviewContainer(View view) {
        o.g(view, "<set-?>");
        this.webActionbarSearchviewContainer = view;
    }

    public WebSearchView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
