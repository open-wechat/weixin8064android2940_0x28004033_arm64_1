package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import tw4.u7;

/* loaded from: classes7.dex */
public class m1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AASelectContactUI f68525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(AASelectContactUI aASelectContactUI) {
        super(false);
        this.f68525d = aASelectContactUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        ?? P7;
        AASelectContactUI aASelectContactUI = this.f68525d;
        if (aASelectContactUI.L.isChecked()) {
            HashSet hashSet = aASelectContactUI.f68290J;
            if (hashSet != null) {
                hashSet.clear();
            } else {
                aASelectContactUI.f68290J = new HashSet();
            }
            aASelectContactUI.L.setChecked(false);
            aASelectContactUI.S6().notifyDataSetChanged();
        } else {
            if (aASelectContactUI.D == 6) {
                P7 = new ArrayList();
                Iterator it = aASelectContactUI.H.iterator();
                while (it.hasNext()) {
                    P7.add((String) it.next());
                }
            } else {
                P7 = !nt0.b2.P(aASelectContactUI.E) ? aASelectContactUI.p7(aASelectContactUI.q7()) : aASelectContactUI.N;
            }
            if (P7.size() > aASelectContactUI.K) {
                tw4.e1.t(aASelectContactUI.getContext(), aASelectContactUI.getString(R.string.f45739b3, Long.valueOf(aASelectContactUI.K)), "", new k1(this, P7), new l1(this));
            } else if (aASelectContactUI.r7() && P7.size() == 0) {
                u7.g(aASelectContactUI.getContext(), aASelectContactUI.getContext().getString(R.string.iep));
            } else {
                AASelectContactUI.o7(aASelectContactUI, P7);
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 6);
    }
}
