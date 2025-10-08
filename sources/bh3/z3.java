package bh3;

import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class z3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16171d;

    public z3(ReadMailUI readMailUI) {
        this.f16171d = readMailUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str = com.tencent.mm.sdk.platformtools.a3.f181961b;
        ReadMailUI readMailUI = this.f16171d;
        com.tencent.mm.ipcinvoker.d0.d(str, new IPCLong(readMailUI.F), wg3.d.class, new b4(readMailUI));
        return true;
    }
}
