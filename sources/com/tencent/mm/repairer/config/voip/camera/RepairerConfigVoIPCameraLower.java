package com.tencent.mm.repairer.config.voip.camera;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIP;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/voip/camera/RepairerConfigVoIPCameraLower;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigVoIPCameraLower extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_VOIP_CameraChangePreviewSizeLow_Int";
    }

    @Override // ur4.g
    public String c() {
        return "\u662f\u5426\u542f\u52a8\u66f4\u4f4e\u6863\u52a8\u6001\u5207\u6362\u5206\u8fa8\u7387";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIP.class;
    }

    @Override // ur4.c
    public List m() {
        return c0.i("\u8ddf\u968f\u914d\u7f6e", "\u542f\u7528", "\u5173\u95ed");
    }

    @Override // ur4.c
    public List n() {
        return c0.i("0", "1", "2");
    }
}
