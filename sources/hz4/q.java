package hz4;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.component.j3;
import com.tencent.mm.ui.chatting.component.k6;
import com.tencent.mm.ui.chatting.component.l6;
import com.tencent.mm.ui.chatting.component.q6;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import hx4.a0;
import hx4.n1;
import hx4.r0;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import pz4.l0;
import r53.i3;
import rg0.j1;
import sn0.g0;

/* loaded from: classes7.dex */
public class q extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f265930h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f265931i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265932j;

    /* renamed from: k, reason: collision with root package name */
    public volatile long f265933k;

    /* renamed from: l, reason: collision with root package name */
    public final q6 f265934l;

    /* renamed from: m, reason: collision with root package name */
    public final fz4.f f265935m;

    public q(nx4.c cVar, hy4.u uVar) {
        super(cVar, uVar);
        this.f265930h = 0;
        this.f265931i = 0L;
        this.f265932j = 0L;
        this.f265933k = 0L;
        this.f265935m = new o(this);
        if (l0.f331997a.a()) {
            this.f265934l = new q6(cVar);
        }
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        boolean z16;
        hx4.s sVar;
        boolean z17;
        int i16;
        int i17;
        int i18;
        super.c(mMChattingListView, pVar);
        hy4.m mVar = pVar.f265745b;
        List list = pVar.f265748e;
        int size = ((LinkedList) pVar.f265746c).size();
        int i19 = pVar.f265749f;
        int iMax = pVar.f265750g;
        Bundle bundle = pVar.f265744a;
        i8 i8Var = (i8) list.get(0);
        i8 i8Var2 = (i8) list.get(list.size() - 1);
        if (i8Var != null) {
            this.f265931i = i8Var.getCreateTime();
        }
        if (i8Var2 != null) {
            this.f265932j = i8Var2.getCreateTime();
        }
        boolean zA = l0.f331997a.a();
        hy4.m mVar2 = hy4.m.ACTION_ENTER;
        hy4.m mVar3 = hy4.m.ACTION_UPDATE;
        if (zA && (mVar3.equals(mVar) || mVar2.equals(mVar))) {
            n1 n1VarJ0 = ((l6) ((a0) this.f265891b.f315255c.a(a0.class))).j0();
            if (n1VarJ0 != null) {
                k6 k6Var = (k6) n1VarJ0;
                synchronized (k6Var.f187643a) {
                    i18 = k6Var.f187645c;
                }
            } else {
                i18 = 0;
            }
            int curCount = mMChattingListView.getCurCount() - i18;
            boolean z18 = n1VarJ0 != null && ((k6) n1VarJ0).f187646d;
            if (curCount > -1 && curCount < mMChattingListView.getCurCount() && i18 > 0 && !z18) {
                ((k6) n1VarJ0).f187646d = true;
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f265891b.f315255c.a(hx4.w.class))).R0(curCount);
            }
        }
        int iOrdinal = mVar.ordinal();
        if (iOrdinal == 0) {
            mMChattingListView.d(false);
            z16 = false;
            a7.b(mMChattingListView.getListView(), (mMChattingListView.getCurCount() - mMChattingListView.getPreCount()) + 1, ((tb) ((r0) this.f265891b.f315255c.a(r0.class))).n0() + mMChattingListView.getTopHeight(), false, false);
            int curCount2 = mMChattingListView.getCurCount() - mMChattingListView.getPreCount();
            if (curCount2 > 0) {
                ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f265891b.f315255c.a(hx4.w.class))).D0(curCount2);
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal == 3) {
                z17 = false;
                this.f265891b.J(false);
            } else if (iOrdinal != 4) {
                z17 = false;
            } else {
                if (bundle == null) {
                    i17 = -1;
                    i16 = -1;
                } else {
                    i16 = -1;
                    i17 = bundle.getInt("MSG_POSITION", -1);
                }
                if (i17 != i16) {
                    int curCount3 = mMChattingListView.getCurCount() - (pVar.f265749f - i17);
                    z17 = false;
                    iMax = Math.max(0, curCount3);
                    pVar.f265750g = iMax;
                } else {
                    z17 = false;
                }
                mMChattingListView.getListView().post(new p(this, bundle, iMax, mMChattingListView));
            }
            z16 = z17;
        } else {
            mMChattingListView.c(false);
            a7.b(mMChattingListView.getListView(), mMChattingListView.getPreCount() + 1, (mMChattingListView.getListView().getHeight() - ((tb) ((r0) this.f265891b.f315255c.a(r0.class))).n0()) - mMChattingListView.getBottomHeight(), false, false);
            z16 = false;
        }
        if (mVar != mVar2) {
            m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[onViewUpdate] mode:%s lastTopMsgCreateTime:%s lastBottomMsgCreateTime:%s loadedCount:%s allCount:%s selection:%s", mVar, Long.valueOf(this.f265931i), Long.valueOf(this.f265932j), Integer.valueOf(size), Integer.valueOf(i19), Integer.valueOf(iMax));
            String strV = this.f265891b.v();
            long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(strV);
            int iW2 = ((k8) n8.b().v()).W2(strV, 0L, jE0);
            m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s", strV, Long.valueOf(jE0), Integer.valueOf(iW2));
            if (i19 - iW2 <= size) {
                z16 = true;
            }
            mMChattingListView.setIsTopShowAll(z16);
            mMChattingListView.setIsBottomShowAll(true);
        }
        if ((mVar == mVar2 || mVar == mVar3) && (sVar = (hx4.s) this.f265891b.f315255c.a(hx4.s.class)) != null) {
            ((j3) sVar).m0(mVar);
        }
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        int i16;
        fz4.n nVarH;
        n1 n1VarJ0;
        fz4.e eVar;
        hy4.p pVar2;
        int iW2;
        final q6 q6Var;
        int i17;
        int i18;
        int iV8 = ((k8) n8.b().v()).V8(this.f265892c);
        boolean zEquals = hy4.m.ACTION_ENTER.equals(mVar);
        if (zEquals) {
            j1.i();
            w55.i.a(j1.u().f345459f);
        }
        if (!l0.f331997a.a() || (q6Var = this.f265934l) == null) {
            i16 = iV8;
        } else {
            if (zEquals) {
                BaseChattingUIFragment baseChattingUIFragment = this.f265891b.f315264l;
                final String str = this.f265892c;
                synchronized (q6Var.f187989a) {
                    q6Var.f187991c = false;
                    q6Var.f187990b = false;
                }
                k6 k6Var = (k6) q6Var.f187994f;
                k6Var.f187647e = 0L;
                k6Var.f187645c = 0;
                k6Var.f187644b = 0;
                if (baseChattingUIFragment != null) {
                    if (!TextUtils.isEmpty(str)) {
                        ((k6) q6Var.f187994f).a(str);
                    }
                    q6Var.c().D3(baseChattingUIFragment, new kt4.a() { // from class: com.tencent.mm.ui.chatting.component.q6$$a
                        @Override // at4.a
                        public final void onChanged(Object obj) {
                            int i19;
                            HashMap map;
                            q6 q6Var2 = q6Var;
                            String str2 = str;
                            kt4.c cVar = (kt4.c) obj;
                            q6Var2.getClass();
                            com.tencent.mm.sdk.platformtools.m2.j("ChattingServiceNotifyGroupHelper", "storage event " + cVar.f294025a, null);
                            synchronized (q6Var2.f187989a) {
                                q6Var2.f187990b = false;
                                q6Var2.f187991c = false;
                            }
                            if (!kt4.b.f294019b.equals(cVar.f294025a)) {
                                q6Var2.a(str2);
                                return;
                            }
                            if (!kt4.b.f294023f.equals(cVar.f294025a) || (map = cVar.f294029e) == null || map.isEmpty()) {
                                return;
                            }
                            Collection collectionValues = map.values();
                            if (collectionValues.isEmpty()) {
                                return;
                            }
                            for (Object obj2 : collectionValues.toArray()) {
                                if (obj2 instanceof kt4.c) {
                                    if (!kt4.b.f294019b.equals(((kt4.c) r2).f294025a)) {
                                        q6Var2.a(str2);
                                        return;
                                    }
                                }
                            }
                        }
                    });
                }
            }
            q6 q6Var2 = this.f265934l;
            String str2 = this.f265892c;
            if (mVar.equals(hy4.m.ACTION_UPDATE)) {
                synchronized (q6Var2.f187989a) {
                    q6Var2.f187991c = false;
                    q6Var2.f187990b = false;
                }
                q6Var2.a(str2);
            }
            if (q6Var2.f187990b) {
                i17 = q6Var2.f187993e;
            } else {
                try {
                    q6Var2.f187993e = q6Var2.c().L3();
                    q6Var2.f187990b = true;
                } catch (Exception unused) {
                    q6Var2.f187990b = false;
                }
                i17 = q6Var2.f187993e;
            }
            int i19 = iV8 - i17;
            if (q6Var2.f187991c) {
                i18 = q6Var2.f187992d;
            } else {
                try {
                    q6Var2.f187992d = q6Var2.c().M3();
                    q6Var2.f187991c = true;
                } catch (Exception unused2) {
                    q6Var2.f187991c = false;
                }
                i18 = q6Var2.f187992d;
            }
            i16 = i19 + i18;
        }
        int iOrdinal = mVar.ordinal();
        if (iOrdinal == 0) {
            nVarH = h(this.f265892c, this.f265893d + 48, i16, mVar);
        } else if (iOrdinal == 2) {
            int i26 = i16 - this.f265930h;
            nVarH = h(this.f265892c, this.f265893d + (i26 > 0 ? i26 : 0), i16, mVar);
        } else if (iOrdinal != 3) {
            nVarH = null;
            if (iOrdinal == 4) {
                if (bundle == null) {
                    m2.s("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "null == sourceArgs!", null);
                    return null;
                }
                if (bundle.getInt("SCENE", 0) == 1) {
                    m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[handlePositionForSearch]", null);
                    String str3 = this.f265892c;
                    long j16 = bundle.getLong("MSG_ID");
                    String string = bundle.getString("MSG_TALKER");
                    if (TextUtils.isEmpty(string)) {
                        string = str3;
                    }
                    boolean z16 = bundle.getBoolean("IS_LOAD_ALL", false);
                    i8 i8VarCh = g0.ch(string, j16);
                    if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
                        m2.s("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "get msg info by id %d error", Long.valueOf(j16));
                        eVar = new fz4.e(str3, this.f265931i, this.f265932j);
                    } else {
                        if (!TextUtils.equals(string, str3)) {
                            m2.e("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "talker is not same[%s -> %s]", string, str3);
                        }
                        long createTime = i8VarCh.getCreateTime();
                        if (createTime < this.f265931i || createTime > this.f265932j) {
                            this.f265931i = createTime;
                            this.f265933k = ((u1) ((i3) j1.s(i3.class))).Ka().A5(str3);
                            if (z16) {
                                this.f265932j = this.f265933k;
                            } else {
                                this.f265932j = ((k8) n8.b().v()).F3(str3, createTime, 48);
                            }
                            if (((k8) n8.b().v()).W2(str3, this.f265931i, this.f265932j) < 48) {
                                this.f265931i = ((k8) n8.b().v()).Fa(str3, this.f265931i, 48);
                                iW2 = ((k8) n8.b().v()).W2(str3, this.f265931i, createTime);
                            }
                            pVar2 = pVar;
                            iW2 = iW2;
                        } else {
                            iW2 = ((k8) n8.b().v()).W2(str3, this.f265931i, createTime);
                            pVar2 = pVar;
                        }
                        pVar2.f265750g = iW2;
                        eVar = new fz4.e(str3, this.f265931i, this.f265932j);
                    }
                    nVarH = eVar;
                } else if (bundle.getInt("SCENE", 0) == 2) {
                    hy4.m mVar2 = hy4.m.ACTION_POSITION;
                    int i27 = bundle.getInt("MSG_POSITION");
                    int i28 = i16 - i27;
                    if (l0.f331997a.a() && (n1VarJ0 = ((l6) ((a0) this.f265891b.f315255c.a(a0.class))).j0()) != null) {
                        i28 = iV8 - i27;
                        k6 k6Var2 = (k6) n1VarJ0;
                        if (i28 > 0) {
                            if (i28 <= k6Var2.f187644b) {
                                synchronized (k6Var2.f187643a) {
                                    iW2 = k6Var2.f187645c;
                                }
                            } else {
                                iW2 = i28;
                            }
                        }
                        bundle.putInt("MSG_POSITION", i16 - iW2);
                    }
                    m2.j("MicroMsg.ChattingLoader.ChattingServiceNotifyDataPresenter", "[handlePositionForTongue] totalCount:%s position:%s count:%s", Integer.valueOf(i16), Integer.valueOf(i27), Integer.valueOf(i28));
                    nVarH = h(this.f265892c, i28, i16, mVar2);
                }
            }
        } else {
            nVarH = h(this.f265892c, 16, i16, mVar);
        }
        this.f265930h = i16;
        return nVarH;
    }

    public final fz4.n h(String str, int i16, int i17, hy4.m mVar) {
        return l0.f331997a.a() ? new fz4.h(str, i16, i17, mVar, this.f265934l) : new fz4.g(str, i16, i17, mVar, this.f265935m);
    }
}
