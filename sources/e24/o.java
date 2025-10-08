package e24;

import com.tencent.mm.vfs.w6;
import gl.xa;
import ht4.e0;

/* loaded from: classes4.dex */
public final class o extends xa {

    /* renamed from: v */
    public static final e0 f218070v = xa.initAutoDBInfo(o.class);

    public final boolean D0() {
        return y0() && w6.k(this.field_filePath);
    }

    @Override // gl.xa, ht4.f0
    public e0 getDBInfo() {
        e0 info = f218070v;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        return this.field_storyId + ", " + this.field_filePath + ", cacheSize:" + this.field_cacheSize + ", totalSize:" + this.field_totalSize;
    }

    public final boolean y0() {
        int i16 = this.field_totalSize;
        return i16 > 0 && this.field_cacheSize == i16;
    }
}
