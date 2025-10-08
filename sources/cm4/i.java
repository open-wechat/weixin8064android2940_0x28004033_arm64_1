package cm4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class i implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        m2.j("IPCSyncInvokeTask_AddOfflineCallback", "cpan offline getProcessName:%s", com.tencent.mm.app.z.f51272c);
        Bundle bundle = new Bundle();
        bundle.putString("result", "test");
        return bundle;
    }
}
