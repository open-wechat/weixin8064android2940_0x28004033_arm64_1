package bh3;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class u3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16130d;

    public u3(ReadMailUI readMailUI) {
        this.f16130d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        ReadMailUI readMailUI = this.f16130d;
        if (readMailUI.isFinishing() || readMailUI.isDestroyed()) {
            return;
        }
        readMailUI.M = iPCInteger.f64404d;
        com.tencent.mm.sdk.platformtools.x3.h(new t3(this));
    }
}
