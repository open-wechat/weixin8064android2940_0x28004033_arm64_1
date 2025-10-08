package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class hd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f97938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(int i16, c75.s0 s0Var) {
        super(0);
        this.f97938d = i16;
        this.f97939e = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int i16 = this.f97938d;
        c75.s0 s0Var = this.f97939e;
        if (i16 != 3) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.eg egVar = (com.tencent.mm.plugin.finder.viewmodel.component.eg) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.eg.class);
            if (egVar.B3()) {
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_GUIDE_INT;
                int iR = r2VarD.r(y2Var, 0);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFingerLikeGuideUIC", "[checkGuide] count=" + iR, null);
                LinearLayout linearLayout = new LinearLayout(egVar.getActivity());
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                linearLayout.setBackgroundColor(egVar.getContext().getColor(R.color.UN_BW_0_Alpha_0_3));
                PAGView pAGView = new PAGView(egVar.getActivity());
                int dimension = (int) egVar.getActivity().getResources().getDimension(R.dimen.f36477bx);
                linearLayout.addView(pAGView, new LinearLayout.LayoutParams(dimension, dimension));
                TextView textView = new TextView(egVar.getActivity());
                textView.setText(egVar.getActivity().getResources().getString(R.string.mha));
                textView.setTextColor(-1);
                textView.setTextSize(1, 17.0f);
                com.tencent.mm.ui.sj.a(textView);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = (int) egVar.getActivity().getResources().getDimension(R.dimen.f36550dv);
                linearLayout.addView(textView, layoutParams);
                pAGView.setRepeatCount(-1);
                pAGView.setComposition(PAGFile.Load(egVar.getContext().getAssets(), "finder_full_like_guide.pag"));
                pAGView.play();
                View decorView = egVar.getActivity().getWindow().getDecorView();
                kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
                ((FrameLayout) decorView).addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
                linearLayout.setClickable(false);
                linearLayout.setOnTouchListener(new com.tencent.mm.plugin.finder.viewmodel.component.bg(egVar, linearLayout));
                linearLayout.postDelayed(new com.tencent.mm.plugin.finder.viewmodel.component.cg(egVar, linearLayout), 3000L);
                rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_GUIDE_LAST_TIME_LONG, Long.valueOf(nt0.kc.a()));
            }
        } else {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            com.tencent.mm.plugin.finder.viewmodel.component.eg egVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.eg) zVar2.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.eg.class);
            egVar2.getClass();
            if (egVar2.C3()) {
                com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(egVar2.getContext());
                w2Var.f125216f.setBackgroundResource(R.drawable.f38339cu1);
                View viewInflate = LayoutInflater.from(s0Var.f20431e).inflate(R.layout.dqi, (ViewGroup) null);
                Button button = (Button) viewInflate.findViewById(R.id.b0z);
                kotlin.jvm.internal.o.d(button);
                com.tencent.mm.ui.sj.a(button);
                button.setOnClickListener(new com.tencent.mm.plugin.finder.viewmodel.component.dg(w2Var));
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.odf);
                kotlin.jvm.internal.o.d(textView2);
                com.tencent.mm.ui.sj.a(textView2);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.rqs);
                if (com.tencent.mm.ui.oj.C()) {
                    if (imageView != null) {
                        imageView.setImageResource(R.drawable.cxd);
                    }
                } else if (imageView != null) {
                    imageView.setImageResource(R.drawable.cxe);
                }
                w2Var.f125232y.addView(viewInflate, 0);
                w2Var.a();
                w2Var.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_DIALOG_GUIDE_INT, 1);
            }
        }
        return oh5.f0.f319900a;
    }
}
