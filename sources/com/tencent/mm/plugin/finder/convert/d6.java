package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.List;

/* loaded from: classes2.dex */
public class d6 extends c75.r {

    /* renamed from: e */
    public final CommentDrawerContract.NPresenter f97598e;

    public d6(CommentDrawerContract.NPresenter presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f97598e = presenter;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c7y;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.a1 item = (sf2.a1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.sa5);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = textView.getText();
        SpannableString spannableString = new SpannableString(text);
        String string = text.toString();
        Context context = holder.f20431e;
        spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(string, context.getResources().getColor(R.color.LinkFinder_100), context.getResources().getColor(R.color.a9e), false, false, new c6(holder, this), 24, null), 10, text.length(), 17);
        textView.setText(spannableString);
    }
}
