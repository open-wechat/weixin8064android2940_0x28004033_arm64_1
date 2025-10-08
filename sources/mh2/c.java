package mh2;

import android.content.Intent;
import android.text.TextUtils;
import bc.n;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import fk2.f3;
import g12.g;
import iw1.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.kc;
import oh2.h;
import v00.s;
import wq4.al2;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f304977d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Intent intent) {
        super(1);
        this.f304977d = intent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String invokeSource = (String) obj;
        o.g(invokeSource, "invokeSource");
        m2.j("NearbyPreloadManager", "startPreloadSquareTabs invoke:".concat(invokeSource), null);
        h hVar = d.f304979b;
        if (hVar != null) {
            hVar.i();
        }
        h hVar2 = new h();
        d.f304979b = hVar2;
        Intent intent = this.f304977d;
        o.g(intent, "intent");
        hVar2.f319609o = new al2();
        if (g.f235098a.b()) {
            al2 al2Var = hVar2.f319609o;
            if (al2Var == null) {
                o.o("contextObj");
                throw null;
            }
            al2Var.set(2, "8001-" + kc.c());
            al2 al2Var2 = hVar2.f319609o;
            if (al2Var2 == null) {
                o.o("contextObj");
                throw null;
            }
            al2Var2.set(5, Integer.valueOf(((s) ((n) n0.c(n.class))).ga(94, 0)));
        } else {
            al2 al2Var3 = hVar2.f319609o;
            if (al2Var3 == null) {
                o.o("contextObj");
                throw null;
            }
            vf2.n0 n0Var = vf2.n0.f381356a;
            al2Var3.set(2, n0Var.d() + '-' + kc.c());
            al2 al2Var4 = hVar2.f319609o;
            if (al2Var4 == null) {
                o.o("contextObj");
                throw null;
            }
            al2Var4.set(5, Integer.valueOf(n0Var.a()));
        }
        al2 al2Var5 = hVar2.f319609o;
        if (al2Var5 == null) {
            o.o("contextObj");
            throw null;
        }
        String stringExtra = intent.getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = ((f3) n0.c(f3.class)).je();
        }
        al2Var5.set(1, stringExtra);
        al2 al2Var6 = hVar2.f319609o;
        if (al2Var6 == null) {
            o.o("contextObj");
            throw null;
        }
        if (!TextUtils.isEmpty(al2Var6.getString(1))) {
            cg2.a aVar = cg2.a.f23645a;
            al2 al2Var7 = hVar2.f319609o;
            if (al2Var7 == null) {
                o.o("contextObj");
                throw null;
            }
            String string = al2Var7.getString(1);
            hVar2.f319612r = (String) wk5.n0.b0(string == null ? "" : string, new String[]{"-"}, false, 0, 6, null).get(0);
        }
        al2 al2Var8 = hVar2.f319609o;
        if (al2Var8 == null) {
            o.o("contextObj");
            throw null;
        }
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        al2Var8.set(0, strYa);
        al2 al2Var9 = hVar2.f319609o;
        if (al2Var9 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var9.set(9, "");
        al2 al2Var10 = hVar2.f319609o;
        if (al2Var10 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var10.set(11, "");
        al2 al2Var11 = hVar2.f319609o;
        if (al2Var11 == null) {
            o.o("contextObj");
            throw null;
        }
        al2Var11.set(12, "");
        hVar2.f319610p = intent.getIntExtra("key_request_scene", 0);
        h hVar3 = d.f304979b;
        if (hVar3 != null) {
            hVar3.h();
        }
        return oh5.f0.f319900a;
    }
}
