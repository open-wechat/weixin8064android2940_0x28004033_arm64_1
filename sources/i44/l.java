package i44;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f266816d;

    /* renamed from: e */
    public final /* synthetic */ int f266817e;

    public l(m mVar, int i16) {
        this.f266816d = mVar;
        this.f266817e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f266816d;
        boolean zD0 = mVar.getRecyclerView().D0();
        int i16 = this.f266817e;
        if (zD0) {
            m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "isComputingLayout", null);
            if (mVar.f266821y < 3) {
                m2.j("MicroMsg.TaskBarSectionCommonUsedWeAppView", "notifyItemRangeChangedDelay", null);
                mVar.postDelayed(new l(mVar, i16), 300L);
            }
            mVar.f266821y++;
            return;
        }
        mVar.f266821y = 0;
        c2 adapter = mVar.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, i16);
        }
    }
}
