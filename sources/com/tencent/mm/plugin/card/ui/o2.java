package com.tencent.mm.plugin.card.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardIndexUI f89721d;

    public o2(CardIndexUI cardIndexUI) {
        this.f89721d = cardIndexUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardIndexUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f89721d.getClass();
        throw null;
    }
}
