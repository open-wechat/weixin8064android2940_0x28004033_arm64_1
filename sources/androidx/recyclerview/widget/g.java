package androidx.recyclerview.widget;

import com.tencent.mm.plugin.finder.live.widget.bz;
import wq4.vp0;

/* loaded from: classes14.dex */
public class g extends b0 {

    /* renamed from: a */
    public final /* synthetic */ i f7737a;

    public g(i iVar) {
        this.f7737a = iVar;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        i iVar = this.f7737a;
        Object obj = iVar.f7767d.get(i16);
        Object obj2 = iVar.f7768e.get(i17);
        if (obj == null || obj2 == null) {
            if (obj == null && obj2 == null) {
                return true;
            }
            throw new AssertionError();
        }
        ((bz) iVar.f7770g.f7801b.f7712b).getClass();
        vp0 vp0Var = (vp0) obj;
        vp0 vp0Var2 = (vp0) obj2;
        return kotlin.jvm.internal.o.b(vp0Var.getString(1), vp0Var2.getString(1)) && kotlin.jvm.internal.o.b(vp0Var.getString(2), vp0Var2.getString(2));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        i iVar = this.f7737a;
        Object obj = iVar.f7767d.get(i16);
        Object obj2 = iVar.f7768e.get(i17);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        ((bz) iVar.f7770g.f7801b.f7712b).getClass();
        return kotlin.jvm.internal.o.b(((vp0) obj).getString(0), ((vp0) obj2).getString(0));
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        i iVar = this.f7737a;
        Object obj = iVar.f7767d.get(i16);
        Object obj2 = iVar.f7768e.get(i17);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        iVar.f7770g.f7801b.f7712b.getClass();
        return null;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f7737a.f7768e.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f7737a.f7767d.size();
    }
}
