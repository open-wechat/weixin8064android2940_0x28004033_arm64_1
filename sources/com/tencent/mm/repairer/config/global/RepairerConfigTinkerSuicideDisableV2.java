package com.tencent.mm.repairer.config.global;

import com.tencent.mm.repairer.group.RepairerGroupGlobal;
import java.util.List;
import kotlin.Metadata;
import ph5.c0;
import ur4.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/config/global/RepairerConfigTinkerSuicideDisableV2;", "Lur4/h;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class RepairerConfigTinkerSuicideDisableV2 extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final List f181740a = c0.i("\u5426", "\u662f");

    @Override // ur4.g
    public String b() {
        return "RepairerConfig_DisableTinkerSuicideV2";
    }

    @Override // ur4.g
    public String c() {
        return "\u7981\u7528 Tinker \u65b0\u7684\u8f6e\u8be2\u68c0\u6d4b\u91cd\u542f\u7b56\u7565";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupGlobal.class;
    }

    @Override // ur4.d
    public Object h() {
        return 0;
    }

    @Override // ur4.d
    public String j() {
        return "clicfg_android_tinker_suicide_disable_v2";
    }

    @Override // ur4.h, ur4.c
    public List m() {
        return f181740a;
    }
}
