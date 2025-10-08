package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class y1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f178097d;

    public y1(z1 z1Var) {
        this.f178097d = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/WNNoteBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("WNNoteBanner", "click WNNoteBanner", null);
        pl4.r rVarA = tl4.b0.b().a();
        if (rVarA != null) {
            nl4.f.z2(rVarA, false);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/WNNoteBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            m2.j("WNNoteBanner", "keepTopItem is null", null);
            this.f178097d.l(8);
            ie0.a.h(this, "com/tencent/mm/plugin/wenote/ui/nativenote/WNNoteBanner$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
