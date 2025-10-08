package l23;

import android.content.res.AssetFileDescriptor;

/* loaded from: classes8.dex */
public final class d extends g0 {

    /* renamed from: a, reason: collision with root package name */
    public final AssetFileDescriptor f295326a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AssetFileDescriptor assetFileDescriptor) {
        super(null);
        kotlin.jvm.internal.o.g(assetFileDescriptor, "assetFileDescriptor");
        this.f295326a = assetFileDescriptor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.o.b(this.f295326a, ((d) obj).f295326a);
    }

    public int hashCode() {
        return this.f295326a.hashCode();
    }

    public String toString() {
        return "MBAssetFileScriptDescriptor(assetFileDescriptor=" + this.f295326a + ')';
    }
}
