package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class vn extends a0 {

    /* renamed from: s */
    public nx4.c f192905s;

    /* renamed from: t */
    public com.tencent.mm.pluginsdk.ui.tools.m3 f192906t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.w1);
        un unVar = new un(this);
        unVar.a(ziVar);
        ziVar.setTag(unVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        menuItem.getItemId();
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        g4Var.c(((gt) view.getTag()).c(), 100, 0, this.f192905s.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N(android.view.View r12, nx4.c r13, com.tencent.mm.storage.i8 r14) {
        /*
            r11 = this;
            java.lang.String r12 = r14.X1()
            rn0.q r14 = rn0.q.u(r12)
            r0 = 0
            r1 = 0
            if (r14 != 0) goto L14
            java.lang.String r12 = "MicroMsg.ChattingItemHardDeviceMsg"
            java.lang.String r13 = "onItemClick, content is null."
            com.tencent.mm.sdk.platformtools.m2.j(r12, r13, r1)
            return r0
        L14:
            java.lang.String r2 = r14.f347439j
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            r3 = 1
            if (r2 != 0) goto L36
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            java.lang.String r0 = "rawUrl"
            java.lang.String r14 = r14.f347439j
            r12.putExtra(r0, r14)
            android.app.Activity r13 = r13.g()
            java.lang.String r14 = "webview"
            java.lang.String r0 = ".ui.tools.WebViewUI"
            oq4.l.j(r13, r14, r0, r12, r1)
            return r3
        L36:
            java.lang.String r2 = r14.f347456n0
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            java.lang.String r4 = "exdevice"
            if (r2 != 0) goto La1
            int r2 = r14.C0
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = (long) r2
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r9
            long r5 = r5 - r7
            r7 = 2592000000(0x9a7ec800, double:1.280618154E-314)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L55
            r0 = r3
        L55:
            if (r0 != 0) goto La1
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r2 = "key_rank_info"
            r0.putExtra(r2, r12)
            java.lang.String r12 = "key_rank_title"
            java.lang.String r2 = r14.f347500y0
            r0.putExtra(r12, r2)
            java.lang.String r12 = "key_champion_info"
            java.lang.String r2 = r14.f347504z0
            r0.putExtra(r12, r2)
            java.lang.String r12 = "key_champion_coverimg"
            java.lang.String r2 = r14.f347504z0
            r0.putExtra(r12, r2)
            java.lang.String r12 = "rank_id"
            java.lang.String r2 = r14.f347456n0
            r0.putExtra(r12, r2)
            java.lang.String r12 = "app_username"
            java.lang.String r2 = r14.G
            r0.putExtra(r12, r2)
            java.lang.String r12 = "device_type"
            int r2 = r14.B0
            r0.putExtra(r12, r2)
            java.lang.String r12 = "key_champioin_username"
            java.lang.String r14 = r14.f347496x0
            r0.putExtra(r12, r14)
            android.app.Activity r12 = r13.g()
            java.lang.String r13 = ".ui.ExdeviceRankInfoUI"
            oq4.l.j(r12, r4, r13, r0, r1)
            r12 = 28
            m14.g.a(r12)
            goto Laa
        La1:
            android.app.Activity r12 = r13.g()
            java.lang.String r13 = ".ui.ExdeviceExpireUI"
            oq4.l.h(r12, r4, r13)
        Laa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.vn.N(android.view.View, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    public final boolean Z(int i16, String str) throws NumberFormatException {
        long j16;
        if (TextUtils.isEmpty(str)) {
            j16 = 86400000;
        } else {
            try {
                j16 = Long.parseLong(str);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemHardDeviceMsg", "isOverDue:%s,%s", e16, str);
            }
        }
        return (((long) i16) * 1000) + (j16 * 1000) < nt0.kc.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03d2  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 r27, nx4.c r28, com.tencent.mm.storage.i8 r29, java.lang.String r30) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.vn.j(com.tencent.mm.ui.chatting.viewitems.g0, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }
}
