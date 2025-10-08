package hz4;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.a7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.w8;
import com.tencent.mm.ui.chatting.component.tb;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import hx4.r0;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import pz4.l0;

/* loaded from: classes7.dex */
public class r extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f265936h;

    /* renamed from: i, reason: collision with root package name */
    public final String f265937i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265938j;

    /* renamed from: k, reason: collision with root package name */
    public volatile long f265939k;

    /* renamed from: l, reason: collision with root package name */
    public volatile long f265940l;

    /* renamed from: m, reason: collision with root package name */
    public final long f265941m;

    /* renamed from: n, reason: collision with root package name */
    public final long f265942n;

    /* renamed from: o, reason: collision with root package name */
    public int f265943o;

    /* renamed from: p, reason: collision with root package name */
    public int f265944p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f265945q;

    public r(nx4.c cVar, hy4.q qVar) {
        super(cVar, qVar);
        this.f265936h = 0;
        this.f265938j = 0L;
        this.f265939k = 0L;
        this.f265940l = 0L;
        this.f265943o = 0;
        this.f265944p = 0;
        String stringExtra = cVar.f315264l.getStringExtra("key_notify_message_real_username");
        this.f265937i = stringExtra;
        this.f265941m = cVar.f315264l.getLongExtra("biz_click_msg_create_time", 0L);
        this.f265942n = cVar.f315264l.getLongExtra("biz_last_unread_create_time", 0L);
        this.f265945q = l0.f331997a.a();
        m2.j("MicroMsg.ChattingLoader.ChattingSingleNotifyMsgPresenter", "[ChattingSingleNotifyMsgPresenter] talker:%s", stringExtra);
    }

    @Override // hz4.e, hy4.j
    public void c(MMChattingListView mMChattingListView, hy4.p pVar) {
        final int i16;
        super.c(mMChattingListView, pVar);
        hy4.m mVar = pVar.f265745b;
        List list = pVar.f265748e;
        int size = ((LinkedList) pVar.f265746c).size();
        int i17 = pVar.f265749f;
        int i18 = pVar.f265750g;
        Bundle bundle = pVar.f265744a;
        i8 i8Var = (i8) list.get(0);
        i8 i8Var2 = (i8) list.get(list.size() - 1);
        if (i8Var != null) {
            this.f265938j = i8Var.getCreateTime();
        }
        if (i8Var2 != null) {
            this.f265939k = i8Var2.getCreateTime();
        }
        if (this.f265945q && (i16 = this.f265943o) > 0) {
            this.f265943o = 0;
            final hx4.w wVar = (hx4.w) this.f265891b.f315255c.a(hx4.w.class);
            mMChattingListView.getListView().post(new Runnable() { // from class: hz4.r$$a
                @Override // java.lang.Runnable
                public final void run() {
                    com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
                    kVar.R0(kVar.getCount() - i16);
                }
            });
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
            int i19 = this.f265944p;
            if (i19 > i17 || i19 <= 0) {
                this.f265891b.J(false);
            } else {
                mMChattingListView.getListView().post(new s(this, pVar.f265744a, mMChattingListView.getCurCount() - this.f265944p, mMChattingListView));
                this.f265944p = 0;
            }
        } else if (iOrdinal == 4) {
            int i26 = bundle == null ? -1 : bundle.getInt("MSG_POSITION", -1);
            if (i26 != -1) {
                int iMax = Math.max(0, mMChattingListView.getCurCount() - (pVar.f265749f - i26));
                pVar.f265750g = iMax;
                i18 = iMax;
            }
            mMChattingListView.getListView().post(new s(this, pVar.f265744a, i18, mMChattingListView));
        }
        if (mVar != hy4.m.ACTION_ENTER) {
            m2.j("MicroMsg.ChattingLoader.ChattingSingleNotifyMsgPresenter", "[onViewUpdate] mode:%s lastTopMsgCreateTime:%s lastBottomMsgCreateTime:%s loadedCount:%s allCount:%s selection:%s", mVar, Long.valueOf(this.f265938j), Long.valueOf(this.f265939k), Integer.valueOf(size), Integer.valueOf(i17), Integer.valueOf(i18));
            int iO0 = ((w8) n8.b().w()).O0(this.f265937i, 0L, 0L);
            m2.j("MicroMsg.ChattingLoader.ChattingSingleNotifyMsgPresenter", "[isShowTopAll] talker:%s createTime:%s expiredCount:%s", this.f265937i, 0L, Integer.valueOf(iO0));
            mMChattingListView.setIsTopShowAll(i17 - iO0 <= size);
            mMChattingListView.setIsBottomShowAll(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0107  */
    @Override // hz4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public fz4.n d(hy4.m r23, android.os.Bundle r24, hy4.p r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hz4.r.d(hy4.m, android.os.Bundle, hy4.p):fz4.n");
    }
}
