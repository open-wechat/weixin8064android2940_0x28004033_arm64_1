package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.t9;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceInputFooter f180485d;

    public n3(VoiceInputFooter voiceInputFooter) {
        this.f180485d = voiceInputFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/VoiceInputFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        final VoiceInputFooter voiceInputFooter = this.f180485d;
        voiceInputFooter.f179553q.requestFocus();
        boolean z16 = voiceInputFooter.f179557u;
        MMActivity mMActivity = voiceInputFooter.f179550n;
        if (z16) {
            voiceInputFooter.j();
            mMActivity.showVKB();
        } else {
            voiceInputFooter.f179557u = true;
            mMActivity.hideVKB();
            if (voiceInputFooter.f179551o.getVisibility() == 0) {
                voiceInputFooter.i();
            }
            voiceInputFooter.postDelayed(new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.VoiceInputFooter$$b
                @Override // java.lang.Runnable
                public final void run() {
                    t9 t9Var = voiceInputFooter.f179552p;
                    if (t9Var != null) {
                        t9Var.setVisibility(0);
                    }
                }
            }, 100L);
            voiceInputFooter.f179555s.setImageResource(R.drawable.o2);
            voiceInputFooter.f179554r.setImageResource(R.drawable.o1);
            voiceInputFooter.f179554r.setVisibility(8);
            r3 r3Var = voiceInputFooter.f179559w;
            if (r3Var != null) {
                ((j4) r3Var).f180443a.f179581f.setVisibility(4);
            }
        }
        voiceInputFooter.k(2);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/VoiceInputFooter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
