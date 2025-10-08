package hz4;

import android.os.Bundle;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import hx4.r0;
import java.util.LinkedList;
import nt0.n8;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class f extends e {

    /* renamed from: h, reason: collision with root package name */
    public final long f265897h;

    /* renamed from: i, reason: collision with root package name */
    public int f265898i;

    public f(nx4.c cVar, hy4.u uVar) {
        super(cVar, uVar);
        this.f265897h = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).o0();
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        super.c(mMChattingListView, pVar);
        int size = ((LinkedList) pVar.f265746c).size();
        int i16 = pVar.f265749f;
        int iOrdinal = pVar.f265745b.ordinal();
        nx4.c cVar = this.f265891b;
        if (iOrdinal == 0) {
            mMChattingListView.d(false);
            a7.b(mMChattingListView.getListView(), (mMChattingListView.getCurCount() - mMChattingListView.getPreCount()) + 1, ((tb) ((r0) cVar.f315255c.a(r0.class))).n0() + mMChattingListView.getTopHeight(), false, false);
            int curCount = mMChattingListView.getCurCount() - mMChattingListView.getPreCount();
            if (curCount > 0) {
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).D0(curCount);
            }
        } else if (iOrdinal == 1) {
            mMChattingListView.c(false);
            a7.b(mMChattingListView.getListView(), mMChattingListView.getPreCount() + 1, mMChattingListView.getListView().getHeight() - ((tb) ((r0) cVar.f315255c.a(r0.class))).n0(), false, false);
        } else if (iOrdinal == 3) {
            cVar.J(false);
        }
        m2.j("MicroMsg.ChattingLoader.ChattingBizDataPresenter", "[onViewUpdate] result:%s", pVar.toString());
        String strV = cVar.v();
        long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(strV);
        int iW2 = ((k8) n8.b().v()).W2(strV, 0L, jE0);
        m2.j("MicroMsg.ChattingLoader.ChattingBizDataPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s", strV, Long.valueOf(jE0), Integer.valueOf(iW2));
        mMChattingListView.setIsTopShowAll(i16 - iW2 <= size);
        mMChattingListView.setIsBottomShowAll(true);
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        fz4.b bVar;
        int iH = n8.b().k().h(this.f265892c, this.f265897h);
        int iOrdinal = mVar.ordinal();
        if (iOrdinal == 0) {
            bVar = new fz4.b(this.f265892c, this.f265897h, this.f265893d + 48, iH);
        } else if (iOrdinal != 2) {
            bVar = iOrdinal != 3 ? null : new fz4.b(this.f265892c, this.f265897h, 48, iH);
        } else {
            int i16 = iH - this.f265898i;
            String str = this.f265892c;
            long j16 = this.f265897h;
            int i17 = this.f265893d;
            if (i16 <= 0) {
                i16 = 0;
            }
            bVar = new fz4.b(str, j16, i17 + i16, iH);
        }
        this.f265898i = iH;
        return bVar;
    }
}
