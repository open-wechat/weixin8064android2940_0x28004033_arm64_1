package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import wq4.lg3;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class o7 extends UIComponent implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public n7 f151869d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthDataUIC", "getAuthData nextPageData: %s", bArr);
        rg0.j1.d().g(new lp3.c0(bArr, true));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(1146, this);
        B3(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(1146, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n7 n7Var;
        boolean z16;
        boolean z17;
        int size;
        StringBuilder sb6 = new StringBuilder("getUserAuthList onSceneEnd errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(", type: ");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthDataUIC", sb6.toString(), null);
        if (i16 != 0 || i17 != 0) {
            if (!(n1Var != null && n1Var.getType() == 1146) || (n7Var = this.f151869d) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsAuthUI", "getAuthData onFailed errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
            SettingsAuthUI settingsAuthUI = ((h8) n7Var).f151631a;
            settingsAuthUI.f150947w = false;
            settingsAuthUI.Q6(false);
            y7 y7Var = settingsAuthUI.f150939o;
            if (y7Var != null && y7Var.v()) {
                settingsAuthUI.P6(true);
                settingsAuthUI.R6(false, "");
                return;
            }
            View view = settingsAuthUI.f150948x;
            kotlin.jvm.internal.o.d(view);
            ((LinearLayout) view.findViewById(R.id.ime)).setVisibility(0);
            View view2 = settingsAuthUI.f150948x;
            kotlin.jvm.internal.o.d(view2);
            ((ProgressBar) view2.findViewById(R.id.imd)).setVisibility(8);
            return;
        }
        if (n1Var != null && n1Var.getType() == 1146) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.setting.model.NetSceneGetUserAuthList");
            lp3.c0 c0Var = (lp3.c0) n1Var;
            c0Var.K();
            n7 n7Var2 = this.f151869d;
            if (n7Var2 != null) {
                boolean z18 = c0Var.f299082f != null;
                lg3 lg3Var = c0Var.f299081e;
                List listEmptyList = lg3Var != null ? lg3Var.f404042e : Collections.emptyList();
                byte[] bArrK = c0Var.K();
                SettingsAuthUI settingsAuthUI2 = ((h8) n7Var2).f151631a;
                settingsAuthUI2.f150947w = false;
                settingsAuthUI2.f150940p = bArrK;
                y7 y7Var2 = settingsAuthUI2.f150939o;
                if (y7Var2 != null) {
                    List list = y7Var2.f152221f;
                    if (z18) {
                        z17 = false;
                    } else {
                        y7Var2.f152222g = false;
                        ((ArrayList) list).clear();
                        z17 = true;
                    }
                    if (listEmptyList == null || listEmptyList.isEmpty()) {
                        size = 0;
                    } else {
                        size = !y7Var2.f152223h ? ((ArrayList) list).size() : 0;
                        y7Var2.f152224i += listEmptyList.size();
                        ArrayList arrayList = new ArrayList(ph5.d0.q(listEmptyList, 10));
                        Iterator it = listEmptyList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new u7(1, (ni6) it.next()));
                        }
                        ((ArrayList) list).addAll(arrayList);
                    }
                    LoadMoreRecyclerView loadMoreRecyclerView = y7Var2.f152220e;
                    if (bArrK == null) {
                        if (!y7Var2.f152222g) {
                            y7Var2.f152222g = true;
                            ((ArrayList) list).add(new u7(2, null));
                        }
                        loadMoreRecyclerView.k1(false);
                    } else {
                        loadMoreRecyclerView.k1(true);
                    }
                    if (z17) {
                        y7Var2.notifyDataSetChanged();
                    } else {
                        y7Var2.notifyItemRangeInserted(size, ((ArrayList) list).size() - size);
                    }
                    StringBuilder sb7 = new StringBuilder("updateAuthData loadFirst: ");
                    sb7.append(y7Var2.f152223h);
                    sb7.append(", loadFinished: ");
                    sb7.append(y7Var2.f152222g);
                    sb7.append(", requestNextPage: ");
                    sb7.append(z18);
                    sb7.append(", getDataSize: ");
                    sb7.append(listEmptyList != null ? Integer.valueOf(listEmptyList.size()) : null);
                    sb7.append(", currentDataSize: ");
                    sb7.append(y7Var2.f152224i);
                    sb7.append(", insertPosition: ");
                    sb7.append(size);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", sb7.toString(), null);
                    z16 = false;
                    y7Var2.f152223h = false;
                } else {
                    z16 = false;
                }
                settingsAuthUI2.Q6(z16);
                settingsAuthUI2.N6();
            }
        }
    }
}
