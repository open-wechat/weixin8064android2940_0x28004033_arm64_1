package uz4;

import bv4.n0;
import com.tencent.mm.feature.finder.live.f5;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import s00.y0;

/* loaded from: classes9.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f377298d;

    public t(i8 i8Var) {
        this.f377298d = i8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y0 y0Var = (y0) n0.c(y0.class);
        i8 i8Var = this.f377298d;
        long msgId = i8Var != null ? i8Var.getMsgId() : -1L;
        ((f5) y0Var).getClass();
        dd2.l lVarDd = ((v4) n0.c(v4.class)).dd();
        if (msgId == -1) {
            lVarDd.getClass();
            return;
        }
        z52.k kVarG0 = lVarDd.G0(msgId);
        m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "onFinderNotifyExpose ,msgId = " + msgId + ",tipsId = " + kVarG0.field_tipsId + ", rowId = " + kVarG0.systemRowid, null);
        if (kVarG0.systemRowid != -1) {
            kVarG0.field_exposureStatus = 1;
            lVarDd.updateNotify(kVarG0, false, new String[0]);
        }
    }
}
