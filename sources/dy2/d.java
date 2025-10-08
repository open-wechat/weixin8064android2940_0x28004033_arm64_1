package dy2;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes.dex */
public class d implements com.tencent.mm.wallet_core.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f217010a;

    public d(boolean z16) {
        this.f217010a = z16;
    }

    @Override // com.tencent.mm.wallet_core.g
    public Intent onProcessEnd(int i16, Bundle bundle) {
        if (this.f217010a) {
            g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 0, 0, 0, 1);
        } else {
            g0.INSTANCE.c(15191, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1);
        }
        return new Intent();
    }
}
