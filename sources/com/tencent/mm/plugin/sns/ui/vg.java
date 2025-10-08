package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public class vg implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsHeader f160768a;

    public vg(SnsHeader snsHeader) {
        this.f160768a = snsHeader;
    }

    @Override // tw4.c1
    public void l(int i16) throws Resources.NotFoundException, NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$12");
        if (i16 == 0) {
            SnsHeader snsHeader = this.f160768a;
            if (snsHeader.f157407n) {
                snsHeader.g();
            } else if (!SnsHeader.e(snsHeader).field_isLike && SnsHeader.f(snsHeader) != null) {
                SnsHeader.e(snsHeader).field_isLike = !SnsHeader.e(snsHeader).field_isLike;
                eh ehVarF = SnsHeader.f(snsHeader);
                SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                long j16 = snsHeader.f157404h;
                SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                ((pt) ehVarF).a(j16, SnsHeader.e(snsHeader).field_isLike);
                SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                snsHeader.n();
                SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsHeader$12");
    }
}
