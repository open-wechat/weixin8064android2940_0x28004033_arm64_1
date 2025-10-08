package nt0;

/* loaded from: classes7.dex */
public class d implements com.tencent.mm.vfs.b7 {
    public d(e eVar) {
    }

    @Override // com.tencent.mm.vfs.b7
    public boolean a(com.tencent.mm.vfs.r6 r6Var, String str) {
        return str.equals("EnMicroMsg.db") || str.startsWith("EnMicroMsg.dberr") || str.equals("FTS5IndexMicroMsg_encrypt.db");
    }
}
