package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ho extends Cdo {

    /* renamed from: h, reason: collision with root package name */
    public final xn f97963h;

    /* renamed from: i, reason: collision with root package name */
    public final String f97964i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho(xn data) {
        super(R.layout.b3m, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f97963h = data;
        this.f97964i = "Finder.FinderMsgFollowApplyConvert";
    }

    public final void C(TextView textView, c75.s0 s0Var) {
        textView.setBackground(null);
        textView.setOnClickListener(null);
        textView.setText(s0Var.f20431e.getString(R.string.f47817ep0));
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.0f);
        textView.setTextColor(s0Var.f20431e.getResources().getColor(R.color.FG_2));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02c4  */
    @Override // com.tencent.mm.plugin.finder.convert.Cdo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(c75.s0 r26, sf2.g r27, int r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ho.q(c75.s0, sf2.g, int, java.util.List):void");
    }
}
