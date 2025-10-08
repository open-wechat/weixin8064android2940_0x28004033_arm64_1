package com.tencent.mm.plugin.game.luggage.liteapp.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f131426d;

    public h(e eVar) {
        this.f131426d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/liteapp/ui/LiteActionBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f131426d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/liteapp/ui/LiteActionBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
