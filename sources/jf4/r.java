package jf4;

import java.util.HashMap;

/* loaded from: classes6.dex */
public class r extends com.tencent.mm.wallet_core.tenpay.model.o {
    public r() {
        setRequestData(new HashMap());
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1631;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1631;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/queryuserwallet";
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ba A[SYNTHETIC] */
    @Override // com.tencent.mm.wallet_core.model.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r7, java.lang.String r8, org.json.JSONObject r9) {
        /*
            r6 = this;
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "errCode is : "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "MicroMsg.NetSceneQueryUserWallet"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r1)
            if (r7 != 0) goto Lca
            java.lang.Class<pb0.a3> r7 = pb0.a3.class
            bv4.m r8 = bv4.n0.c(r7)
            pb0.a3 r8 = (pb0.a3) r8
            uf4.g r8 = r8.Pa()
            ht4.i0 r8 = r8.f372647d
            java.lang.String r2 = "WalletKindInfo"
            java.lang.String r3 = "delete from WalletKindInfo"
            r8.i(r2, r3)
            if (r9 == 0) goto Lc4
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "resp json "
            r8.<init>(r2)
            java.lang.String r2 = r9.toString()
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r1)
            java.lang.String r8 = "UserWalletInfoList"
            org.json.JSONArray r8 = r9.optJSONArray(r8)
            if (r8 == 0) goto Lbd
            int r9 = r8.length()
            r0 = 0
        L50:
            if (r0 >= r9) goto Lca
            org.json.JSONObject r2 = r8.optJSONObject(r0)
            java.lang.String r3 = "MicroMsg.WalletKindInfo"
            if (r2 != 0) goto L61
            java.lang.String r2 = "json is null"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r1)
        L5f:
            r4 = r1
            goto Lab
        L61:
            rf4.j1 r4 = new rf4.j1
            r4.<init>()
            java.lang.String r5 = "wallet_tpa_country"
            java.lang.String r5 = r2.optString(r5)
            r4.field_wallet_tpa_country = r5
            java.lang.String r5 = "wallet_name"
            java.lang.String r5 = r2.optString(r5)
            r4.field_wallet_name = r5
            java.lang.String r5 = "wallet_selected"
            int r5 = r2.optInt(r5)
            r4.field_wallet_selected = r5
            java.lang.String r5 = "wallet_type"
            int r5 = r2.optInt(r5)
            r4.field_wallet_type = r5
            java.lang.String r5 = "wallet_balance"
            int r5 = r2.optInt(r5)
            r4.field_wallet_balance = r5
            java.lang.String r5 = "wallet_tpa_country_mask"
            int r2 = r2.optInt(r5)
            r4.field_wallet_tpa_country_mask = r2
            java.lang.String r2 = r4.field_wallet_tpa_country
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto Lab
            java.lang.String r2 = "wallet_id is illegal"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r1)
            goto L5f
        Lab:
            if (r4 == 0) goto Lba
            bv4.m r2 = bv4.n0.c(r7)
            pb0.a3 r2 = (pb0.a3) r2
            uf4.g r2 = r2.Pa()
            r2.insert(r4)
        Lba:
            int r0 = r0 + 1
            goto L50
        Lbd:
            java.lang.String r7 = "wallet array is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r1)
            goto Lca
        Lc4:
            java.lang.String r7 = "response json is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r7, r1)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jf4.r.onGYNetEnd(int, java.lang.String, org.json.JSONObject):void");
    }
}
