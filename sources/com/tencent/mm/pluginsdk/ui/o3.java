package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputFooter f180490d;

    public o3(VoiceInputFooter voiceInputFooter) {
        this.f180490d = voiceInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VoiceInputFooter.f179549x;
        final VoiceInputFooter voiceInputFooter = this.f180490d;
        if (voiceInputFooter.f179552p.getVisibility() == 0) {
            voiceInputFooter.j();
        }
        boolean z16 = voiceInputFooter.f179558v;
        MMActivity mMActivity = voiceInputFooter.f179550n;
        if (z16) {
            voiceInputFooter.f179553q.requestFocus();
            voiceInputFooter.i();
            mMActivity.showVKB();
            voiceInputFooter.f179554r.setImageResource(R.drawable.o1);
        } else {
            mMActivity.hideVKB();
            voiceInputFooter.postDelayed(new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.VoiceInputFooter$$a
                @Override // java.lang.Runnable
                public final void run() {
                    VoiceInputFooter voiceInputFooter2 = voiceInputFooter;
                    voiceInputFooter2.f179558v = true;
                    voiceInputFooter2.f179551o.i();
                    voiceInputFooter2.f179551o.setVisibility(0);
                }
            }, 100L);
            voiceInputFooter.f179553q.requestFocus();
            voiceInputFooter.f179554r.setImageResource(R.drawable.o2);
            voiceInputFooter.f179555s.setImageResource(R.drawable.b9u);
        }
        voiceInputFooter.k(1);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/VoiceInputFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
