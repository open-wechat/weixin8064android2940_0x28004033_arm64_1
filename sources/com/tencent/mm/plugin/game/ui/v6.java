package com.tencent.mm.plugin.game.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class v6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133357d;

    public v6(LiteAppGameTabUI liteAppGameTabUI) {
        this.f133357d = liteAppGameTabUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/LiteAppGameTabUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f133357d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/LiteAppGameTabUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
