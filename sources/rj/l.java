package rj;

import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes10.dex */
public class l extends u2 implements j {

    /* renamed from: i, reason: collision with root package name */
    public final h f346439i;

    /* renamed from: j, reason: collision with root package name */
    public final i f346440j;

    public l(int i16) {
        super(i16);
        this.f346439i = null;
        this.f346440j = null;
    }

    @Override // com.tencent.mm.sdk.platformtools.u2, rj.j
    public void c(int i16) {
        super.c(i16);
    }

    @Override // rj.j
    public void clear() {
        super.c(-1);
    }

    @Override // rj.j
    public void e(g gVar) {
        clear();
    }

    @Override // com.tencent.mm.sdk.platformtools.u2
    public int g(Object obj, Object obj2) {
        i iVar = this.f346440j;
        if (iVar != null) {
            return iVar.a(obj, obj2);
        }
        return 1;
    }

    @Override // rj.j
    public void j(Object obj, Object obj2) {
        if (obj2 == null || obj == null) {
            return;
        }
        put(obj, obj2);
    }

    @Override // com.tencent.mm.sdk.platformtools.u2
    public Object n(Object obj) {
        return null;
    }

    @Override // com.tencent.mm.sdk.platformtools.u2
    public void o(boolean z16, Object obj, Object obj2, Object obj3) {
        h hVar = this.f346439i;
        if (hVar != null) {
            hVar.a(obj, obj2, obj3);
        }
    }

    public l(int i16, h hVar) {
        super(i16);
        this.f346439i = null;
        this.f346440j = null;
        this.f346439i = hVar;
    }

    public l(int i16, h hVar, i iVar) {
        super(i16);
        this.f346439i = null;
        this.f346440j = null;
        this.f346439i = hVar;
        this.f346440j = iVar;
    }
}
