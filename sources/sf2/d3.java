package sf2;

import com.tencent.mm.plugin.finder.assist.j9;
import dz0.w6;

/* loaded from: classes12.dex */
public final class d3 extends gl.q4 {

    /* renamed from: y1 */
    public static final ht4.e0 f355311y1 = gl.q4.initAutoDBInfo(d3.class);

    public final String D0() {
        return j9.f96806g + j9.f96800a.l(this.field_fileFormat, this.field_originMediaId, this.field_url);
    }

    public final String E0() {
        String str = this.field_netProfile;
        return str == null ? "" : str;
    }

    public final int F0() {
        long j16 = this.field_totalSize;
        if (j16 <= 0) {
            return 0;
        }
        return (int) ((this.field_cacheSize / j16) * 100);
    }

    public final float G0() {
        long j16 = this.field_totalSize;
        if (j16 <= 0) {
            return 0.0f;
        }
        return (this.field_cacheSize * 1.0f) / j16;
    }

    public final long I0() {
        return this.field_totalSize;
    }

    public final boolean J0() {
        return this.field_totalSize > 0 && this.field_cacheSize > 0 && this.field_state == 3;
    }

    public final boolean K0() {
        long j16 = this.field_totalSize;
        return j16 > 0 && this.field_cacheSize == j16;
    }

    public final boolean L0() {
        if (this.field_totalSize > 0) {
            long j16 = this.field_cacheSize;
            if (j16 > 0) {
                long j17 = this.field_firstStagePreloadSize;
                if (j17 > 0 && j16 >= j17) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean O0() {
        if (this.field_twoStagePreloadPercent == 0) {
            this.field_twoStagePreloadPercent = ((w6) bv4.n0.c(w6.class)).Qd().r(this.field_duration * 1000);
        }
        if (this.field_totalSize > 0) {
            if (this.field_cacheSize > 0 && this.field_twoStagePreloadPercent > 0 && ((float) Math.ceil((r4 * 100.0f) / r0)) >= this.field_twoStagePreloadPercent) {
                return true;
            }
        }
        return false;
    }

    public final String P0() {
        return this.field_mediaId + ", " + this.field_fileFormat + ' ' + this.field_moovReady + " state:" + this.field_state + " codingFormat=" + this.field_reqFormat + " cacheSize=" + this.field_cacheSize + " totalSize=" + this.field_totalSize + " percent=" + F0() + ",progress=" + this.field_playProgress;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d3) {
            return kotlin.jvm.internal.o.b(this.field_mediaId, ((d3) obj).field_mediaId);
        }
        return false;
    }

    @Override // gl.q4, ht4.f0
    public ht4.e0 getDBInfo() {
        ht4.e0 info = f355311y1;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public int hashCode() {
        return this.field_mediaId.hashCode();
    }

    public String toString() {
        return this.field_mediaId + ", " + this.field_fileFormat + ' ' + this.field_moovReady + " state:" + this.field_state + " codingFormat=" + this.field_reqFormat + " cacheSize=" + this.field_cacheSize + " totalSize=" + this.field_totalSize + " percent=" + F0() + ",progress=" + this.field_playProgress + ", " + D0() + ", " + this.field_url;
    }

    public final long y0() {
        return this.field_cacheSize;
    }
}
