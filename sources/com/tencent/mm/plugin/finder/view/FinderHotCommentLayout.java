package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u00a2\u0006\u0004\b&\u0010'B#\b\u0016\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010)\u001a\u00020(\u00a2\u0006\u0004\b&\u0010*J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002R#\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\n \u0007*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0016\u001a\n \u0007*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001b\u001a\n \u0007*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u001e\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001d\u0010\u000bR#\u0010!\u001a\n \u0007*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b \u0010\u0015\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderHotCommentLayout;", "Landroid/widget/FrameLayout;", "", "content", "Loh5/f0;", "setMargin", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "d", "Loh5/g;", "getHotCommentTagTv", "()Landroid/widget/TextView;", "hotCommentTagTv", "Lcom/tencent/mm/plugin/finder/view/HotCommentSpacingTextView;", "e", "getHotCommentContentTv", "()Lcom/tencent/mm/plugin/finder/view/HotCommentSpacingTextView;", "hotCommentContentTv", "Landroid/view/View;", "f", "getHotCommentLikeFrame", "()Landroid/view/View;", "hotCommentLikeFrame", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "g", "getHotCommentLikeCountIv", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "hotCommentLikeCountIv", "h", "getHotCommentLikeCountTv", "hotCommentLikeCountTv", "i", "getHotCommentArrowIv", "hotCommentArrowIv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHotCommentLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentTagTv;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentContentTv;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentLikeFrame;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentLikeCountIv;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentLikeCountTv;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final oh5.g hotCommentArrowIv;

    /* renamed from: m, reason: collision with root package name */
    public int f123373m;

    /* renamed from: n, reason: collision with root package name */
    public int f123374n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHotCommentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.hotCommentTagTv = oh5.h.a(new cb(this));
        this.hotCommentContentTv = oh5.h.a(new ya(this));
        this.hotCommentLikeFrame = oh5.h.a(new bb(this));
        this.hotCommentLikeCountIv = oh5.h.a(new za(this));
        this.hotCommentLikeCountTv = oh5.h.a(new ab(this));
        this.hotCommentArrowIv = oh5.h.a(new xa(this));
    }

    private final View getHotCommentArrowIv() {
        return (View) this.hotCommentArrowIv.getValue();
    }

    private final HotCommentSpacingTextView getHotCommentContentTv() {
        return (HotCommentSpacingTextView) this.hotCommentContentTv.getValue();
    }

    private final WeImageView getHotCommentLikeCountIv() {
        return (WeImageView) this.hotCommentLikeCountIv.getValue();
    }

    private final TextView getHotCommentLikeCountTv() {
        return (TextView) this.hotCommentLikeCountTv.getValue();
    }

    private final View getHotCommentLikeFrame() {
        return (View) this.hotCommentLikeFrame.getValue();
    }

    private final TextView getHotCommentTagTv() {
        return (TextView) this.hotCommentTagTv.getValue();
    }

    private final void setMargin(CharSequence charSequence) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iHeight = 0;
        LeadingMarginSpan.Standard standard = new LeadingMarginSpan.Standard(this.f123373m + getContext().getResources().getDimensionPixelSize(R.dimen.f36550dv), 0);
        SpannableString spannableString = new SpannableString(charSequence);
        if (charSequence.length() > 0) {
            spannableString.setSpan(standard, 0, 1, 17);
        }
        getHotCommentContentTv().setText(spannableString);
        if (!(is4.a.q(getContext()) == 1.0f) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) getHotCommentArrowIv().getLayoutParams()) != null) {
            int iH = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36506cn);
            marginLayoutParams2.width = iH;
            marginLayoutParams2.height = iH;
        }
        Rect rect = new Rect();
        getHotCommentTagTv().getPaint().getTextBounds(getHotCommentTagTv().getText().toString(), 0, getHotCommentTagTv().getText().length(), rect);
        int iHeight2 = rect.height();
        if (spannableString.length() > 0) {
            Layout layout = getHotCommentTagTv().getLayout();
            if (layout != null && layout.getLineCount() > 0 && layout.getLineEnd(0) > 0) {
                CharSequence charSequenceSubSequence = getHotCommentTagTv().getText().subSequence(layout.getLineStart(0), layout.getLineEnd(0));
                if (Build.VERSION.SDK_INT >= 29) {
                    getHotCommentContentTv().getPaint().getTextBounds(charSequenceSubSequence, 0, charSequenceSubSequence.length(), rect);
                } else {
                    getHotCommentContentTv().getPaint().getTextBounds(charSequenceSubSequence.toString(), 0, charSequenceSubSequence.length(), rect);
                }
            } else if (Build.VERSION.SDK_INT >= 29) {
                getHotCommentContentTv().getPaint().getTextBounds(spannableString, 0, 1, rect);
            } else {
                getHotCommentContentTv().getPaint().getTextBounds(spannableString.toString(), 0, 1, rect);
            }
            iHeight = rect.height();
        }
        float f16 = (iHeight - iHeight2) / 2.0f;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HotCommentLayout", "tag margin %f", Float.valueOf(s65.x.b(getContext(), f16)));
        if (f16 <= 0.0f || iHeight == 0 || (marginLayoutParams = (ViewGroup.MarginLayoutParams) getHotCommentTagTv().getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.topMargin = (int) f16;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.CharSequence r27, com.tencent.mm.protocal.protobuf.FinderCommentInfo r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderHotCommentLayout.a(java.lang.CharSequence, com.tencent.mm.protocal.protobuf.FinderCommentInfo):void");
    }

    public final int b(View view) {
        int measuredWidth = view.getMeasuredWidth();
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (measuredWidth > 0 || view2 == null) {
            return measuredWidth;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 0), View.MeasureSpec.makeMeasureSpec(view2.getHeight(), 1073741824));
        return new Point(view.getMeasuredWidth(), view.getMeasuredHeight()).x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHotCommentLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.hotCommentTagTv = oh5.h.a(new cb(this));
        this.hotCommentContentTv = oh5.h.a(new ya(this));
        this.hotCommentLikeFrame = oh5.h.a(new bb(this));
        this.hotCommentLikeCountIv = oh5.h.a(new za(this));
        this.hotCommentLikeCountTv = oh5.h.a(new ab(this));
        this.hotCommentArrowIv = oh5.h.a(new xa(this));
    }
}
