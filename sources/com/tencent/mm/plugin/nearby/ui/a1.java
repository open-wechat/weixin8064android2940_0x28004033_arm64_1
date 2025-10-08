package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.x7;

/* loaded from: classes7.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f143298d;

    public a1(c1 c1Var) {
        this.f143298d = c1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        c1 c1Var = this.f143298d;
        x7 x7Var = c1Var.f143303d.f143283e;
        x7Var.f183896d.delete(x7Var.getTableName(), null, null);
        NearbySayHiListUI nearbySayHiListUI = c1Var.f143303d;
        nearbySayHiListUI.f143284f.q();
        TextView textView = (TextView) nearbySayHiListUI.findViewById(R.id.dfo);
        textView.setText(R.string.i8k);
        textView.setVisibility(0);
        nearbySayHiListUI.enableOptionMenu(false);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).ma(9L);
    }
}
