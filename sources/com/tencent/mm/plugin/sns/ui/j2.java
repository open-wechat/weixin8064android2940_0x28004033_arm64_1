package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final /* synthetic */ class j2 extends kotlin.jvm.internal.m implements di5.l {
    public j2(Object obj) {
        super(1, obj, com.tencent.mm.plugin.sns.model.h8.class, "setObjTitle", "setObjTitle(Ljava/lang/String;)Lcom/tencent/mm/plugin/sns/model/UploadPackHelper;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$1");
        com.tencent.mm.plugin.sns.model.h8 h8Var = (com.tencent.mm.plugin.sns.model.h8) this.receiver;
        h8Var.C((String) obj);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$1");
        return h8Var;
    }
}
