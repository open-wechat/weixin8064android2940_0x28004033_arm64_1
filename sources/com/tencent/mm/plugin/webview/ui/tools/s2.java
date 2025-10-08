package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t2 f176684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t2 t2Var) {
        super(1);
        this.f176684d = t2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.a_f);
        TextView textView2 = (TextView) it.findViewById(R.id.a9v);
        ImageView imageView = (ImageView) it.findViewById(R.id.a_i);
        String text = textView.getVisibility() == 0 ? textView.getText() : "";
        String text2 = textView2.getVisibility() == 0 ? textView2.getText() : "";
        String string = imageView.getVisibility() == 0 ? this.f176684d.getContext().getResources().getString(R.string.igy) : "";
        kotlin.jvm.internal.o.d(string);
        return ((Object) text) + '\uff0c' + ((Object) text2) + '\uff0c' + string;
    }
}
