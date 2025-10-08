package hz4;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gu.t0;

/* loaded from: classes7.dex */
public class h extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f265904h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f265905i;

    /* renamed from: j, reason: collision with root package name */
    public volatile long f265906j;

    /* renamed from: k, reason: collision with root package name */
    public volatile long f265907k;

    /* renamed from: l, reason: collision with root package name */
    public volatile long f265908l;

    public h(nx4.c cVar, hy4.u uVar) {
        super(cVar, uVar);
        this.f265904h = 0;
        this.f265905i = 0L;
        this.f265906j = 0L;
        this.f265907k = -1L;
        this.f265908l = 0L;
        this.f265907k = cVar.f315264l.getLongExtra("msg_local_id", -1L);
        this.f265908l = cVar.f315264l.getLongExtra("msg_local_id", -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
    @Override // hz4.e, hy4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.ui.chatting.view.MMChattingListView r27, hy4.p r28) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hz4.h.c(com.tencent.mm.ui.chatting.view.MMChattingListView, hy4.p):void");
    }

    @Override // hz4.e
    public fz4.n d(hy4.m mVar, Bundle bundle, hy4.p pVar) {
        fz4.c cVar;
        int iDa = ((t0) ((iu.i) n0.c(iu.i.class))).da();
        m2.j("MicroMsg.ChattingLoader.ChattingBrandEcsTmplMsgDataPresenter", "ChattingBrandEcsTmplMsgDataPresenter action %s, totalCount:%d", mVar, Integer.valueOf(iDa));
        int iOrdinal = mVar.ordinal();
        if (iOrdinal != 0) {
            cVar = null;
            if (iOrdinal == 2) {
                m2.j("MicroMsg.ChattingLoader.ChattingBrandEcsTmplMsgDataPresenter", "[makeSource] action update", null);
                int i16 = iDa - this.f265904h;
                cVar = new fz4.c(this.f265893d + (i16 > 0 ? i16 : 0), iDa);
            } else if (iOrdinal == 3) {
                m2.j("MicroMsg.ChattingLoader.ChattingBrandEcsTmplMsgDataPresenter", "[makeSource] action enter", null);
                cVar = new fz4.c(Math.max((int) this.f265908l, 16), iDa);
            } else if (iOrdinal == 4) {
                if (bundle == null) {
                    m2.s("MicroMsg.ChattingLoader.ChattingBrandEcsTmplMsgDataPresenter", "null == sourceArgs!", null);
                    return null;
                }
                if (bundle.getInt("SCENE", 0) == 2) {
                    int i17 = bundle.getInt("MSG_POSITION");
                    int i18 = iDa - i17;
                    m2.j("MicroMsg.ChattingLoader.ChattingBrandEcsTmplMsgDataPresenter", "[handlePositionForTongue] totalCount:%s position:%s count:%s", Integer.valueOf(iDa), Integer.valueOf(i17), Integer.valueOf(i18));
                    cVar = new fz4.c(i18, iDa);
                }
            }
        } else {
            cVar = new fz4.c(this.f265893d + 48, iDa);
        }
        this.f265904h = iDa;
        return cVar;
    }
}
