package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes6.dex */
public class z extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ AppChooserUI f181535e;

    public z(AppChooserUI appChooserUI) {
        this.f181535e = appChooserUI;
    }

    @Override // c75.r
    public c75.s0 d(RecyclerView recyclerView, View view) {
        return new c75.s0(view);
    }

    @Override // c75.r
    public int e() {
        return R.layout.acu;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        AppChooseItemCheckedView appChooseItemCheckedView = (AppChooseItemCheckedView) s0Var.n(R.id.e1w);
        appChooseItemCheckedView.f180892d = false;
        appChooseItemCheckedView.a();
        AppChooserUI appChooserUI = this.f181535e;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = appChooserUI.f180903m;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar2 = appChooserUI.f180909r;
        appChooseItemCheckedView.setChecked(vVar == vVar2 || vVar2 == null);
        s0Var.itemView.setOnClickListener(new y(this));
    }
}
