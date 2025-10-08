package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.uw3;

/* loaded from: classes13.dex */
public class g0 implements rw4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f350929a;

    public g0(m0 m0Var) {
        this.f350929a = m0Var;
    }

    @Override // rw4.e
    public int a() {
        return this.f350929a.getCount();
    }

    @Override // rw4.e
    public String b(int i16) {
        if (i16 >= 0) {
            m0 m0Var = this.f350929a;
            if (i16 < m0Var.getCount()) {
                uw3 uw3Var = (uw3) m0Var.f350962e.get(i16);
                if (uw3Var == null) {
                    return null;
                }
                return uw3Var.f412036e;
            }
        }
        m2.e("MicroMsg.FriendAdapter", "pos is invalid", null);
        return null;
    }
}
