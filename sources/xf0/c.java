package xf0;

import com.tencent.mm.network.h2;

/* loaded from: classes8.dex */
public abstract class c {
    public static void a(String str, String str2, b bVar) {
        h2 h2Var = new h2(str, 0);
        h2Var.f67895k = false;
        h2Var.f67893i = "GET";
        h2Var.f67897m = true;
        h2Var.f67904t = true;
        h2Var.f67899o = 2;
        h2Var.f67896l = str2;
        h2Var.f67898n = new a(h2Var, bVar, str2);
        h2Var.i();
    }
}
