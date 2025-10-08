package qv2;

import com.tencent.mm.plugin.game.luggage.jsapi.c1;
import com.tencent.mm.plugin.game.luggage.jsapi.g1;
import com.tencent.mm.plugin.game.luggage.jsapi.j2;
import com.tencent.mm.plugin.game.luggage.jsapi.l0;
import com.tencent.mm.plugin.game.luggage.jsapi.s;
import com.tencent.mm.plugin.game.luggage.jsapi.u4;
import com.tencent.mm.plugin.webview.luggage.jsapi.o3;
import com.tencent.mm.plugin.webview.luggage.jsapi.q3;
import java.util.LinkedList;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static LinkedList f340486a;

    public static void a(Class cls) {
        if (cls == null) {
            return;
        }
        f340486a.add(cls);
    }

    public static void b() {
        a(o3.class);
        a(q3.class);
        a(j2.class);
        a(u4.class);
        a(l0.class);
        a(com.tencent.mm.plugin.game.luggage.jsapi.r.class);
        a(s.class);
        a(g1.class);
        a(c1.class);
    }
}
