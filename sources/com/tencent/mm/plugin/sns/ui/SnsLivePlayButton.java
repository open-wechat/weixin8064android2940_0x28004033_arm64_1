package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsLivePlayButton;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SnsLivePlayButton extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public long f157487d;

    /* renamed from: e, reason: collision with root package name */
    public final long f157488e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnsLivePlayButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsLivePlayButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.ece, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.f40193si0);
        textView.setTextSize(12 * Math.min(1.125f, is4.a.q(textView.getContext())));
        com.tencent.mm.ui.ok.i(textView.getPaint());
        int iA = zs.a(1);
        Double dValueOf = Double.valueOf(0.75d);
        setPadding(iA, zs.a(dValueOf), zs.a(1), zs.a(dValueOf));
        this.f157488e = 100L;
    }
}
