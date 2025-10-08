package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoiceInputFooter f180477d;

    public l3(VoiceInputFooter voiceInputFooter) {
        this.f180477d = voiceInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        VoiceInputFooter voiceInputFooter = this.f180477d;
        if (voiceInputFooter.getVisibility() == 8) {
            voiceInputFooter.setVisibility(0);
        }
        if (voiceInputFooter.f179552p.getVisibility() == 0) {
            voiceInputFooter.j();
        }
        if (voiceInputFooter.f179551o.getVisibility() == 0) {
            voiceInputFooter.i();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/VoiceInputFooter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
