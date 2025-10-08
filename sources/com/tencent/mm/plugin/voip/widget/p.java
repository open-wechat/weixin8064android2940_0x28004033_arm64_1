package com.tencent.mm.plugin.voip.widget;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class p implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipBigIconButton f167148d;

    public p(VoipBigIconButton voipBigIconButton) {
        this.f167148d = voipBigIconButton;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/widget/VoipBigIconButton$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        VoipBigIconButton voipBigIconButton = this.f167148d;
        if (action == 0) {
            voipBigIconButton.f167058d.setBackgroundDrawable(voipBigIconButton.f167061g);
            voipBigIconButton.f167058d.setImageDrawable(voipBigIconButton.f167063i);
            voipBigIconButton.f167059e.setTextColor(voipBigIconButton.f167064m.getResources().getColor(R.color.BW_100_Alpha_0_8));
        } else if (action == 1) {
            voipBigIconButton.f167058d.setBackgroundDrawable(voipBigIconButton.f167060f);
            voipBigIconButton.f167058d.setImageDrawable(voipBigIconButton.f167062h);
            voipBigIconButton.f167059e.setTextColor(voipBigIconButton.f167064m.getResources().getColor(R.color.f36366ab0));
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/voip/widget/VoipBigIconButton$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
