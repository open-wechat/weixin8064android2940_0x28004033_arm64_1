package gr4;

import com.tencent.mm.recovery.ui.RecoveryUI;
import com.tencent.recovery.wx.R;

/* loaded from: classes11.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f255525d;

    public o(p pVar) {
        this.f255525d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f255525d;
        if (pVar.f255527e.f255536d.isFinishing()) {
            return;
        }
        t tVar = pVar.f255527e;
        RecoveryUI recoveryUI = tVar.f255536d;
        int i16 = RecoveryUI.f181727o;
        recoveryUI.f181732i.setClickable(true);
        recoveryUI.f181732i.setVisibility(0);
        recoveryUI.f181733m.setVisibility(8);
        RecoveryUI recoveryUI2 = tVar.f255536d;
        recoveryUI2.f181731h.setText(recoveryUI2.getResources().getString(R.string.recovery_tips_post));
        RecoveryUI recoveryUI3 = tVar.f255536d;
        recoveryUI3.f181732i.setText(recoveryUI3.getResources().getString(R.string.recovery_btn_restart));
        tVar.f255536d.f181732i.setOnClickListener(new n(this));
    }
}
