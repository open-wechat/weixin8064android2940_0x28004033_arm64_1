package iz2;

import android.os.CountDownTimer;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;

/* loaded from: classes12.dex */
public final class o extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275220a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI, long j16, long j17) {
        super(j16, j17);
        this.f275220a = kidsWatchRegMobileVerifyUI;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        int i16 = KidsWatchRegMobileVerifyUI.f134678t;
        KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI = this.f275220a;
        kidsWatchRegMobileVerifyUI.K6().f234360k.setEnabled(true);
        kidsWatchRegMobileVerifyUI.K6().f234360k.setText(kidsWatchRegMobileVerifyUI.getString(R.string.g8f));
        kidsWatchRegMobileVerifyUI.K6().f234360k.setTextColor(kidsWatchRegMobileVerifyUI.getContext().getResources().getColor(R.color.gp));
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        int i16 = KidsWatchRegMobileVerifyUI.f134678t;
        KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI = this.f275220a;
        kidsWatchRegMobileVerifyUI.K6().f234360k.setText(kidsWatchRegMobileVerifyUI.getString(R.string.g8e, "" + (j16 / 1000)));
    }
}
