package ge;

import com.tencent.mm.plugin.appbrand.j5;

/* loaded from: classes8.dex */
public abstract class m extends j5 {

    /* renamed from: r */
    public nb1.n f237667r;

    @Override // nb1.p
    public boolean forceLightMode() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.j5, nb1.g, nb1.p
    public nb1.n getOrientationHandler() {
        if (this.f237667r == null) {
            this.f237667r = new pb1.b(this);
        }
        return this.f237667r;
    }
}
