package mx3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f307657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f307658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f307659f;

    public w0(String str, Context context, int i16) {
        this.f307657d = str;
        this.f307658e = context;
        this.f307659f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$3");
        m2.j("AdLandingPagesParseHelper", "jumpNative() use old xml", null);
        z0.y(this.f307657d, gl.m.COL_ADXML, this.f307658e, false, this.f307659f);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper$3");
        return f0Var;
    }
}
