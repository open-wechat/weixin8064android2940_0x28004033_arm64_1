package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class tp implements a45.e {

    /* renamed from: d */
    public final /* synthetic */ nr f108447d;

    /* renamed from: e */
    public final /* synthetic */ int f108448e;

    public tp(nr nrVar, int i16) {
        this.f108447d = nrVar;
        this.f108448e = i16;
    }

    @Override // a45.e
    public void K5(String str) {
        nr nrVar = this.f108447d;
        nrVar.B.setVisibility(8);
        nrVar.f107635z.setEnabled(true);
    }

    @Override // a45.e
    public void f1(String str) throws Resources.NotFoundException {
        int iB = com.tencent.mm.ui.tools.q3.b(this.f108448e, str);
        nr nrVar = this.f108447d;
        if (iB > 5) {
            nrVar.B.setVisibility(8);
        } else {
            nrVar.B.setText(String.valueOf(iB));
            int color = nrVar.T.getResources().getColor(R.color.BW_100_Alpha_0_5);
            TextView textView = nrVar.B;
            textView.setTextColor(color);
            textView.setVisibility(0);
        }
        nrVar.f107635z.setEnabled(true);
    }

    @Override // a45.e
    public void z0(String str) throws Resources.NotFoundException {
        nr nrVar = this.f108447d;
        nrVar.B.setText(String.valueOf(com.tencent.mm.ui.tools.q3.b(this.f108448e, str)));
        int color = nrVar.T.getResources().getColor(R.color.ac);
        TextView textView = nrVar.B;
        textView.setTextColor(color);
        textView.setVisibility(0);
        nrVar.f107635z.setEnabled(false);
    }
}
