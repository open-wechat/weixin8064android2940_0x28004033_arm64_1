package cq2;

import android.os.Message;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class y0 implements n3 {

    /* renamed from: d */
    public final /* synthetic */ d1 f205390d;

    public y0(d1 d1Var) {
        this.f205390d = d1Var;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (1 != message.what) {
            return false;
        }
        String string = message.getData().getString("rsaKey");
        if (TextUtils.isEmpty(string)) {
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "handleMessage msg.what=" + message.what + " rsaKey is null", null);
            x3.h(new x0(this));
        }
        this.f205390d.f205284c.doSceneProgress(new eq2.e(string), false);
        return true;
    }
}
