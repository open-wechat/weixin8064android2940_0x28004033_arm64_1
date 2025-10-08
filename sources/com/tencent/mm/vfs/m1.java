package com.tencent.mm.vfs;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.util.Map;

/* loaded from: classes5.dex */
public final class m1 extends u {

    /* renamed from: b, reason: collision with root package name */
    public final long f199756b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(long j16) {
        super(2);
        v vVar = v.f199898e;
        this.f199756b = j16;
    }

    @Override // com.tencent.mm.vfs.u
    public Map b(String name, String dir) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dir, "dir");
        return ph5.c1.j(new oh5.l(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name), new oh5.l(SharePatchInfo.OAT_DIR, dir), new oh5.l("expire", String.valueOf(this.f199756b)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m1) && this.f199756b == ((m1) obj).f199756b;
    }

    public int hashCode() {
        return Long.hashCode(this.f199756b);
    }

    public String toString() {
        return "Expire(expireTime=" + this.f199756b + ')';
    }
}
