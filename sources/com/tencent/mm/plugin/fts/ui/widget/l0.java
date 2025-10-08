package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class l0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129954d;

    public l0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl) {
        this.f129954d = fTSVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputLayoutImpl$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl = this.f129954d;
        int i16 = fTSVoiceInputLayoutImpl.f129887f;
        fTSVoiceInputLayoutImpl.f129880t = true;
        f0 f0Var = fTSVoiceInputLayoutImpl.f129879s;
        f0Var.f129927n = 7;
        f0Var.invalidateSelf();
        ie0.a.i(true, this, "com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputLayoutImpl$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
