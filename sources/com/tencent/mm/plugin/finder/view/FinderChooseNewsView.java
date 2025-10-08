package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0011\u0010\u0015R\u001b\u0010\u0007\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderChooseNewsView;", "Landroid/widget/RelativeLayout;", "Landroid/widget/CheckBox;", "e", "Loh5/g;", "getCheckBox", "()Landroid/widget/CheckBox;", "checkBox", "Landroid/widget/TextView;", "f", "getDescText", "()Landroid/widget/TextView;", "descText", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderChooseNewsView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final y32.x f123099d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g checkBox;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g descText;

    public FinderChooseNewsView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f123099d = y32.x.a(LayoutInflater.from(getContext()), this, true);
        this.checkBox = oh5.h.a(new z2(this));
        this.descText = oh5.h.a(new a3(this));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        SpannableString spannableString = new SpannableString(getContext().getResources().getString(R.string.f47926f43));
        Drawable drawableE = com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_outlined_like, is4.a.d(getContext(), R.color.FG_2));
        Drawable drawableE2 = com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_outlined_fire, is4.a.d(getContext(), R.color.FG_2));
        drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawableE2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        y45.n nVar = new y45.n(drawableE, 1);
        y45.n nVar2 = new y45.n(drawableE2, 1);
        int iH = wk5.n0.H(spannableString, '\u2005', 0, false, 6, null);
        int iH2 = wk5.n0.H(spannableString, '\u2006', 0, false, 6, null);
        spannableString.setSpan(nVar, iH, iH + 1, 34);
        spannableString.setSpan(nVar2, iH2, iH2 + 1, 34);
        getDescText().setText(spannableString);
    }

    private final CheckBox getCheckBox() {
        return (CheckBox) this.checkBox.getValue();
    }

    private final TextView getDescText() {
        return (TextView) this.descText.getValue();
    }

    public final boolean a() {
        return getCheckBox().isChecked();
    }

    public FinderChooseNewsView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f123099d = y32.x.a(LayoutInflater.from(getContext()), this, true);
        this.checkBox = oh5.h.a(new z2(this));
        this.descText = oh5.h.a(new a3(this));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        SpannableString spannableString = new SpannableString(getContext().getResources().getString(R.string.f47926f43));
        Drawable drawableE = com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_outlined_like, is4.a.d(getContext(), R.color.FG_2));
        Drawable drawableE2 = com.tencent.mm.ui.gk.e(getContext(), R.raw.icons_outlined_fire, is4.a.d(getContext(), R.color.FG_2));
        drawableE.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        drawableE2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        y45.n nVar = new y45.n(drawableE, 1);
        y45.n nVar2 = new y45.n(drawableE2, 1);
        int iH = wk5.n0.H(spannableString, '\u2005', 0, false, 6, null);
        int iH2 = wk5.n0.H(spannableString, '\u2006', 0, false, 6, null);
        spannableString.setSpan(nVar, iH, iH + 1, 34);
        spannableString.setSpan(nVar2, iH2, iH2 + 1, 34);
        getDescText().setText(spannableString);
    }
}
