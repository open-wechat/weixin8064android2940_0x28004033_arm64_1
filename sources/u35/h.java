package u35;

import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import wq4.ft6;

/* loaded from: classes7.dex */
public final class h extends a {

    /* renamed from: u, reason: collision with root package name */
    public final ft6 f369721u;

    public h(ft6 record, i8 msgInfo) {
        o.g(record, "record");
        o.g(msgInfo, "msgInfo");
        this.f369721u = record;
    }

    @Override // u35.a
    public int c() {
        return 9;
    }

    @Override // u35.a
    public boolean d(a aVar) {
        h other = (h) aVar;
        o.g(other, "other");
        return o.b(this.f369721u.f399372d, other.f369721u.f399372d);
    }

    @Override // c75.c
    public long getItemId() {
        String msg_svrId = this.f369721u.f399372d;
        o.f(msg_svrId, "msg_svrId");
        return Long.parseLong(msg_svrId);
    }

    @Override // c75.c
    public int h() {
        return a.f369702h;
    }

    @Override // u35.e
    public int l(Object obj) {
        h other = (h) obj;
        o.g(other, "other");
        return 0;
    }
}
