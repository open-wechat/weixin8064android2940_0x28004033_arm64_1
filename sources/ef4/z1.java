package ef4;

import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView;
import java.util.LinkedList;
import tw4.t4;

/* loaded from: classes6.dex */
public final class z1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f221130d;

    /* renamed from: e */
    public final /* synthetic */ WeCoinIncomeDetailView f221131e;

    public z1(LinkedList linkedList, WeCoinIncomeDetailView weCoinIncomeDetailView) {
        this.f221130d = linkedList;
        this.f221131e = weCoinIncomeDetailView;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ab  */
    @Override // tw4.t4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMMMenuItemSelected(android.view.MenuItem r11, int r12) {
        /*
            r10 = this;
            java.util.LinkedList r11 = r10.f221130d
            java.lang.Object r11 = ph5.n0.Y(r11, r12)
            wq4.fz3 r11 = (wq4.fz3) r11
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "select encash, index:"
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r12 = ", bizEncashItem:"
            r0.append(r12)
            r12 = 0
            r1 = 0
            if (r11 == 0) goto L25
            int r2 = r11.getInteger(r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L26
        L25:
            r2 = r1
        L26:
            r0.append(r2)
            java.lang.String r2 = ", "
            r0.append(r2)
            r3 = 1
            if (r11 == 0) goto L36
            java.lang.String r4 = r11.getString(r3)
            goto L37
        L36:
            r4 = r1
        L37:
            r0.append(r4)
            r0.append(r2)
            r2 = 4
            if (r11 == 0) goto L47
            com.tencent.mm.protobuf.f r4 = r11.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r4 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r4
            goto L48
        L47:
            r4 = r1
        L48:
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "MicroMsg.WeCoinIncomeDetailView"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r1)
            if (r11 == 0) goto L5e
            int r0 = r11.getInteger(r12)
            if (r0 != r3) goto L5e
            r0 = r3
            goto L5f
        L5e:
            r0 = r12
        L5f:
            if (r0 == 0) goto L7a
            com.tencent.mm.protobuf.f r0 = r11.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r0
            if (r0 != 0) goto L78
            com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView r0 = r10.f221131e
            df4.s r0 = r0.f169160t
            if (r0 == 0) goto L72
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = r0.f211058r
            goto L78
        L72:
            java.lang.String r11 = "mViewModel"
            kotlin.jvm.internal.o.o(r11)
            throw r1
        L78:
            r5 = r0
            goto L84
        L7a:
            if (r11 == 0) goto L83
            com.tencent.mm.protobuf.f r0 = r11.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r0
            goto L78
        L83:
            r5 = r1
        L84:
            com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView r4 = r10.f221131e
            if (r11 == 0) goto L8e
            r0 = 2
            long r6 = r11.getLong(r0)
            goto L90
        L8e:
            r6 = 0
        L90:
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            if (r11 == 0) goto L9a
            int r12 = r11.getInteger(r12)
        L9a:
            r7 = r12
            if (r11 == 0) goto La1
            java.lang.String r1 = r11.getString(r3)
        La1:
            r8 = r1
            if (r11 == 0) goto Lab
            r12 = 3
            java.lang.String r11 = r11.getString(r12)
            if (r11 != 0) goto Lad
        Lab:
            java.lang.String r11 = ""
        Lad:
            r9 = r11
            int r11 = com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinIncomeDetailView.F
            r4.N6(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ef4.z1.onMMMenuItemSelected(android.view.MenuItem, int):void");
    }
}
