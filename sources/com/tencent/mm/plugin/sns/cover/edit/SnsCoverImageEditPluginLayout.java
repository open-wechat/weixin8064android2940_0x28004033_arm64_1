package com.tencent.mm.plugin.sns.cover.edit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.AutoRegisterPluginLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import ki3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw3.m;
import ui3.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/cover/edit/SnsCoverImageEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/AutoRegisterPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SnsCoverImageEditPluginLayout extends AutoRegisterPluginLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f154183n = 0;

    /* renamed from: i */
    public final m f154184i;

    /* renamed from: m */
    public String f154185m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsCoverImageEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.a36, (ViewGroup) this, true);
        e eVar = new e(this, "back-plugin");
        y yVar = y.C;
        eVar.z(R.id.ckq, yVar);
        new e(this, "back-plugin").z(R.id.n7h, yVar);
        new e(this, "finish-plugin").z(R.id.cl0, y.f373248u1);
        this.f154184i = new m(this);
        this.f154185m = "";
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(uh3.y navigator, RecordConfigProvider configProvider) {
        SnsMethodCalculate.markStartTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        this.f154185m = configProvider.D;
        SnsMethodCalculate.markEndTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    @Override // ui3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(ui3.y r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.String r10 = "statusChange"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r0)
            java.lang.String r1 = "status"
            kotlin.jvm.internal.o.g(r9, r1)
            int r9 = r9.ordinal()
            r1 = 32
            if (r9 == r1) goto L3e
            r1 = 65
            if (r9 == r1) goto L1f
            r1 = 162(0xa2, float:2.27E-43)
            if (r9 == r1) goto L3e
            goto L55
        L1f:
            lw3.m r9 = r8.f154184i
            r9.getClass()
            java.lang.String r9 = "isExportIng"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectImagePlugin"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r1)
            r3 = 0
            r4 = 0
            kw3.c r5 = new kw3.c
            r9 = 0
            r5.<init>(r8, r9)
            r6 = 3
            r7 = 0
            r2 = r8
            kotlinx.coroutines.l.d(r2, r3, r4, r5, r6, r7)
            goto L55
        L3e:
            java.lang.String r9 = "finishPageWithCancel"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            android.content.Context r1 = r8.getContext()
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI"
            kotlin.jvm.internal.o.e(r1, r2)
            com.tencent.mm.plugin.recordvideo.activity.MMRecordUI r1 = (com.tencent.mm.plugin.recordvideo.activity.MMRecordUI) r1
            r1.Q6()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
        L55:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.cover.edit.SnsCoverImageEditPluginLayout.l(ui3.y, android.os.Bundle):void");
    }
}
