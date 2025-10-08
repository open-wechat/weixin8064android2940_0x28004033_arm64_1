package hz4;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.component.j3;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import hx4.r0;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import r53.i3;
import rg0.j1;
import sn0.g0;

/* loaded from: classes7.dex */
public class x extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f265961h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f265962i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265963j;

    /* renamed from: k, reason: collision with root package name */
    public volatile long f265964k;

    /* renamed from: l, reason: collision with root package name */
    public final fz4.k f265965l;

    public x(nx4.c cVar, hy4.u uVar) {
        super(cVar, uVar);
        this.f265961h = 0;
        this.f265962i = 0L;
        this.f265963j = 0L;
        this.f265964k = 0L;
        this.f265965l = new v(this);
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        hx4.s sVar;
        super.c(mMChattingListView, pVar);
        hy4.m mVar = pVar.f265745b;
        List list = pVar.f265748e;
        int size = ((LinkedList) pVar.f265746c).size();
        int i16 = pVar.f265749f;
        int i17 = pVar.f265750g;
        Bundle bundle = pVar.f265744a;
        i8 i8Var = (i8) list.get(0);
        i8 i8Var2 = (i8) list.get(list.size() - 1);
        if (i8Var != null) {
            this.f265962i = i8Var.getCreateTime();
        }
        if (i8Var2 != null) {
            this.f265963j = i8Var2.getCreateTime();
        }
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
        } else if (iOrdinal == 3) {
            this.f265891b.J(false);
        } else if (iOrdinal == 4) {
            int i18 = bundle == null ? -1 : bundle.getInt("MSG_POSITION", -1);
            if (i18 != -1) {
                int iMax = Math.max(0, mMChattingListView.getCurCount() - (pVar.f265749f - i18));
                pVar.f265750g = iMax;
                i17 = iMax;
            }
            mMChattingListView.getListView().post(new w(this, bundle, i17, mMChattingListView));
        }
        hy4.m mVar2 = hy4.m.ACTION_ENTER;
        if (mVar != mVar2) {
            m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[onViewUpdate] mode:%s lastTopMsgCreateTime:%s lastBottomMsgCreateTime:%s loadedCount:%s allCount:%s selection:%s", mVar, Long.valueOf(this.f265962i), Long.valueOf(this.f265963j), Integer.valueOf(size), Integer.valueOf(i16), Integer.valueOf(i17));
            String strV = this.f265891b.v();
            long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(strV);
            int iW2 = ((k8) n8.b().v()).W2(strV, 0L, jE0);
            m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s", strV, Long.valueOf(jE0), Integer.valueOf(iW2));
            mMChattingListView.setIsTopShowAll(i16 - iW2 <= size);
            mMChattingListView.setIsBottomShowAll(true);
        }
        if ((mVar == mVar2 || mVar == hy4.m.ACTION_UPDATE) && (sVar = (hx4.s) this.f265891b.f315255c.a(hx4.s.class)) != null) {
            ((j3) sVar).m0(mVar);
        }
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        fz4.n lVar;
        fz4.n lVar2;
        hy4.p pVar2;
        int iW2;
        int iV8 = ((k8) n8.b().v()).V8(this.f265892c);
        int iOrdinal = mVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                int i16 = iV8 - this.f265961h;
                lVar2 = new fz4.l(this.f265892c, (i16 > 0 ? i16 : 0) + this.f265893d, iV8, mVar, this.f265965l);
            } else if (iOrdinal != 3) {
                lVar2 = null;
                if (iOrdinal == 4) {
                    if (bundle == null) {
                        m2.s("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "null == sourceArgs!", null);
                        return null;
                    }
                    if (bundle.getInt("SCENE", 0) == 1) {
                        m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[handlePositionForSearch]", null);
                        String str = this.f265892c;
                        long j16 = bundle.getLong("MSG_ID");
                        String string = bundle.getString("MSG_TALKER");
                        if (TextUtils.isEmpty(string)) {
                            string = str;
                        }
                        boolean z16 = bundle.getBoolean("IS_LOAD_ALL", false);
                        i8 i8VarCh = g0.ch(string, j16);
                        if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
                            m2.s("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "get msg info by id %d error", Long.valueOf(j16));
                            lVar = new fz4.e(str, this.f265962i, this.f265963j);
                        } else {
                            if (!TextUtils.equals(string, str)) {
                                m2.e("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "talker is not same[%s -> %s]", string, str);
                            }
                            long createTime = i8VarCh.getCreateTime();
                            if (createTime < this.f265962i || createTime > this.f265963j) {
                                this.f265962i = createTime;
                                this.f265964k = ((u1) ((i3) j1.s(i3.class))).Ka().A5(str);
                                if (z16) {
                                    this.f265963j = this.f265964k;
                                } else {
                                    this.f265963j = ((k8) n8.b().v()).F3(str, createTime, 48);
                                }
                                if (((k8) n8.b().v()).W2(str, this.f265962i, this.f265963j) < 48) {
                                    this.f265962i = ((k8) n8.b().v()).Fa(str, this.f265962i, 48);
                                    iW2 = ((k8) n8.b().v()).W2(str, this.f265962i, createTime);
                                }
                                pVar2 = pVar;
                                iW2 = iW2;
                            } else {
                                iW2 = ((k8) n8.b().v()).W2(str, this.f265962i, createTime);
                                pVar2 = pVar;
                            }
                            pVar2.f265750g = iW2;
                            lVar = new fz4.e(str, this.f265962i, this.f265963j);
                        }
                    } else if (bundle.getInt("SCENE", 0) == 2) {
                        fz4.k kVar = this.f265965l;
                        hy4.m mVar2 = hy4.m.ACTION_POSITION;
                        int i17 = bundle.getInt("MSG_POSITION");
                        int i18 = iV8 - i17;
                        m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[handlePositionForTongue] totalCount:%s position:%s count:%s", Integer.valueOf(iV8), Integer.valueOf(i17), Integer.valueOf(i18));
                        lVar = new fz4.l(this.f265892c, i18, iV8, mVar2, kVar);
                    }
                }
            } else {
                lVar = new fz4.l(this.f265892c, 16, iV8, mVar, this.f265965l);
            }
            this.f265961h = iV8;
            return lVar2;
        }
        lVar = new fz4.l(this.f265892c, this.f265893d + 48, iV8, mVar, this.f265965l);
        lVar2 = lVar;
        this.f265961h = iV8;
        return lVar2;
    }
}
