package mg4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.a4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import mq4.v;

/* loaded from: classes10.dex */
public class b implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f304919a;

    public b(Context context) {
        this.f304919a = context;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) {
        m2.j("MicroMsg.PayUUtil", "hy: user clicked the tos span", null);
        r1.Y(this.f304919a, v.f306282a, true);
    }
}
