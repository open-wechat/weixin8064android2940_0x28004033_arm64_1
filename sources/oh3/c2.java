package oh3;

/* loaded from: classes7.dex */
public class c2 extends ht4.l0 implements mh3.w {

    /* renamed from: d */
    public final ht4.i0 f319639d;

    public c2(ht4.i0 i0Var) {
        super(i0Var, mh3.b0.f304990J, "RecordMessageInfo", null);
        this.f319639d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        mh3.b0 b0Var = (mh3.b0) f0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgStorage", "insert recordMsgInfo localId:%s msgId:%s", Integer.valueOf(b0Var.field_localId), Long.valueOf(b0Var.field_msgId));
        return super.insert(b0Var);
    }

    public void x0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMsgStorage", "delete record msg item, local id %d, result %d", Integer.valueOf(i16), Integer.valueOf(this.f319639d.delete("RecordMessageInfo", "localId=?", new String[]{"" + i16})));
    }
}
