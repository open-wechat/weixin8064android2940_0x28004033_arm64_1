package com.tencent.mm.repairer.activity;

import com.tencent.mm.repairer.group.voip.RepairerGroupVoIP;
import kotlin.Metadata;
import ur4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/repairer/activity/RepairerActivityVoIPQos;", "Lur4/b;", "<init>", "()V", "libcompatible_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RepairerActivityVoIPQos extends b {
    @Override // ur4.g
    public String b() {
        return "RepairerActivity_VOIPEncodeParamSetCustom";
    }

    @Override // ur4.g
    public String c() {
        return "\u914d\u7f6e\u81ea\u5b9a\u4e49\u7f16\u7801\u5e8f\u5217";
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupVoIP.class;
    }

    @Override // ur4.b
    public String g() {
        return "com.tencent.mm.plugin.voip.ui.RepairerVoipQoSUI";
    }
}
