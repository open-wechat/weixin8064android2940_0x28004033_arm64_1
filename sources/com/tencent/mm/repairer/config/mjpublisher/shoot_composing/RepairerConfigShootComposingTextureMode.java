package com.tencent.mm.repairer.config.mjpublisher.shoot_composing;

import com.tencent.mm.repairer.config.mjpublisher.RepairerGroupMJPublisherShootComposing;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/mjpublisher/shoot_composing/RepairerConfigShootComposingTextureMode;", "Lur4/c;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigShootComposingTextureMode extends c {
    @Override // ur4.g
    public String b() {
        return "RepairerConfig_ShootComposingTextureMode";
    }

    @Override // ur4.g
    public String c() {
        return "\u62cd\u6444\u4f7f\u7528\u7eb9\u7406\u4e0a\u5c4f\u6a21\u5f0f";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupMJPublisherShootComposing.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_finder_maas_shoot_composing_texture_mode";
    }

    @Override // ur4.c
    public List m() {
        return c0.k("\u9ed8\u8ba4(\u8d70X\u5b9e\u9a8c)", "\u5f3a\u5236\u6253\u5f00", "\u5f3a\u5236\u5173\u95ed");
    }

    @Override // ur4.c
    public List n() {
        return c0.k("0", "1", "2");
    }
}
