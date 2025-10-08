package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes3.dex */
public final class ko extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f107209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f107211f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f107212g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f107213h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko(no noVar, String str, z52.h hVar, int i16, long j16) {
        super(0);
        this.f107209d = noVar;
        this.f107210e = str;
        this.f107211f = hVar;
        this.f107212g = i16;
        this.f107213h = j16;
    }

    @Override // di5.a
    public Object invoke() {
        no noVar = this.f107209d;
        noVar.A1();
        Context context = noVar.f3734d.getContext();
        StringBuilder sb6 = new StringBuilder("showWecoinNotEnoughDialog comboId:");
        String str = this.f107210e;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb6.toString(), null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = noVar.R;
        if ((i1Var != null && i1Var.i()) || md2.k4.R1(md2.k4.f304092a, this.f107210e, noVar.Q, false, 4, null)) {
            StringBuilder sb7 = new StringBuilder("showWecoinNotEnoughDialog isShowing:");
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = noVar.R;
            sb7.append(i1Var2 != null ? Boolean.valueOf(i1Var2.i()) : null);
            sb7.append(",notEnoughWecoinComboId:");
            sb7.append(noVar.Q);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", sb7.toString(), null);
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var3 = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.f45023aw1, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(context, 12), com.tencent.mm.ui.lk.a(context, 12), 0.0f, 0.0f);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            kotlin.jvm.internal.o.d(textView2);
            com.tencent.mm.ui.sj.a(textView2);
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            z52.h hVar = this.f107211f;
            if (hVar == null) {
                textView.setText(context.getString(R.string.dib));
                textView2.setVisibility(8);
            } else {
                float fR0 = hVar.R0() * this.f107212g;
                long j16 = this.f107213h;
                if (j16 < 0) {
                    j16 = 0;
                }
                int i16 = (int) (fR0 - j16);
                f0Var.f292775d = i16;
                if (i16 <= 0) {
                    textView2.setVisibility(8);
                    textView.setText(context.getString(R.string.dib));
                } else {
                    textView.setText(context.getString(R.string.dia));
                    textView2.setVisibility(0);
                    textView2.setText(String.valueOf(f0Var.f292775d));
                }
            }
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            button.setOnClickListener(new ho(noVar, context, f0Var, i1Var3));
            button2.setOnClickListener(new io(i1Var3));
            i1Var3.f198461i = new jo(i1Var3, roundedCornerFrameLayout);
            i1Var3.e(true);
            i1Var3.u();
            noVar.R = i1Var3;
            noVar.Q = str;
        }
        return oh5.f0.f319900a;
    }
}
