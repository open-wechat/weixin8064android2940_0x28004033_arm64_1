package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import wq4.xd0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsEcsShareTailView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsEcsShareTailView extends LinearLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f157391f = 0;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f157392d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f157393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsEcsShareTailView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45506ec5, (ViewGroup) this, true);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        View viewFindViewById = linearLayout.findViewById(R.id.tz9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f157392d = (TextView) viewFindViewById;
        View viewFindViewById2 = linearLayout.findViewById(R.id.tz8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f157393e = (WeImageView) viewFindViewById2;
    }

    public final void a(xd0 shareInfo, boolean z16, String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("bindEcsShareInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
        kotlin.jvm.internal.o.g(shareInfo, "shareInfo");
        String string = getContext().getResources().getString(R.string.o99);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsEcsShareTailView", "bindEcsShareInfo title:" + shareInfo.f414219e, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(shareInfo.f414219e)) {
            string = string + "\u2006\u00b7\u2006" + shareInfo.f414219e;
        }
        TextView textView = this.f157392d;
        textView.setText(string);
        int color = z16 ? getContext().getResources().getColor(R.color.Link_100) : getContext().getResources().getColor(R.color.f35361a84);
        textView.setTextColor(color);
        this.f157393e.setIconColor(color);
        setOnClickListener(z16 ? new ig(this, shareInfo, str, j16) : null);
        if (z16) {
            ah0.v.J(null, new jg(this, shareInfo, str, j16));
        }
        SnsMethodCalculate.markEndTimeMs("bindEcsShareInfo", "com.tencent.mm.plugin.sns.ui.SnsEcsShareTailView");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsEcsShareTailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsEcsShareTailView(Context context) {
        this(context, null);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
