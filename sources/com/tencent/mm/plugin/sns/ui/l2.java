package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.model.h8 f159712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(com.tencent.mm.plugin.sns.model.h8 h8Var) {
        super(1);
        this.f159712d = h8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$3");
        String imgUrl = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$3");
        kotlin.jvm.internal.o.g(imgUrl, "imgUrl");
        com.tencent.mm.plugin.sns.model.h8 h8Var = this.f159712d;
        h8Var.getClass();
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarO = h8Var.o("", 2, imgUrl, imgUrl);
        q84VarO.f408101f = "";
        if (!com.tencent.mm.sdk.platformtools.x8.K0("")) {
            q84VarO.f408108o = "";
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0("")) {
            q84VarO.f408101f = "";
        }
        h8Var.f154464f.ContentObj.f408750h.add(q84VarO);
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.Festival2021Widget$onPrepareCommitPack$1$3");
        return f0Var;
    }
}
