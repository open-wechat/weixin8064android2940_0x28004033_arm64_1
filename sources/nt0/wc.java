package nt0;

import com.tencent.mm.pointers.PInt;

/* loaded from: classes9.dex */
public class wc implements com.tencent.mm.sdk.platformtools.k9 {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.k9 f314529a;

    public wc() {
        ed edVar = ed.f314204b;
        ((xc) edVar).reload();
        this.f314529a = edVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.k9
    public Object a(Object obj, PInt pInt) {
        String str = (String) obj;
        boolean zEquals = str.equals("BRAND_Pay");
        com.tencent.mm.sdk.platformtools.k9 k9Var = this.f314529a;
        return (!zEquals || jd.a()) ? (!str.equals("BRAND_Credit_Card") || jd.a()) ? (!str.equals("BRAND_Transfer") || jd.a()) ? (!str.equals("BRAND_Scan_Payment") || jd.a()) ? (!str.equals("BRAND_Balance") || jd.a()) ? (!str.equals("Cards_and_Offers") || jd.a()) ? (!str.equals("BRAND_Wallet") || jd.a()) ? (!str.equals("BRAND_Split_Bill") || jd.a()) ? (!str.equals("BRAND_Movie_Tickets") || jd.a()) ? (!str.equals("BRAND_hongbao") || jd.a()) ? (!str.equals("Webeans_domestic") || jd.a()) ? (str.equals("Webeans_oversesa") && jd.a()) ? (String) ((xc) k9Var).a("Webeans_domestic", pInt) : (String) ((xc) k9Var).a(str, pInt) : (String) ((xc) k9Var).a("Webeans_oversesa", pInt) : (String) ((xc) k9Var).a("BRAND_hongbao_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Movie_Tickets_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Split_Bill_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Wallet_Oversea", pInt) : (String) ((xc) k9Var).a("Cards_and_Offers_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Balance_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Scan_Payment_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Transfer_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Credit_Card_Oversea", pInt) : (String) ((xc) k9Var).a("BRAND_Pay_Oversea", pInt);
    }

    @Override // com.tencent.mm.sdk.platformtools.k9
    public void reload() {
        this.f314529a.reload();
    }
}
