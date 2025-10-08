package com.tencent.mm.plugin.game.luggage.liteapp.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f131425d;

    public g(e eVar) {
        this.f131425d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/liteapp/ui/LiteActionBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f131425d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/liteapp/ui/LiteActionBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
