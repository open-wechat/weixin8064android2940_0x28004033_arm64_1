package com.tencent.mm.vfs;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.util.Map;

/* loaded from: classes5.dex */
public final class o3 extends u {

    /* renamed from: b */
    public final long f199792b;

    /* renamed from: c */
    public final long f199793c;

    /* renamed from: d */
    public final long f199794d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(long j16, long j17, long j18) {
        super(1);
        v vVar = v.f199898e;
        this.f199792b = j16;
        this.f199793c = j17;
        this.f199794d = j18;
    }

    @Override // com.tencent.mm.vfs.u
    public Map b(String name, String dir) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dir, "dir");
        return ph5.c1.j(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name), new oh5.l(SharePatchInfo.OAT_DIR, dir), new oh5.l("target", String.valueOf(this.f199792b)), new oh5.l("threshold", String.valueOf(this.f199793c)), new oh5.l("expire", String.valueOf(this.f199794d)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return this.f199792b == o3Var.f199792b && this.f199793c == o3Var.f199793c && this.f199794d == o3Var.f199794d;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f199792b) * 31) + Long.hashCode(this.f199793c)) * 31) + Long.hashCode(this.f199794d);
    }

    public String toString() {
        return "LruExpire(targetSize=" + this.f199792b + ", threshold=" + this.f199793c + ", expireTime=" + this.f199794d + ')';
    }
}
