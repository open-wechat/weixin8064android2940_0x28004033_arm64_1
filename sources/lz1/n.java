package lz1;

import android.os.CountDownTimer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class n extends CountDownTimer {

    /* renamed from: a */
    public final /* synthetic */ w f301506a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar, long j16, long j17) {
        super(j16, j17);
        this.f301506a = wVar;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        m2.j("MicroMsg.NumberFaceMotion", "hy: on count number finished", null);
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        m2.j("MicroMsg.NumberFaceMotion", "hy: on ticked", null);
        w wVar = this.f301506a;
        if (wVar.f301533s) {
            m2.s("MicroMsg.NumberFaceMotion", "hy: isEnd. trigger cancel", null);
            cancel();
            return;
        }
        if (wVar.f301525k) {
            m2.j("MicroMsg.NumberFaceMotion", "hy: suspend.", null);
            return;
        }
        m2.j("MicroMsg.NumberFaceMotion", "hy: mCurrentShowedIndexInItem: %d, mItemDatas[mCurrentGroupDataIndex].length() - 1: %d, mCurrentGroupDataIndex: %d, mItemDatas.length - 1 : %d", Integer.valueOf(wVar.f301520f), Integer.valueOf(wVar.f301518d[wVar.f301519e].length() - 1), Integer.valueOf(wVar.f301519e), Integer.valueOf(wVar.f301518d.length - 1));
        if (wVar.f301520f < wVar.f301518d[wVar.f301519e].length() - 1) {
            wVar.f301520f++;
            wVar.f301536v.sendEmptyMessage(0);
            return;
        }
        m2.j("MicroMsg.NumberFaceMotion", "hy: last number in group", null);
        x3.i(wVar.f301538x, 1500L);
        wVar.f301533s = true;
        cancel();
        wVar.f301533s = true;
    }
}
