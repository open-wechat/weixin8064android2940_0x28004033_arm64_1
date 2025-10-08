package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class p3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ ReadMailUI f16079d;

    public p3(ReadMailUI readMailUI) {
        this.f16079d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        ReadMailUI readMailUI = this.f16079d;
        if (readMailUI.isFinishing() || readMailUI.isDestroyed()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new o3(this, bundle));
    }
}
