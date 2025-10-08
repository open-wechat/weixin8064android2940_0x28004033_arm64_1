package oi2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f f319965d = new f();

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96811l);
        sb6.append("order-search-history.info");
        String string = sb6.toString();
        r6 r6Var = new r6(string);
        g gVar = g.f319966a;
        byte[] byteArray = g.f319967b.toByteArray();
        if (!w6.k(String.valueOf(r6Var.r()))) {
            w6.v(String.valueOf(r6Var.r()));
        }
        w6.S(string, byteArray);
    }
}
