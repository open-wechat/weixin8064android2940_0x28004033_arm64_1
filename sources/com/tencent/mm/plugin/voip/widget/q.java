package com.tencent.mm.plugin.voip.widget;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f167149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoipScoreDialog f167150e;

    public q(VoipScoreDialog voipScoreDialog, int i16) {
        this.f167150e = voipScoreDialog;
        this.f167149d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/widget/VoipScoreDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VoipScoreDialog.f167084m;
        VoipScoreDialog voipScoreDialog = this.f167150e;
        voipScoreDialog.getClass();
        int i17 = this.f167149d;
        af0.c.b("MicroMsg.VoipScoreDialog", "onScoreViewClick %s", Integer.valueOf(i17));
        if (i17 >= 0) {
            ImageView[] imageViewArr = voipScoreDialog.f167087g;
            if (i17 < imageViewArr.length) {
                for (int i18 = 0; i18 <= i17; i18++) {
                    imageViewArr[i18].setImageResource(R.drawable.f38951ch2);
                }
                int i19 = i17 + 1;
                for (int i26 = i19; i26 < imageViewArr.length; i26++) {
                    imageViewArr[i26].setImageResource(R.drawable.f38950ch1);
                }
                voipScoreDialog.f167089i = i19;
            }
        }
        g0 g0Var = voipScoreDialog.f167088h;
        if (g0Var != null) {
            g0Var.w(R.string.kd6, new u(voipScoreDialog));
            voipScoreDialog.f167088h.t(R.string.f46319sg, new v(voipScoreDialog));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/voip/widget/VoipScoreDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
