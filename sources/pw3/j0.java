package pw3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j0 implements mr3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f331503a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f331504b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f331505c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f331507e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331508f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mt3.o0 f331509g;

    public j0(Context context, Intent intent, String str, String str2, String str3, int i16, mt3.o0 o0Var) {
        this.f331503a = context;
        this.f331504b = intent;
        this.f331505c = str;
        this.f331506d = str2;
        this.f331507e = str3;
        this.f331508f = i16;
        this.f331509g = o0Var;
    }

    @Override // mr3.a
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAppMarketClick", "com.tencent.mm.plugin.sns.data.SnsAdUtil$4");
        Context context = this.f331503a;
        Intent intent = this.f331504b;
        String str = this.f331505c;
        String str2 = this.f331506d;
        String str3 = this.f331507e;
        int i16 = this.f331508f;
        mt3.o0 o0Var = this.f331509g;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        l0.q0(context, intent, str, "", str2, str3, 2, null, i16, o0Var);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.data.SnsAdUtil");
        SnsMethodCalculate.markEndTimeMs("onAppMarketClick", "com.tencent.mm.plugin.sns.data.SnsAdUtil$4");
    }
}
