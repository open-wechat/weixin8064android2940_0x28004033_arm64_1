package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class g4 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ ReadMailUI f16009d;

    public g4(ReadMailUI readMailUI) {
        this.f16009d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        ReadMailUI readMailUI = this.f16009d;
        if (readMailUI.isFinishing() || readMailUI.isDestroyed()) {
            return;
        }
        String string = bundle.getString("mail_id");
        if (readMailUI.f145713g.f423394a.equals(string)) {
            com.tencent.mm.sdk.platformtools.x3.h(new e4(this, bundle, string));
        }
    }
}
