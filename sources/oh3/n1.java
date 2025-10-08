package oh3;

import gl.d4;

/* loaded from: classes7.dex */
public class n1 implements j0 {

    /* renamed from: a */
    public final /* synthetic */ mh3.y f319779a;

    /* renamed from: b */
    public final /* synthetic */ dm.g f319780b;

    /* renamed from: c */
    public final /* synthetic */ o1 f319781c;

    public n1(o1 o1Var, mh3.y yVar, dm.g gVar) {
        this.f319781c = o1Var;
        this.f319779a = yVar;
        this.f319780b = gVar;
    }

    @Override // oh3.j0
    public void a(String str, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "summersafecdn NetSceneCheckMd5 callback [%d, %d], [%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        o1 o1Var = this.f319781c;
        mh3.y yVar = this.f319779a;
        if (i16 != 4 || i17 != 102) {
            yVar.field_cdnKey = str;
            yVar.field_cdnUrl = this.f319780b.field_fileId;
            ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVar, d4.COL_LOCALID);
            o1Var.f319787d.a();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgCDNService", "summersafecdn NetSceneCheckMd5 MM_ERR_GET_AESKEY_FAILED old status[%d, %d, %d]", Integer.valueOf(yVar.field_status), Integer.valueOf(yVar.field_offset), Integer.valueOf(yVar.field_totalLen));
        yVar.field_offset = 0;
        yVar.field_totalLen = 0;
        yVar.field_status = 0;
        ((t1) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ia()).update(yVar, d4.COL_LOCALID);
        o1Var.f319787d.c(yVar, false);
    }
}
