package com.tencent.mm.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/mm/live/view/FinderLiveFeedThreePartsRecommendWordingView;", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "getPrefix", "()Landroid/widget/TextView;", "prefix", "e", "getContent", "content", "f", "getSuffix", "suffix", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLiveFeedThreePartsRecommendWordingView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final TextView prefix;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final TextView content;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final TextView suffix;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedThreePartsRecommendWordingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final TextView getContent() {
        return this.content;
    }

    public final TextView getPrefix() {
        return this.prefix;
    }

    public final TextView getSuffix() {
        return this.suffix;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveFeedThreePartsRecommendWordingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.e4j, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.tnv);
        o.f(viewFindViewById, "findViewById(...)");
        this.prefix = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cgi);
        o.f(viewFindViewById2, "findViewById(...)");
        this.content = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tym);
        o.f(viewFindViewById3, "findViewById(...)");
        this.suffix = (TextView) viewFindViewById3;
    }
}
