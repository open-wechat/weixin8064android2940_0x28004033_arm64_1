package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class m0 implements c {

    /* renamed from: a */
    public final /* synthetic */ n0 f193971a;

    public m0(n0 n0Var) {
        this.f193971a = n0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ck9, viewGroup, false);
        n0 n0Var = this.f193971a;
        l0 l0Var = n0Var.f193982z;
        l0Var.f193968a = (TextView) viewInflate.findViewById(R.id.gzf);
        viewInflate.setTag(l0Var);
        if (n0Var.f193912c) {
            View viewFindViewById = viewInflate.findViewById(R.id.gzg);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.color.u);
            }
            TextView textView = l0Var.f193968a;
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) {
        String str = ((n0) dVar).f193980x;
        TextView textView = ((l0) bVar).f193968a;
        if (textView == null) {
            return;
        }
        if (str == null || str.length() == 0) {
            textView.setVisibility(8);
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = textView.getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
        textView.setVisibility(0);
    }
}
