package vu3;

import com.tencent.mm.plugin.sns.ui.g7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;

/* loaded from: classes4.dex */
public class b implements g7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f386200a;

    public b(f fVar) {
        this.f386200a = fVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
        f fVar = this.f386200a;
        if (f.a(fVar) != null) {
            f.a(fVar).a(i16, false);
        }
        SnsMethodCalculate.markEndTimeMs(d4.COL_UPDATETIME, "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
        m2.j("FullCardAdWrapper", "offline, onStart:" + i16, null);
        f fVar = this.f386200a;
        if (f.a(fVar) != null) {
            f.a(fVar).b(i16, false);
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public boolean e(PString pString, PString pString2) {
        SnsMethodCalculate.markStartTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
        m2.j("FullCardAdWrapper", "offline, downloadVideo", null);
        SnsMethodCalculate.markEndTimeMs("downloadVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.ui.g7
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
        m2.j("FullCardAdWrapper", "offline, onCompletion", null);
        f fVar = this.f386200a;
        if (f.a(fVar) != null) {
            f.a(fVar).d(false);
        }
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper$2");
    }
}
