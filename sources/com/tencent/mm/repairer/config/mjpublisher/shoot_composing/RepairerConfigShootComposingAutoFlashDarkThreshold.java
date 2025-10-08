package com.tencent.mm.repairer.config.mjpublisher.shoot_composing;

import com.tencent.mm.repairer.config.mjpublisher.RepairerGroupMJPublisherShootComposing;
import kotlin.Metadata;
import ur4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/shoot_composing/RepairerConfigShootComposingAutoFlashDarkThreshold;", "Lur4/e;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class RepairerConfigShootComposingAutoFlashDarkThreshold extends e {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ShootComposingAutoFlashDarkThreshold";
    }

    @Override // ur4.g
    public String c() {
        return "\u81ea\u52a8\u8865\u5149\u6697\u8272\u5360\u6bd4\u9608\u503c";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherShootComposing.class;
    }

    @Override // ur4.e, ur4.d
    public String g() {
        return "Float";
    }

    @Override // ur4.d
    public Object h() {
        return Float.valueOf(0.2f);
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_cam_auto_flash_dark_threshold";
    }
}
