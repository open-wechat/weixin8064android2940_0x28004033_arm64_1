package u35;

import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.b1;

/* loaded from: classes7.dex */
public final class f extends a {

    /* renamed from: u, reason: collision with root package name */
    public final yi0.a f369718u;

    public f(yi0.a data) {
        o.g(data, "data");
        this.f369718u = data;
        this.f369713e = 2;
    }

    @Override // u35.a
    public Map a() {
        return b1.d(new oh5.l("group_live_id", Long.valueOf(((yi0.d) this.f369718u).field_liveId)));
    }

    @Override // u35.a
    public int c() {
        return 5;
    }

    @Override // c75.c
    public long getItemId() {
        return ((yi0.d) this.f369718u).field_liveId;
    }

    @Override // c75.c
    public int h() {
        return a.f369707p;
    }

    @Override // u35.e
    public int l(Object obj) {
        f other = (f) obj;
        o.g(other, "other");
        return (int) (((yi0.d) this.f369718u).field_timeStamp - ((yi0.d) other.f369718u).field_timeStamp);
    }
}
