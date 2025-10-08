package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyExclusiveSelectView;", "Landroid/widget/LinearLayout;", "Lcom/tencent/mm/plugin/luckymoney/ui/a6;", "", "getInputViewId", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class LuckyMoneyExclusiveSelectView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f137425d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f137426e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageView f137427f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyMoneyExclusiveSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attributeSet, "attributeSet");
        View viewInflate = View.inflate(context, R.layout.bud, this);
        View viewFindViewById = viewInflate.findViewById(R.id.j1i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f137425d = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.j1h);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f137426e = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.j1e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f137427f = (WeImageView) viewFindViewById3;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
        TextView textView = this.f137426e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
        WeImageView weImageView = this.f137427f;
        if (weImageView != null) {
            weImageView.setIconColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
        } else {
            kotlin.jvm.internal.o.o("arrowIv");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
        TextView textView = this.f137426e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView.setTextColor(getResources().getColor(R.color.a0c));
        WeImageView weImageView = this.f137427f;
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.FG_0));
        } else {
            kotlin.jvm.internal.o.o("arrowIv");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        if (i16 != 3 && i16 != 4) {
            return "";
        }
        Context context = getContext();
        Object[] objArr = new Object[1];
        TextView textView = this.f137426e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        objArr[0] = textView.getText();
        String string = context.getString(R.string.f48270gn3, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        TextView textView = this.f137425d;
        if (textView != null) {
            return !com.tencent.mm.sdk.platformtools.x8.J0(textView.getText()) ? 0 : 4;
        }
        kotlin.jvm.internal.o.o("usernameTv");
        throw null;
    }

    public int getInputViewId() {
        return 0;
    }
}
