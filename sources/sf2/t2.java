package sf2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.l02;
import wq4.q62;
import wq4.th1;

/* loaded from: classes.dex */
public final class t2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final int f355603d;

    /* renamed from: e, reason: collision with root package name */
    public final long f355604e;

    /* renamed from: f, reason: collision with root package name */
    public final l02 f355605f;

    public t2(int i16, long j16, l02 wecoinHotInfo) {
        kotlin.jvm.internal.o.g(wecoinHotInfo, "wecoinHotInfo");
        this.f355603d = i16;
        this.f355604e = j16;
        this.f355605f = wecoinHotInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        FinderContact finderContact;
        kotlin.jvm.internal.o.g(obj, "obj");
        String username = null;
        q62 q62Var = obj instanceof q62 ? (q62) obj : null;
        if (q62Var != null) {
            String string = q62Var.getString(0);
            th1 th1Var = (th1) this.f355605f.getCustom(0);
            if (th1Var != null && (finderContact = (FinderContact) th1Var.getCustom(0)) != null) {
                username = finderContact.getUsername();
            }
            if (x8.D0(string, username)) {
                return 0;
            }
        }
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return t2.class.hashCode();
    }
}
