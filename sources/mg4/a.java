package mg4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class a implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f304918a;

    public a(Context context) {
        this.f304918a = context;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        m2.j("MicroMsg.PayUUtil", "hy: user clicked the span", null);
        r1.Y(this.f304918a, "https://www.payu.co.za/wechat/terms-and-conditions/", true);
    }
}
