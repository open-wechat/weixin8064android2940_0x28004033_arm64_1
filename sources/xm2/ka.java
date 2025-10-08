package xm2;

import android.os.CountDownTimer;

/* loaded from: classes13.dex */
public final class ka extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ la f425026a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(la laVar) {
        super(3000L, 1000L);
        this.f425026a = laVar;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        la laVar = this.f425026a;
        laVar.f425045e.setVisibility(8);
        ui3.z.p(laVar.f425044d, ui3.y.A, null, 2, null);
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        this.f425026a.f425046f.setText(String.valueOf(fi5.d.b(j16 / 1000.0f)));
    }
}
