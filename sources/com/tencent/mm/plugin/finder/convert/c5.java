package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f97491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f97493f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f97494g;

    public c5(w5 w5Var, c75.s0 s0Var, sf2.z0 z0Var, FinderJumpInfo finderJumpInfo) {
        this.f97491d = w5Var;
        this.f97492e = s0Var;
        this.f97493f = z0Var;
        this.f97494g = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshMoreView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = this.f97494g;
        w5 w5Var = this.f97491d;
        w5Var.getClass();
        boolean z16 = ((Number) j42.b0.c(finderJumpInfo).f319908e).intValue() == 1;
        c75.s0 s0Var = this.f97492e;
        Context context = s0Var.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sf2.z0 z0Var = this.f97493f;
        FinderItem feed = z0Var.E;
        p4 p4Var = new p4(z16, finderJumpInfo, w5Var, s0Var, z0Var);
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b9c, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.odf)).setText(context.getResources().getString(z16 ? R.string.cpy : R.string.cpj));
        TextView textView = (TextView) viewInflate.findViewById(R.id.k0m);
        if (textView != null) {
            float f16 = com.tencent.mm.ui.qg.a(context).f196354a;
            String str = " " + ((Object) TextUtils.ellipsize(finderJumpInfo != null ? y42.t2.f429717a.p(context, finderJumpInfo) : null, textView.getPaint(), f16, TextUtils.TruncateAt.END)) + '\u300d';
            SpannableString spannableString = new SpannableString("\u300c " + str);
            int color = context.getResources().getColor(R.color.FG_1);
            Drawable drawableE = com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_music4, color);
            int dimension = (int) context.getResources().getDimension(R.dimen.f36490c9);
            drawableE.setBounds(0, 0, (int) (((dimension * 1.0f) * drawableE.getIntrinsicWidth()) / drawableE.getIntrinsicHeight()), dimension);
            spannableString.setSpan(new y45.n(drawableE, 1), 1, 2, 17);
            spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(str, color, color, false, false, s5.f98810d, 24, null), 2, str.length() + 2, 17);
            textView.setText(spannableString);
        }
        i1Var.r(viewInflate, false);
        viewInflate.setOnClickListener(new r5(w5Var, context, feed, z16, p4Var, i1Var));
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshMoreView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
