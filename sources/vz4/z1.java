package vz4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingEmojiMvvmView;
import com.tencent.mm.ui.gk;

/* loaded from: classes7.dex */
public final class z1 extends com.tencent.mm.ui.chatting.viewitems.g0 {

    /* renamed from: b, reason: collision with root package name */
    public ChattingEmojiMvvmView f387802b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f387803c;

    /* renamed from: d, reason: collision with root package name */
    public View f387804d;

    public final com.tencent.mm.ui.chatting.viewitems.g0 a(View view, boolean z16) {
        if (view == null) {
            return this;
        }
        super.create(view);
        View viewFindViewById = view.findViewById(R.id.f40375br1);
        this.timeTV = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        View viewFindViewById2 = view.findViewById(R.id.bkm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f387802b = (ChattingEmojiMvvmView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.bkf);
        this.checkBox = viewFindViewById3 instanceof CheckBox ? (CheckBox) viewFindViewById3 : null;
        this.maskView = view.findViewById(R.id.bpa);
        View viewFindViewById4 = view.findViewById(R.id.bky);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f387804d = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.bkz);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ((ImageView) viewFindViewById5).setImageDrawable(gk.e(view.getContext(), R.raw.emoticonstore_capture_icon, -1));
        if (z16) {
            View viewFindViewById6 = view.findViewById(R.id.brc);
            this.userTV = viewFindViewById6 instanceof TextView ? (TextView) viewFindViewById6 : null;
        } else {
            View viewFindViewById7 = view.findViewById(R.id.ott);
            this.uploadingPB = viewFindViewById7 instanceof ProgressBar ? (ProgressBar) viewFindViewById7 : null;
            View viewFindViewById8 = view.findViewById(R.id.bqx);
            this.stateIV = viewFindViewById8 instanceof ImageView ? (ImageView) viewFindViewById8 : null;
            View viewFindViewById9 = view.findViewById(R.id.bqz);
            kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
            this.f387803c = (ImageView) viewFindViewById9;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.sks);
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        in.a0 a0Var = new in.a0();
        uy4.b bVar = a0Var.f271127b;
        a0Var.f271127b = null;
        a0Var.c(bVar, null);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewA = a0Var.a(context);
        linearLayout.addView(viewA);
        if (!z16) {
            ViewGroup.LayoutParams layoutParams = viewA.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 8388613;
            }
            ViewGroup.LayoutParams layoutParams3 = viewA.findViewById(R.id.tqd).getLayoutParams();
            LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.gravity = 8388613;
            }
        }
        zz4.g.a(viewA, true, z16);
        setQuoteView(a0Var);
        return this;
    }

    public final View b() {
        View view = this.f387804d;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("captureTipsView");
        throw null;
    }

    public final ChattingEmojiMvvmView c() {
        ChattingEmojiMvvmView chattingEmojiMvvmView = this.f387802b;
        if (chattingEmojiMvvmView != null) {
            return chattingEmojiMvvmView;
        }
        kotlin.jvm.internal.o.o("emojiView");
        throw null;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return c();
    }
}
