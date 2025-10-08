package jt0;

import gl.q7;
import ht4.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a extends q7 {
    public static final e0 Y = q7.initAutoDBInfo(a.class);

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return o.b(this.field_mediaId, ((a) obj).field_mediaId);
        }
        return false;
    }

    @Override // gl.q7, ht4.f0
    public e0 getDBInfo() {
        e0 info = Y;
        o.f(info, "info");
        return info;
    }

    public int hashCode() {
        return this.field_mediaId.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.field_mediaId);
        sb6.append(", ");
        sb6.append(this.field_codecFormat);
        sb6.append(' ');
        sb6.append(this.field_moovReady);
        sb6.append(" state:");
        sb6.append(this.field_state);
        sb6.append(" specFormat=");
        sb6.append(this.field_specFormat);
        sb6.append(" cacheSize=");
        sb6.append(this.field_cacheSize);
        sb6.append(" totalSize=");
        sb6.append(this.field_totalSize);
        sb6.append(" percent=");
        long j16 = this.field_totalSize;
        sb6.append(j16 <= 0 ? 0 : (int) ((this.field_cacheSize / j16) * 100));
        sb6.append(", ");
        sb6.append(y0());
        sb6.append(", ");
        sb6.append(this.field_url);
        return sb6.toString();
    }

    public final String y0() {
        return kt0.a.f294009a.a("", this.field_originMediaId, this.field_url);
    }
}
