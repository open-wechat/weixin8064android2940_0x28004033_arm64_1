package hm0;

import bv4.n0;
import com.tencent.mm.plugin.mmsight.model.CaptureMMProxy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import e50.k;
import eo4.e;
import f50.m;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class c {

    /* renamed from: a */
    public Object f263308a;

    public Object a() {
        Object objD = d();
        o.g(objD, "<set-?>");
        this.f263308a = objD;
        e();
        return b();
    }

    public final Object b() {
        Object obj = this.f263308a;
        if (obj != null) {
            return obj;
        }
        o.o("elementConfig");
        throw null;
    }

    public int c(String key, int i16) {
        o.g(key, "key");
        if (a3.q()) {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d(key), i16);
        }
        ((k) ((m) n0.c(m.class))).getClass();
        return x8.O(CaptureMMProxy.getInstance().getDynamicConfig(key), i16);
    }

    public abstract Object d();

    public abstract void e();
}
