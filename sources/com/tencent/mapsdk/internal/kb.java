package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.jw;
import com.tencent.mapsdk.internal.jz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class kb<D extends jz> extends kg<D> implements jw<D> {

    /* renamed from: a, reason: collision with root package name */
    ArrayList<jy<D>> f31499a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private boolean f31500b = true;

    /* renamed from: c, reason: collision with root package name */
    private int f31501c;

    public kb(int i16) {
        this.f31501c = i16;
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final jw<D> a() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void b() {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof kf) {
                    ((kf) next).m().j();
                } else {
                    next.b();
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long c() {
        Iterator<jy<D>> it = this.f31499a.iterator();
        long jK = 0;
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                jK += next instanceof kf ? ((kf) next).m().k() : next.c();
            }
        }
        return jK;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final long d() {
        Iterator<jy<D>> it = this.f31499a.iterator();
        long jL = 0;
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                jL += next instanceof kf ? ((kf) next).m().l() : next.d();
            }
        }
        return jL;
    }

    @Override // com.tencent.mapsdk.internal.jy, com.tencent.mapsdk.internal.kf
    public final long e() {
        Iterator<jy<D>> it = this.f31499a.iterator();
        long jE = 0;
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                jE += next instanceof kf ? ((kf) next).m().e() : next.e();
            }
        }
        return jE;
    }

    private void a(boolean z16) {
        this.f31500b = z16;
    }

    private void a(jy<D>... jyVarArr) {
        this.f31499a.addAll(Arrays.asList(jyVarArr));
    }

    public final jy<D> a(int i16) {
        if (i16 >= this.f31499a.size()) {
            return null;
        }
        return this.f31499a.get(i16);
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final void a(String str, D d16) {
        lb.b(kx.f31653p, str, this.f31501c);
        lb.a(kx.f31654q, str, "put data length", Integer.valueOf(d16 == null ? 0 : d16.a()), this.f31501c);
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof kf) {
                    ((kf) next).m().b(str, (String) d16);
                } else {
                    next.a(str, (String) d16);
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void b(jw.a<Long> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().b(aVar);
                } else if (next instanceof kf) {
                    kf<D> kfVarM = ((kf) next).m();
                    if (aVar != null) {
                        aVar.callback(Long.valueOf(kfVarM.k()));
                    }
                } else if (aVar != null) {
                    aVar.callback(Long.valueOf(next.c()));
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void c(jw.a<Long> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().c(aVar);
                } else if (next instanceof kf) {
                    kf<D> kfVarM = ((kf) next).m();
                    if (aVar != null) {
                        aVar.callback(Long.valueOf(kfVarM.l()));
                    }
                } else if (aVar != null) {
                    aVar.callback(Long.valueOf(next.d()));
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void d(jw.a<Long> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().d(aVar);
                } else if (next instanceof kf) {
                    kf<D> kfVarM = ((kf) next).m();
                    if (aVar != null) {
                        aVar.callback(Long.valueOf(kfVarM.e()));
                    }
                } else if (aVar != null) {
                    aVar.callback(Long.valueOf(next.e()));
                }
            }
        }
    }

    private static void a(String str, D d16, List<jy<D>> list) {
        for (jy<D> jyVar : list) {
            if (jyVar instanceof kf) {
                ((kf) jyVar).m().b(str, (String) d16);
            } else {
                jyVar.a(str, (String) d16);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final D a(String str, Class<D> cls) {
        ArrayList arrayList = new ArrayList();
        Iterator<jy<D>> it = this.f31499a.iterator();
        jz jzVarA = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof kf) {
                    jzVarA = (D) ((kf) next).m().b(str, cls);
                } else {
                    jzVarA = next.a(str, cls);
                }
                if (jzVarA != null && jzVarA.a() > 0) {
                    LogUtil.c(kx.f31644g, "\u4ece[" + next + "]\u7f13\u5b58\u4e2d\u83b7\u53d6\u6570\u636e\u6210\u529f");
                    break;
                }
                if (this.f31500b) {
                    lb.a(kx.f31653p, str, (Object) "back to fill ".concat(String.valueOf(next)), this.f31501c);
                    arrayList.add(next);
                }
            }
        }
        if (jzVarA != null && jzVarA.a() > 0 && !arrayList.isEmpty()) {
            a(str, jzVarA, arrayList);
        }
        lb.a(kx.f31653p, str, "get data length", Integer.valueOf(jzVarA == null ? 0 : jzVarA.a()), this.f31501c);
        lb.f(kx.f31653p, str, this.f31501c);
        return (D) jzVarA;
    }

    @Override // com.tencent.mapsdk.internal.jy
    public final boolean a(String str) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        boolean zB = true;
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof kf) {
                    zB = ((kf) next).m().b(str);
                } else {
                    zB = next.a(str);
                }
            }
        }
        return zB;
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, D d16, jw.a<Boolean> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().a(str, (String) d16, aVar);
                } else if (next instanceof kf) {
                    ((kf) next).m().b(str, (String) d16);
                    if (aVar != null) {
                        aVar.callback(Boolean.TRUE);
                    }
                } else {
                    next.a(str, (String) d16);
                    if (aVar != null) {
                        aVar.callback(Boolean.TRUE);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, Class<D> cls, jw.a<D> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().a(str, cls, aVar);
                } else if (next instanceof kf) {
                    kf<D> kfVarM = ((kf) next).m();
                    if (aVar != 0) {
                        aVar.callback(kfVarM.b(str, cls));
                    }
                } else if (aVar != 0) {
                    aVar.callback(next.a(str, cls));
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(String str, jw.a<Boolean> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().a(str, aVar);
                } else if (next instanceof kf) {
                    kf<D> kfVarM = ((kf) next).m();
                    if (aVar != null) {
                        aVar.callback(Boolean.valueOf(kfVarM.b(str)));
                    }
                } else if (aVar != null) {
                    aVar.callback(Boolean.valueOf(next.a(str)));
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.jw
    public final void a(jw.a<Boolean> aVar) {
        Iterator<jy<D>> it = this.f31499a.iterator();
        while (it.hasNext()) {
            jy<D> next = it.next();
            if (next != null) {
                if (next instanceof jw) {
                    ((jw) next).a().a(aVar);
                } else if (next instanceof kf) {
                    ((kf) next).m().j();
                    if (aVar != null) {
                        aVar.callback(Boolean.TRUE);
                    }
                } else {
                    next.b();
                    if (aVar != null) {
                        aVar.callback(Boolean.TRUE);
                    }
                }
            }
        }
    }
}
