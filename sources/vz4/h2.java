package vz4;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.mvvmview.widget.ChattingMsgSourceView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingImgMvvmView;

/* loaded from: classes7.dex */
public class h2 extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: b */
    public ChattingMsgSourceView f387672b;

    /* renamed from: c */
    public ChattingImgMvvmView f387673c;

    public com.tencent.mm.ui.chatting.viewitems.g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.br1);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f387672b = (ChattingMsgSourceView) view.findViewById(R.id.skn);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f387673c = (ChattingImgMvvmView) view.findViewById(R.id.sjn);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.otv);
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.a0 a0Var = new in.a0();
        uy4.b bVar = a0Var.f271127b;
        a0Var.f271127b = null;
        a0Var.c(bVar, null);
        View viewA = a0Var.a(view.getContext());
        linearLayout.addView(viewA);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewA.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        if (z16) {
            layoutParams.gravity = 3;
        } else {
            layoutParams.gravity = 5;
        }
        viewA.setLayoutParams(layoutParams);
        setQuoteView(a0Var);
        zz4.g.a(viewA, true, z16);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f387673c.getMainContentIv();
    }
}
