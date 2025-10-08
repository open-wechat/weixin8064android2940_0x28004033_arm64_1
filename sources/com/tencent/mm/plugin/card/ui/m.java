package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem.OnMenuItemClickListener f89694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardDetailBaseUI f89695e;

    public m(CardDetailBaseUI cardDetailBaseUI, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f89695e = cardDetailBaseUI;
        this.f89694d = onMenuItemClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardDetailBaseUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f89694d;
        if (onMenuItemClickListener != null) {
            onMenuItemClickListener.onMenuItemClick(new tw4.h4(this.f89695e.getContext(), 0, 0));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardDetailBaseUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
