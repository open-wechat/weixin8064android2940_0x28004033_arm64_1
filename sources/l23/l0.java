package l23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;

/* loaded from: classes5.dex */
public final class l0 extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final t1 f295341a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(t1 assetFs) {
        super(null);
        kotlin.jvm.internal.o.g(assetFs, "assetFs");
        this.f295341a = assetFs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && kotlin.jvm.internal.o.b(this.f295341a, ((l0) obj).f295341a);
    }

    public int hashCode() {
        return this.f295341a.hashCode();
    }

    public String toString() {
        return "AssetPkgFsDescriptor(assetFs=" + this.f295341a + ')';
    }
}
