package com.tencent.mm.vfs;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.util.Map;

/* loaded from: classes5.dex */
public final class n3 extends u {

    /* renamed from: b */
    public final long f199767b;

    /* renamed from: c */
    public final long f199768c;

    /* renamed from: d */
    public final long f199769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(long j16, long j17, long j18) {
        super(3);
        v vVar = v.f199898e;
        this.f199767b = j16;
        this.f199768c = j17;
        this.f199769d = j18;
    }

    @Override // com.tencent.mm.vfs.u
    public Map b(String name, String dir) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dir, "dir");
        return ph5.c1.j(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name), new oh5.l(SharePatchInfo.OAT_DIR, dir), new oh5.l("target", String.valueOf(this.f199767b)), new oh5.l("threshold", String.valueOf(this.f199768c)), new oh5.l("expire", String.valueOf(this.f199769d)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3)) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return this.f199767b == n3Var.f199767b && this.f199768c == n3Var.f199768c && this.f199769d == n3Var.f199769d;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f199767b) * 31) + Long.hashCode(this.f199768c)) * 31) + Long.hashCode(this.f199769d);
    }

    public String toString() {
        return "Lru(targetSize=" + this.f199767b + ", threshold=" + this.f199768c + ", expireTime=" + this.f199769d + ')';
    }
}
