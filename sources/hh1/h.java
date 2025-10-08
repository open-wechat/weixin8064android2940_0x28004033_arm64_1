package hh1;

import com.tencent.mm.storage.d3;
import wk5.i0;
import wk5.n0;

/* loaded from: classes7.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f261623d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        if (!n0.z(username, ',', false, 2, null) && !d3.Q3(username) && !i0.l(username, "@stranger", false)) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
