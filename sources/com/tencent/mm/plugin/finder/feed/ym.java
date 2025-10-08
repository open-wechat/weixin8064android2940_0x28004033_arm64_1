package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ym implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ an f105301d;

    public ym(an anVar) {
        this.f105301d = anVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initHeader$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        an anVar = this.f105301d;
        MMActivity mMActivity = anVar.f101159d;
        int iB = is4.a.b(mMActivity, 48);
        com.tencent.mm.plugin.finder.view.kk kkVar = anVar.f100421z;
        if (kkVar == null) {
            kotlin.jvm.internal.o.o("mPopupWindow");
            throw null;
        }
        kkVar.dismiss();
        View viewInflate = View.inflate(mMActivity, R.layout.b5c, null);
        anVar.f100418w = viewInflate;
        kkVar.setContentView(viewInflate);
        kkVar.f124512k = iB;
        kkVar.c(view);
        kkVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderPoiRelateUIContract$PoiRelateViewCallback$initHeader$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
