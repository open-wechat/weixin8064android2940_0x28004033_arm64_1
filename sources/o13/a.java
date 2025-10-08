package o13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Class f315941d;

    /* renamed from: e */
    public final /* synthetic */ Intent f315942e;

    /* renamed from: f */
    public final /* synthetic */ d f315943f;

    /* renamed from: g */
    public final /* synthetic */ WxaLuckyMoneyBaseUI f315944g;

    public a(WxaLuckyMoneyBaseUI wxaLuckyMoneyBaseUI, Class cls, Intent intent, d dVar) {
        this.f315944g = wxaLuckyMoneyBaseUI;
        this.f315941d = cls;
        this.f315942e = intent;
        this.f315943f = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f315944g.K6(this.f315941d, this.f315942e, this.f315943f);
    }
}
