package gr4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.recovery.ui.RecoveryUI;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.recovery.wx.R;
import hr4.w;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import rd5.t0;

/* loaded from: classes11.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryUI f255536d;

    public t(RecoveryUI recoveryUI) {
        this.f255536d = recoveryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/recovery/ui/RecoveryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecoveryUI recoveryUI = this.f255536d;
        recoveryUI.f181732i.setClickable(false);
        recoveryUI.f181732i.setVisibility(8);
        recoveryUI.f181733m.setVisibility(0);
        RecoveryUI recoveryUI2 = this.f255536d;
        recoveryUI2.f181731h.setText(recoveryUI2.getResources().getString(R.string.recovery_tips_loading));
        CountDownLatch countDownLatch = new CountDownLatch(3);
        RecoveryUI recoveryUI3 = this.f255536d;
        recoveryUI3.getClass();
        String string = null;
        if (v9.f182561c) {
            w wVar = new w(recoveryUI3, "recovery_exercise");
            wVar.e();
            if ((((long) wVar.getInt("exercise_flags", 0)) & 4) == 4) {
                Bundle bundle = new Bundle();
                SharedPreferences sharedPreferences = recoveryUI3.getSharedPreferences("recovery_exercise", 4);
                if (sharedPreferences == null) {
                    throw new IllegalStateException("Persis#load() has not yet been called");
                }
                string = bundle.containsKey("exercise_base_tinker_id") ? bundle.getString("exercise_base_tinker_id") : sharedPreferences.getString("exercise_base_tinker_id", null);
            }
        }
        ((t0) t0.f344539d).g(new p(this, countDownLatch));
        this.f255536d.f181731h.postDelayed(new q(this, countDownLatch), 3000L);
        ((t0) t0.f344539d).g(new r(this, countDownLatch));
        ((t0) t0.f344539d).g(new s(this, countDownLatch, string));
        ie0.a.h(this, "com/tencent/mm/recovery/ui/RecoveryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
