package b14;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import lq1.v;
import oh5.f0;
import ph5.c1;
import vh5.l;
import yo.s0;

/* loaded from: classes.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f11084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f11085e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f11086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11087g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11088h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11089i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f11090m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f11091n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(s0 s0Var, Context context, String str, String str2, int i16, int i17, int i18, long j16, Continuation continuation) {
        super(2, continuation);
        this.f11084d = s0Var;
        this.f11085e = context;
        this.f11086f = str;
        this.f11087g = str2;
        this.f11088h = i16;
        this.f11089i = i17;
        this.f11090m = i18;
        this.f11091n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        a aVar = new a(this.f11084d, this.f11085e, this.f11086f, this.f11087g, this.f11088h, this.f11089i, this.f11090m, this.f11091n, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s0 s0Var = this.f11084d;
        boolean z16 = s0Var.f438063a;
        Context context = this.f11085e;
        if (z16) {
            co.a.makeText(context, context.getString(R.string.nyc, this.f11086f), 1).show();
        } else {
            co.a.makeText(context, context.getString(R.string.o66), 1).show();
        }
        int i16 = (int) this.f11091n;
        boolean z17 = s0Var.f438063a;
        int i17 = s0Var.f438064b;
        SnsMethodCalculate.markStartTimeMs("reportSaveLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoReportHelper");
        String snsId = this.f11087g;
        o.g(snsId, "snsId");
        StringBuilder sb6 = new StringBuilder("reportSaveLivePhoto >> ");
        sb6.append(snsId);
        sb6.append(' ');
        int i18 = this.f11088h;
        sb6.append(i18);
        sb6.append(' ');
        sb6.append(z17);
        m2.j("MicroMsg.SnsLivePhotoReportHelper", sb6.toString(), null);
        ((kq1.a) ((v) n0.c(v.class))).lc("livephoto_save", c1.j(new oh5.l("sns_feed_id", snsId), new oh5.l("photoindex", Integer.valueOf(i18)), new oh5.l("livephoto_scene", Integer.valueOf(this.f11089i)), new oh5.l("livevideodurationms", Integer.valueOf(this.f11090m)), new oh5.l("totalcosttimesms", Integer.valueOf(i16)), new oh5.l(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, Integer.valueOf(i17)), new oh5.l("issucess", Integer.valueOf(z17 ? 1 : 0))), 33050);
        SnsMethodCalculate.markEndTimeMs("reportSaveLivePhoto", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoReportHelper");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.util.livephoto.export.SnsLivePhotoExportHelper$exportLivePhoto$1$1");
        return f0Var;
    }
}
