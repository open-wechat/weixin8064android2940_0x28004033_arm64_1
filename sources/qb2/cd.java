package qb2;

import wq4.vj1;
import wq4.wj1;

/* loaded from: classes3.dex */
public final class cd {

    /* renamed from: a */
    public final vj1 f334243a;

    /* renamed from: b */
    public final int f334244b;

    /* renamed from: c */
    public final int f334245c;

    /* renamed from: d */
    public final wj1 f334246d;

    public cd(vj1 vj1Var) {
        com.tencent.mm.protobuf.g byteString;
        this.f334243a = vj1Var;
        this.f334244b = vj1Var != null ? vj1Var.getInteger(1) : 0;
        this.f334245c = vj1Var != null ? vj1Var.getInteger(0) : 0;
        wj1 wj1Var = new wj1();
        byte[] bArrG = (vj1Var == null || (byteString = vj1Var.getByteString(2)) == null) ? null : byteString.g();
        if (bArrG == null) {
            wj1Var = null;
        } else {
            try {
                wj1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        this.f334246d = wj1Var;
    }
}
