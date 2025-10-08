package com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k0;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import p23.r0;
import t91.i;
import t91.x0;
import t91.z;
import vb1.y;

/* loaded from: classes8.dex */
public final class b implements a {

    /* renamed from: a */
    public final k6 f80805a;

    /* renamed from: b */
    public final String f80806b;

    /* renamed from: c */
    public final SparseArray f80807c;

    public b(k6 runtime) {
        o.g(runtime, "runtime");
        this.f80805a = runtime;
        String str = "MicroMsg.MBFrameBizHostMiniProgramHolderImpl(" + hashCode() + ')';
        this.f80806b = str;
        this.f80807c = new SparseArray();
        m2.j(str, "<init> with runtime:" + runtime, null);
    }

    public void a() {
        x0 x0Var;
        String str;
        m2.j(this.f80806b, "destroy", null);
        SparseArray sparseArray = this.f80807c;
        int i16 = 0;
        while (true) {
            if (!(i16 < sparseArray.size())) {
                return;
            }
            int i17 = i16 + 1;
            z zVar = (z) ((i) sparseArray.valueAt(i16));
            zVar.f362733h.set(true);
            y0.e(zVar.f362732g, null, 1, null);
            synchronized (zVar) {
                x0Var = zVar.f362734i;
                zVar.f362734i = null;
            }
            if (x0Var != null) {
                k0 k0Var = k0.f79429a;
                e0 e0Var = x0Var.f327887g;
                if (e0Var == null || (str = ((r0) e0Var).f323881b) == null) {
                    str = "";
                }
                m2.j("MicroMsg.WAMagicBrushFrameTaskManager", "killByBizInstance(" + str + ')', null);
                Iterator it = k0.f79430b.iterator();
                o.f(it, "iterator(...)");
                while (it.hasNext()) {
                    y yVar = (y) it.next();
                    if (o.b(yVar.f380783c.f79381i, str)) {
                        try {
                            yVar.b();
                        } finally {
                            it.remove();
                        }
                    }
                }
                x0Var.I();
            }
            i16 = i17;
        }
    }
}
