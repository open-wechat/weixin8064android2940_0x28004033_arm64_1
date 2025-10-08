package wq4;

import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;

/* loaded from: classes2.dex */
public class tx0 extends com.tencent.mm.protobuf.e implements lo3 {
    public tx0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.c(1, gl.d4.COL_USERNAME, 1, false, null), com.tencent.mm.protobuf.j.c(2, ClientInfoTable.Columns.CLIENTID, 1, false, null), com.tencent.mm.protobuf.j.c(3, "url", 1, false, null), com.tencent.mm.protobuf.j.c(4, "fromApp", 1, false, null), com.tencent.mm.protobuf.j.c(5, "paramJson", 1, false, null), com.tencent.mm.protobuf.j.b(6, "BaseRequest", 8, false, jd.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(5);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(5, jdVar);
        return this;
    }
}
