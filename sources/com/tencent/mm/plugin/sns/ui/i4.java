package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f158747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f158748e;

    public i4(c4 c4Var, SnsInfo snsInfo) {
        this.f158748e = c4Var;
        this.f158747d = snsInfo;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$6");
        this.f158748e.g(this.f158747d);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager$6");
    }
}
