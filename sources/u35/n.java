package u35;

import com.tencent.mm.storage.aa;
import com.tencent.mm.storage.i8;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.c1;

/* loaded from: classes7.dex */
public final class n extends a {

    /* renamed from: w */
    public static final m f369730w = new m(null);

    /* renamed from: u */
    public final aa f369731u;

    /* renamed from: v */
    public final i8 f369732v;

    public n(aa record, i8 msgInfo) {
        o.g(record, "record");
        o.g(msgInfo, "msgInfo");
        this.f369731u = record;
        this.f369732v = msgInfo;
    }

    @Override // u35.a
    public Map a() {
        return c1.l(b1.d(new oh5.l("group_msg_top_item_id", Integer.valueOf(this.f369731u.D0()))), f369730w.a(this.f369732v));
    }

    @Override // u35.a
    public int c() {
        return 8;
    }

    @Override // u35.a
    public boolean d(a aVar) {
        n other = (n) aVar;
        o.g(other, "other");
        aa aaVar = this.f369731u;
        int iD0 = aaVar.D0();
        aa aaVar2 = other.f369731u;
        return iD0 == aaVar2.D0() && o.b(aaVar.y0(), aaVar2.y0());
    }

    @Override // c75.c
    public long getItemId() {
        return this.f369731u.D0();
    }

    @Override // c75.c
    public int h() {
        return a.f369703i;
    }

    @Override // u35.e
    public int l(Object obj) {
        n other = (n) obj;
        o.g(other, "other");
        return this.f369731u.D0() - other.f369731u.D0();
    }
}
