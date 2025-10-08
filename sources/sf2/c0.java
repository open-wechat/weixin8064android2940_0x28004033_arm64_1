package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.lg2;
import wq4.ss0;
import wq4.us0;

/* loaded from: classes2.dex */
public class c0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final lg2 f355283d;

    /* renamed from: e, reason: collision with root package name */
    public final b32.s1 f355284e;

    public c0(lg2 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f355283d = item;
        FinderContact finderContact = (FinderContact) item.getCustom(3);
        this.f355284e = finderContact != null ? b32.d.h(finderContact, null, false, 3, null) : null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        us0 us0Var;
        us0 us0Var2;
        kotlin.jvm.internal.o.g(obj, "obj");
        if (!(obj instanceof c0)) {
            return -1;
        }
        ss0 ss0Var = (ss0) this.f355283d.getCustom(2);
        long j16 = 0;
        long j17 = (ss0Var == null || (us0Var2 = (us0) ss0Var.getCustom(23)) == null) ? 0L : us0Var2.getLong(2);
        ss0 ss0Var2 = (ss0) ((c0) obj).f355283d.getCustom(2);
        if (ss0Var2 != null && (us0Var = (us0) ss0Var2.getCustom(23)) != null) {
            j16 = us0Var.getLong(2);
        }
        return j17 > j16 ? 1 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        ss0 ss0Var = (ss0) this.f355283d.getCustom(2);
        if (ss0Var != null) {
            return ss0Var.getLong(0);
        }
        return -1L;
    }

    @Override // c75.c
    public int h() {
        return -22;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("collection_info=");
        lg2 lg2Var = this.f355283d;
        ss0 ss0Var = (ss0) lg2Var.getCustom(2);
        sb6.append(ss0Var != null ? ss0Var.toJSON() : null);
        sb6.append(",author_contact=");
        FinderContact finderContact = (FinderContact) lg2Var.getCustom(3);
        sb6.append(finderContact != null ? finderContact.toJSON() : null);
        return sb6.toString();
    }
}
