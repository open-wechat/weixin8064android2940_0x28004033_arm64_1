package qz;

import bv4.w;
import kotlin.jvm.internal.o;
import rz.n;
import rz.q;

@cv4.b
/* loaded from: classes3.dex */
public final class i extends w implements n, q {
    public boolean aa(String str) {
        return o.b("999", str) || o.b("101", str) || o.b("102", str);
    }

    public void da(int i16) {
        byte[] bytes = String.valueOf(i16).getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        gx1.c.d("hell_live_state_mkv_key", bytes);
    }
}
