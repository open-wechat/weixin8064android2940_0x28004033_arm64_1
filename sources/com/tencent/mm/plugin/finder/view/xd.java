package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class xd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ae f125311d;

    public xd(ae aeVar) {
        this.f125311d = aeVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderMusicTipsBubbleWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ae aeVar = this.f125311d;
        View.OnClickListener onClickListener = aeVar.f123799d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        aeVar.dismiss();
        View contentView = aeVar.getContentView();
        if (contentView != null) {
            contentView.removeCallbacks(new zd(aeVar.f123803h));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderMusicTipsBubbleWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
