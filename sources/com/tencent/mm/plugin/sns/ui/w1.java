package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class w1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ List f160890d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f160891e;

    public w1(v1 v1Var, List list, SnsInfo snsInfo) {
        this.f160890d = list;
        this.f160891e = snsInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.CommentDetailMenuManager$1");
        if (this.f160890d.contains(2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MiscroMsg.CommentDetailMenuManager", "[dismiss] didShow edit sns group", null);
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.L(2, false, pw3.x0.V(this.f160891e));
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.CommentDetailMenuManager$1");
    }
}
