package wm4;

import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.WeEffectRender;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class d1 implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f393719a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f393720b;

    /* renamed from: c, reason: collision with root package name */
    public lc0.y f393721c;

    /* renamed from: d, reason: collision with root package name */
    public long f393722d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f393723e;

    /* renamed from: f, reason: collision with root package name */
    public r0 f393724f;

    /* renamed from: g, reason: collision with root package name */
    public final c1 f393725g;

    public d1(z0 weVisionJsonCallbackBucket) {
        kotlin.jvm.internal.o.g(weVisionJsonCallbackBucket, "weVisionJsonCallbackBucket");
        this.f393719a = weVisionJsonCallbackBucket;
        this.f393723e = new ArrayList();
        this.f393725g = new c1(this);
    }

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        if (this.f393720b && yVar != null && ((k4) yVar).f393821f != this.f393722d) {
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "Cannot attach twice!", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", sb6.toString(), null);
        lc0.y yVar2 = this.f393721c;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393721c = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        c1 c16 = this.f393725g;
        z0 z0Var = this.f393719a;
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#destroy", null);
            z0Var.getClass();
            kotlin.jvm.internal.o.g(c16, "c");
            z0Var.f393978a.remove(c16);
            this.f393724f = null;
            this.f393722d = 0L;
            this.f393720b = false;
            return;
        }
        long j16 = ((k4) yVar).f393821f;
        this.f393722d = j16;
        if (j16 == 0) {
            return;
        }
        z0Var.getClass();
        kotlin.jvm.internal.o.g(c16, "c");
        z0Var.f393978a.add(c16);
        this.f393720b = true;
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public void c(String path, r0 r0Var) {
        com.tencent.mm.vfs.x1 x1Var;
        Object next;
        kotlin.jvm.internal.o.g(path, "path");
        if (!this.f393720b) {
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "This effect is not attached!", null);
        }
        if (this.f393720b) {
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#change path=".concat(path), null);
            ArrayList arrayList = this.f393723e;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a1 a1Var = (a1) it.next();
                lc0.y yVar = this.f393721c;
                if (yVar != null) {
                    ((k4) yVar).u(a1Var.f393679a);
                }
                lc0.y yVar2 = this.f393721c;
                if (yVar2 != null) {
                    ((k4) yVar2).A(a1Var.f393679a, null);
                }
            }
            arrayList.clear();
            if (path.length() == 0) {
                return;
            }
            Iterable iterableT = w6.t(path, false);
            if (iterableT != null) {
                Iterator it5 = iterableT.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    com.tencent.mm.vfs.x1 x1Var2 = (com.tencent.mm.vfs.x1) next;
                    if (x1Var2.f199922f && kotlin.jvm.internal.o.b(x1Var2.f199918b, "Lua")) {
                        break;
                    }
                }
                x1Var = (com.tencent.mm.vfs.x1) next;
            } else {
                x1Var = null;
            }
            if (x1Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#change new way", null);
                lc0.y yVar3 = this.f393721c;
                Long lValueOf = yVar3 != null ? Long.valueOf(((k4) yVar3).d(path.concat("/Lua"))) : null;
                if (lValueOf != null) {
                    this.f393724f = r0Var;
                    arrayList.add(new a1(lValueOf.longValue(), path.concat("/Lua")));
                }
                com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#change ptr=" + lValueOf, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#change old way", null);
            long[] jArrNAddEffectMaterialsFolder = WeEffectRender.nAddEffectMaterialsFolder(this.f393722d, path);
            if (jArrNAddEffectMaterialsFolder != null) {
                for (long j16 : jArrNAddEffectMaterialsFolder) {
                    com.tencent.mm.sdk.platformtools.m2.j("InteractiveGiftEffect", "#change ptr=" + j16, null);
                    if (j16 > 0) {
                        this.f393724f = r0Var;
                        arrayList.add(new a1(j16, path));
                        lc0.y yVar4 = this.f393721c;
                        if (yVar4 != null) {
                            ((k4) yVar4).A(j16, new b1(this));
                        }
                    }
                }
            }
        }
    }
}
