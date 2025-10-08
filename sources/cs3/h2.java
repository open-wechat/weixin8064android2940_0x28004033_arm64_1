package cs3;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f205771d;

    /* renamed from: e */
    public final /* synthetic */ String f205772e;

    /* renamed from: f */
    public final /* synthetic */ String f205773f;

    /* renamed from: g */
    public final /* synthetic */ String f205774g;

    /* renamed from: h */
    public final /* synthetic */ i2 f205775h;

    /* renamed from: i */
    public final /* synthetic */ String f205776i;

    public h2(Activity activity, String str, String str2, String str3, i2 i2Var, String str4) {
        this.f205771d = activity;
        this.f205772e = str;
        this.f205773f = str2;
        this.f205774g = str3;
        this.f205775h = i2Var;
        this.f205776i = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1");
        rx3.d.f350616a.a((FragmentActivity) this.f205771d, this.f205772e, this.f205773f, this.f205774g, new g2(this.f205775h, this.f205776i));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestPhoneNumber$doAction$1");
    }
}
