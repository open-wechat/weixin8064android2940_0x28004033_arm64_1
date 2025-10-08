package com.tencent.mm.pluginsdk.ui.websearch;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.k3;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ WebSearchVoiceInputLayoutImpl f181590d;

    public a(WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl) {
        this.f181590d = webSearchVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputLayoutImpl$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = WebSearchVoiceInputLayoutImpl.f181583w;
        WebSearchVoiceInputLayoutImpl webSearchVoiceInputLayoutImpl = this.f181590d;
        int i17 = webSearchVoiceInputLayoutImpl.f179565g;
        webSearchVoiceInputLayoutImpl.f181586t = true;
        k3 k3Var = webSearchVoiceInputLayoutImpl.f181585s;
        k3Var.f180471s = 7;
        k3Var.f180472t.cancel();
        k3Var.invalidateSelf();
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/websearch/WebSearchVoiceInputLayoutImpl$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
