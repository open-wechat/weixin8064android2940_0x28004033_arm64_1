package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelgeo.Addr;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143520d;

    public r(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143520d = nearLifeCreatePoiUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("ui_title", R.string.h9u);
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143520d;
        Addr addr = nearLifeCreatePoiUI.f143444h;
        if (addr != null) {
            intent.putExtra("extra_province", addr.f66775f);
            intent.putExtra("extra_city", nearLifeCreatePoiUI.f143444h.f66776g);
        }
        oq4.l.n(nearLifeCreatePoiUI.getContext(), "address", ".ui.WalletMultiRcptSelectUI", intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/NearLifeCreatePoiUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
