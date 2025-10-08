package com.tencent.mm.plugin.nearlife.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143489d;

    public b(BaseLifeUI baseLifeUI) {
        this.f143489d = baseLifeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseLifeUI baseLifeUI = this.f143489d;
        if (baseLifeUI.f143417u == null) {
            m2.e("MicroMsg.BaseLifeUI", "Location is null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        g0.INSTANCE.c(11138, "1", Integer.valueOf(baseLifeUI.f143408i.getCount() + 1), baseLifeUI.G);
        Intent intent = new Intent();
        intent.setClass(baseLifeUI, NearLifeCreatePoiUI.class);
        intent.putExtra("get_lat", baseLifeUI.f143417u.f409328e);
        intent.putExtra("get_lng", baseLifeUI.f143417u.f409327d);
        intent.putExtra("get_preci", baseLifeUI.f143417u.f409329f);
        intent.putExtra("get_poi_name", baseLifeUI.f143408i.f143485r);
        intent.putExtra("get_cur_lat", baseLifeUI.f143418v);
        intent.putExtra("get_cur_lng", baseLifeUI.f143419w);
        intent.putExtra("get_accuracy", baseLifeUI.f143421y);
        intent.putExtra("get_loctype", baseLifeUI.f143420x);
        intent.putExtra("search_id", baseLifeUI.G);
        intent.putExtra("get_is_mars", baseLifeUI.f143422z);
        baseLifeUI.startActivityForResult(intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/nearlife/ui/BaseLifeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
