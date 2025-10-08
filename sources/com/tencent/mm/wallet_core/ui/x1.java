package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class x1 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ y1 f200912a;

    public x1(y1 y1Var) {
        this.f200912a = y1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d8b, viewGroup, false);
        y1 y1Var = this.f200912a;
        w1 w1Var = y1Var.A;
        w1Var.f200904a = (TextView) viewInflate.findViewById(R.id.gzf);
        w1Var.f200905b = (WeImageView) viewInflate.findViewById(R.id.gyt);
        viewInflate.setTag(w1Var);
        if (y1Var.f193912c) {
            View viewFindViewById = viewInflate.findViewById(R.id.gzg);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.color.u);
            }
            TextView textView = w1Var.f200904a;
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_5));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        w1 w1Var = (w1) bVar;
        String str = ((y1) dVar).f200914x;
        TextView textView = w1Var.f200904a;
        if (textView != null) {
            if (str == null || str.length() == 0) {
                textView.setVisibility(8);
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = textView.getContext();
                float textSize = textView.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
                textView.setVisibility(0);
            }
        }
        if (this.f200912a.f200915y) {
            w1Var.f200905b.setVisibility(0);
        } else {
            w1Var.f200905b.setVisibility(8);
        }
    }
}
