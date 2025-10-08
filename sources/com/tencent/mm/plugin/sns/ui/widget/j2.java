package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f161309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mv5 f161310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(String str, mv5 mv5Var) {
        super(1);
        this.f161309d = str;
        this.f161310e = mv5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$2");
        String md52 = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$2");
        kotlin.jvm.internal.o.g(md52, "md5");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsCommentMediaLoadManager", "emoticon load fail:".concat(md52), null);
        SnsMethodCalculate.markStartTimeMs("access$getLoadMap$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        HashMap map = n2.f161366e;
        SnsMethodCalculate.markEndTimeMs("access$getLoadMap$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        map.remove(md52);
        o2 o2Var = o2.f161372a;
        SnsMethodCalculate.markStartTimeMs("reportCommentShowFail$default", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        o2Var.f(this.f161309d, this.f161310e, -1);
        SnsMethodCalculate.markEndTimeMs("reportCommentShowFail$default", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaReportManager");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager$getEmoticonDrawable$2");
        return f0Var;
    }
}
