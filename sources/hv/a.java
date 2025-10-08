package hv;

import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.w3;
import d33.i;
import d33.m;
import java.util.Set;
import kotlin.jvm.internal.o;
import kv.e;
import kv.g;
import lv.d;
import ph5.n0;
import ph5.p1;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a */
    public static final a f265256a = new a();

    public final b a(String bizName) {
        o.g(bizName, "bizName");
        Set setC = p1.c(new mv.b(), new mv.a(), new jv.b(), new e(), new g(), new kv.b(), new lv.a(), new lv.b(), new iv.a(), new i(), new m(), new d33.e());
        if (o.b(bizName, "MagicAdBrandService")) {
            setC.add(new d());
        }
        n0.M0(((k5) ((w3) bv4.n0.c(w3.class))).ma(bizName), setC);
        return new b(setC, p1.b(((h4) bv4.n0.c(h4.class)).Ab(763).getClass().getName()));
    }
}
