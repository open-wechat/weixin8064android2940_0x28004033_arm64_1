package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.Metadata;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigSendAlbumBatchUpload;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerConfigSendAlbumBatchUpload extends h {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_SendAlbumBatchUpload";
    }

    @Override // ur4.g
    public String c() {
        return "\u53d1\u9001\u5408\u96c6\u6279\u91cf\u79d2\u4f20";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.d
    public Object h() {
        String str = z.f182616a;
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_albummsg_enable_send_batch_upload";
    }
}
