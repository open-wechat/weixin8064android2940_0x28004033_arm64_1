package m73;

import com.tencent.mm.sdk.platformtools.m2;
import gl.x7;
import ht4.e0;

/* loaded from: classes7.dex */
public class b extends x7 {

    /* renamed from: x */
    public static final e0 f303023x = x7.initAutoDBInfo(b.class);

    public Object clone() {
        b bVar = new b();
        try {
            bVar.systemRowid = this.systemRowid;
            bVar.field_msgId = this.field_msgId;
            bVar.field_msgSvrId = this.field_msgSvrId;
            bVar.field_quotedMsgId = this.field_quotedMsgId;
            bVar.field_quotedMsgSvrId = this.field_quotedMsgSvrId;
            bVar.field_status = this.field_status;
            bVar.field_quotedMsgTalker = this.field_quotedMsgTalker;
        } catch (Exception e16) {
            m2.j("MicroMsg.msgquote.MsgQute", "clone() Exception:%s %s", e16.getClass(), e16.getMessage());
        }
        return bVar;
    }

    @Override // gl.x7, ht4.f0
    public e0 getDBInfo() {
        return f303023x;
    }

    public String toString() {
        return "MsgQute{field_msgId=" + this.field_msgId + ", field_msgSvrId=" + this.field_msgSvrId + ", field_quotedMsgId=" + this.field_quotedMsgId + ", field_quotedMsgSvrId=" + this.field_quotedMsgSvrId + ", field_status=" + this.field_status + ", systemRowid=" + this.systemRowid + ", field_quotedMsgTalker=" + this.field_quotedMsgTalker + '}';
    }
}
