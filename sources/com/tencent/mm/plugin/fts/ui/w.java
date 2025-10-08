package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSAddWw f129866d;

    public w(FTSAddWw fTSAddWw) {
        this.f129866d = fTSAddWw;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddWw$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FTSAddWw fTSAddWw = this.f129866d;
        if (!x8.K0(fTSAddWw.f129597n)) {
            fTSAddWw.D = true;
            mh4.e3.c(fTSAddWw.f129597n, fTSAddWw.E, 1, 16);
        }
        int i16 = FTSAddWw.P;
        fTSAddWw.X6();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSAddWw$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
