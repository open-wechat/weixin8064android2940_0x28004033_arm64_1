package pw3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i0 implements mr3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f331490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f331491b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f331492c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f331493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ADInfo f331494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f331495f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f331496g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mt3.o0 f331497h;

    public i0(Context context, Intent intent, String str, SnsInfo snsInfo, ADInfo aDInfo, String str2, int i16, mt3.o0 o0Var) {
        this.f331490a = context;
        this.f331491b = intent;
        this.f331492c = str;
        this.f331493d = snsInfo;
        this.f331494e = aDInfo;
        this.f331495f = str2;
        this.f331496g = i16;
        this.f331497h = o0Var;
    }

    @Override // mr3.a
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAppMarketClick", "com.tencent.mm.plugin.sns.data.SnsAdUtil$3");
        Context context = this.f331490a;
        Intent intent = this.f331491b;
        String str = this.f331492c;
        String strValueOf = String.valueOf(this.f331493d.field_snsId);
        String str2 = this.f331494e.uxInfo;
        String str3 = this.f331495f;
        SnsInfo snsInfo = this.f331493d;
        int i16 = this.f331496g;
        mt3.o0 o0Var = this.f331497h;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        l0.q0(context, intent, str, strValueOf, str2, str3, 2, snsInfo, i16, o0Var);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        SnsMethodCalculate.markEndTimeMs("onAppMarketClick", "com.tencent.mm.plugin.sns.data.SnsAdUtil$3");
    }
}
