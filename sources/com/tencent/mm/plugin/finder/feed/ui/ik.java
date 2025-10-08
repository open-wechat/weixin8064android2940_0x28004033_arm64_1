package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class ik implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f104414d;

    public ik(FinderTestNumFormat finderTestNumFormat) {
        this.f104414d = finderTestNumFormat;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat$initGetA8Key$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderTestNumFormat finderTestNumFormat = this.f104414d;
        String string = ((MMEditText) ((oh5.n) finderTestNumFormat.f103825z).getValue()).getText().toString();
        int i16 = Integer.parseInt(((MMEditText) ((oh5.n) finderTestNumFormat.C).getValue()).getText().toString());
        rg0.j1.n().f345592b.a(233, finderTestNumFormat);
        rg0.j1.n().f345592b.g((com.tencent.mm.modelbase.n1) ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).da(string, null, i16, 0, 0, new byte[0]));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat$initGetA8Key$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
