package com.tencent.mm.wallet_core.model;

import android.os.CountDownTimer;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class k extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f200567a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, long j16, long j17) {
        super(j16, j17);
        this.f200567a = mVar;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        l lVar = this.f200567a.f200579c;
        if (lVar != null) {
            com.tencent.mm.plugin.offline.ui.k kVar = (com.tencent.mm.plugin.offline.ui.k) lVar;
            Button button = kVar.f143845a;
            button.setText(R.string.f46425vi);
            button.setEnabled(true);
            kVar.f143846b.f143694i = null;
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        l lVar = this.f200567a.f200579c;
        if (lVar != null) {
            com.tencent.mm.plugin.offline.ui.k kVar = (com.tencent.mm.plugin.offline.ui.k) lVar;
            kVar.getClass();
            int iRound = (int) Math.round(j16 / 1000.0d);
            Button button = kVar.f143845a;
            if (iRound == 0) {
                button.setText(R.string.f46425vi);
            } else {
                button.setText(String.format("%s(%ss)", a3.f181960a.getString(R.string.f46425vi), Integer.valueOf(iRound)));
            }
        }
    }
}
