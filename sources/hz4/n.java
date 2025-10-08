package hz4;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import hx4.r0;
import nt0.n8;
import r53.i3;
import rg0.j1;
import sn0.g0;

/* loaded from: classes7.dex */
public class n extends e {

    /* renamed from: h, reason: collision with root package name */
    public volatile long f265920h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f265921i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265922j;

    /* renamed from: k, reason: collision with root package name */
    public final String f265923k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f265924l;

    public n(nx4.c cVar, hy4.q qVar) {
        super(cVar, qVar);
        this.f265920h = 0L;
        this.f265921i = 0L;
        this.f265922j = 0L;
        String strV = cVar.v();
        this.f265923k = strV;
        m2.j("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "[ChattingSearchDataPresenter] talker:%s", strV);
    }

    @Override // hz4.e, hz4.z
    public void a(hy4.m mVar, boolean z16, Bundle bundle) {
        if (bundle == null && mVar == hy4.m.ACTION_ENTER) {
            m2.s("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "[onLoad] sourceArgs is null!", null);
        } else {
            super.a(mVar, z16, bundle);
        }
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        super.c(mMChattingListView, pVar);
        hy4.m mVar = pVar.f265745b;
        int i16 = pVar.f265750g;
        mMChattingListView.getListView().setTranscriptMode(0);
        int iOrdinal = mVar.ordinal();
        if (iOrdinal == 0) {
            mMChattingListView.d(false);
            a7.b(mMChattingListView.getListView(), (mMChattingListView.getCurCount() - mMChattingListView.getPreCount()) + 1, ((tb) ((r0) this.f265891b.f315255c.a(r0.class))).n0() + mMChattingListView.getTopHeight(), false, false);
            int curCount = mMChattingListView.getCurCount() - mMChattingListView.getPreCount();
            if (curCount > 0) {
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f265891b.f315255c.a(hx4.w.class))).D0(curCount);
            }
        } else if (iOrdinal == 1) {
            mMChattingListView.c(false);
            a7.b(mMChattingListView.getListView(), mMChattingListView.getPreCount() + 1, (mMChattingListView.getListView().getHeight() - ((tb) ((r0) this.f265891b.f315255c.a(r0.class))).n0()) - mMChattingListView.getBottomHeight(), false, false);
        } else if ((iOrdinal == 3 || iOrdinal == 4) && i16 >= 0) {
            boolean z16 = pVar.f265744a.getBoolean("IS_HIGHLIGHT_ITEM", false);
            boolean zBooleanValue = this.f265891b.f315264l.getBooleanExtra("need_hight_item", false).booleanValue();
            int intExtra = this.f265891b.f315264l.getIntExtra("SELECTION_TOP_OFFSET", 0);
            g(i16, false, intExtra, false);
            if (z16 || zBooleanValue) {
                e(mMChattingListView, i16, this.f265891b.f315264l.getLongExtra("msg_local_id", -1L), false, intExtra, false);
            }
        }
        if (this.f265891b.n() == pVar.f265747d - 1) {
            mMChattingListView.getListView().setTranscriptMode(1);
        }
        mMChattingListView.setBottomViewVisible(true);
        long jI3 = ((u1) ((i3) j1.s(i3.class))).Ka().I3(this.f265923k);
        m2.j("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "[isShowTopAll] firstMsgCreateTime:%s lastTopMsgCreateTime:%s", Long.valueOf(jI3), Long.valueOf(this.f265920h));
        mMChattingListView.setIsTopShowAll(this.f265920h <= jI3);
        mMChattingListView.setIsBottomShowAll(this.f265921i >= this.f265922j);
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        int iMax;
        int iW2;
        int iOrdinal = mVar.ordinal();
        int i16 = 0;
        if (iOrdinal == 0) {
            long jFa = ((k8) n8.b().v()).Fa(this.f265923k, this.f265920h, 48);
            int iMax2 = Math.max(0, ((k8) n8.b().v()).W2(this.f265923k, jFa, this.f265920h) - 1);
            this.f265920h = jFa;
            iMax = 0;
            i16 = iMax2;
        } else if (iOrdinal == 1) {
            long jF3 = ((k8) n8.b().v()).F3(this.f265923k, this.f265921i, 48);
            int iMax3 = Math.max(0, ((k8) n8.b().v()).W2(this.f265923k, this.f265921i, jF3) - 1);
            this.f265921i = jF3;
            iMax = iMax3;
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3 || iOrdinal == 4) {
                if (bundle == null) {
                    m2.s("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "[handleEnter] sourceArgs is null!", null);
                } else {
                    long j16 = bundle.getLong("MSG_ID");
                    String string = bundle.getString("MSG_TALKER");
                    this.f265924l = bundle.getBoolean("IS_LOAD_ALL", false);
                    i8 i8VarCh = g0.ch(string, j16);
                    if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
                        m2.s("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "get msg info by id %d error", Long.valueOf(j16));
                    } else {
                        if (!TextUtils.equals(string, this.f265923k)) {
                            m2.e("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "talker is not same[%s -> %s]", string, this.f265923k);
                        }
                        long createTime = i8VarCh.getCreateTime();
                        if (createTime < this.f265920h || createTime > this.f265921i) {
                            this.f265920h = createTime;
                            this.f265922j = ((u1) ((i3) j1.s(i3.class))).Ka().A5(this.f265923k);
                            if (this.f265924l) {
                                this.f265921i = this.f265922j;
                            } else {
                                this.f265921i = ((k8) n8.b().v()).F3(this.f265923k, createTime, 48);
                            }
                            if (((k8) n8.b().v()).W2(this.f265923k, this.f265920h, this.f265921i) < 48) {
                                this.f265920h = ((k8) n8.b().v()).Fa(this.f265923k, this.f265920h, 48);
                                iW2 = ((k8) n8.b().v()).W2(this.f265923k, this.f265920h, createTime);
                            } else {
                                iW2 = 1;
                            }
                        } else {
                            iW2 = ((k8) n8.b().v()).W2(this.f265923k, this.f265920h, createTime);
                        }
                        pVar.f265750g = (iW2 - 1) + this.f265891b.m();
                    }
                }
            }
            iMax = 0;
        } else {
            i8 i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(this.f265923k);
            this.f265922j = i8VarB6.getCreateTime();
            iMax = Math.max(0, ((k8) n8.b().v()).W2(this.f265923k, this.f265921i, this.f265922j) - 1);
            if (this.f265924l || iMax <= 480) {
                this.f265921i = this.f265922j;
            } else if (i8VarB6.J0() == 1 && this.f265922j != i8VarB6.getCreateTime()) {
                this.f265922j = i8VarB6.getCreateTime();
                this.f265920h = ((k8) n8.b().v()).Fa(this.f265923k, this.f265920h, 48);
                this.f265921i = this.f265922j;
            }
        }
        m2.j("MicroMsg.ChattingLoader.ChattingSearchDataPresenter", "mode[%s] query topCreateTime[%d] downCreateTime[%d], lastCreateTime[%d], topInc[%d], bottomInc[%d]", mVar, Long.valueOf(this.f265920h), Long.valueOf(this.f265921i), Long.valueOf(this.f265922j), Integer.valueOf(i16), Integer.valueOf(iMax));
        return new fz4.e(this.f265892c, this.f265920h, this.f265921i);
    }
}
