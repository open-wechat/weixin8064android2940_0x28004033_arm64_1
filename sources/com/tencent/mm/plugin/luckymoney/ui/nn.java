package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import wq4.ja5;

/* loaded from: classes7.dex */
public final class nn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ on f138613d;

    public nn(on onVar) {
        this.f138613d = onVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        on onVar = this.f138613d;
        if (onVar.getContext().isFinishing() || onVar.getContext().isDestroyed()) {
            return;
        }
        if (!onVar.B3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[updateRightTextOptionMenuRedDot] do not show reddot", null);
            return;
        }
        AppCompatActivity activity = onVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ja5 ja5VarT6 = ((LuckyMoneyPickEnvelopeUI) activity).T6();
        if (ja5VarT6 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[updateRightTextOptionMenuRedDot] redDotData == null", null);
            return;
        }
        int i16 = ja5VarT6.f402204d;
        if (i16 == 1) {
            onVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[doShowNewRedDotStyle]", null);
            TextView textView = (TextView) onVar.getActivity().findViewById(R.id.f39227fu);
            TextView textView2 = (TextView) onVar.getActivity().findViewById(R.id.bzc);
            if (textView == null || textView2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[doShowNewRedDotStyle] actionOptionTv == null || actionOptionRedTv == null", null);
                return;
            }
            textView2.setVisibility(0);
            textView.setPadding(is4.a.b(onVar.getContext(), 4), 0, is4.a.b(onVar.getContext(), 16), 0);
            textView2.setOnClickListener(new in(onVar));
            return;
        }
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[updateRightTextOptionMenuRedDot] unknown type", null);
            return;
        }
        onVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[doShowUpdateRedDotStyle]", null);
        AppCompatActivity activity2 = onVar.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ((LuckyMoneyPickEnvelopeUI) activity2).Z6(27);
        TextView textView3 = (TextView) onVar.getActivity().findViewById(R.id.f39227fu);
        if (textView3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[doShowUpdateRedDotStyle] actionOptionTv == null", null);
            return;
        }
        AppCompatActivity activity3 = onVar.getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ((LuckyMoneyPickEnvelopeUI) activity3).updateOptionMenuRedDot(1, true);
        View viewInflate = com.tencent.mm.ui.ad.b(com.tencent.mm.sdk.platformtools.a3.f181960a).inflate(R.layout.dv5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        rn rnVar = new rn(viewInflate);
        onVar.f138650d = rnVar;
        rnVar.setAnimationStyle(R.style.f49782ya);
        rnVar.setFocusable(false);
        rnVar.getContentView().setOnClickListener(new jn(rnVar, onVar));
        rnVar.getContentView().postDelayed(new kn(rnVar), 3000L);
        CdnImageView cdnImageView = (CdnImageView) rnVar.getContentView().findViewById(R.id.f42209rw1);
        String str = ja5VarT6.f402213p;
        if (str == null || str.length() == 0) {
            cdnImageView.setVisibility(8);
        } else {
            cdnImageView.setVisibility(0);
            cdnImageView.setUrl(ja5VarT6.f402213p);
        }
        String strG = com.tencent.mm.plugin.luckymoney.model.z4.g(ja5VarT6);
        if (strG == null || strG.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUIRedDotUIC", "[doShowUpdateRedDotStyle] title isNullOrEmpty", null);
            return;
        }
        TextView textView4 = (TextView) rnVar.getContentView().findViewById(R.id.f42211rw3);
        ImageView imageView = (ImageView) rnVar.getContentView().findViewById(R.id.rw5);
        textView4.setText(strG);
        textView3.postDelayed(new mn(onVar, rnVar, textView3, imageView), 50L);
    }
}
