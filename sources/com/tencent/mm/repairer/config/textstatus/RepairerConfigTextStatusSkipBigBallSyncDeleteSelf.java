package com.tencent.mm.repairer.config.textstatus;

import com.tencent.mm.repairer.group.RepairerGroupTextStatus;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/textstatus/RepairerConfigTextStatusSkipBigBallSyncDeleteSelf;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigTextStatusSkipBigBallSyncDeleteSelf extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SkipBigBallSyncDeleteSelf";
    }

    @Override // ur4.g
    public String c() {
        return "BigBallSync\u65f6\u8df3\u8fc7\u5220\u9664\u81ea\u5df1\u72b6\u6001";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupTextStatus.class;
    }

    @Override // ur4.d
    public Object h() {
        return 1;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_status_skip_bigball_sync_delete_self";
    }
}
