package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import nt0.kc;
import wq4.q61;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class a0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final q61 f355242d;

    /* renamed from: e, reason: collision with root package name */
    public final b32.s1 f355243e;

    /* renamed from: f, reason: collision with root package name */
    public final long f355244f;

    public a0(q61 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f355242d = item;
        this.f355244f = kc.c();
        FinderContact finderContact = (FinderContact) item.getCustom(3);
        this.f355243e = finderContact != null ? b32.d.h(finderContact, null, false, 3, null) : null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (a0Var.getItemId() == getItemId()) {
                return 0;
            }
            if (this.f355244f > a0Var.f355244f) {
                return 1;
            }
        }
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        ss0 ss0Var = (ss0) this.f355242d.getCustom(2);
        if (ss0Var != null) {
            return ss0Var.getLong(0);
        }
        return -1L;
    }

    @Override // c75.c
    public int h() {
        return 10002;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("time=");
        q61 q61Var = this.f355242d;
        sb6.append(q61Var.getLong(4));
        sb6.append(",collection_info=");
        ss0 ss0Var = (ss0) q61Var.getCustom(2);
        sb6.append(ss0Var != null ? ss0Var.toJSON() : null);
        sb6.append(",author_contact=");
        FinderContact finderContact = (FinderContact) q61Var.getCustom(3);
        sb6.append(finderContact != null ? finderContact.toJSON() : null);
        return sb6.toString();
    }
}
