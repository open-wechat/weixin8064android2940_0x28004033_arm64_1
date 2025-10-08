package xp4;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class i0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final String f425986d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f425987e;

    public i0(String str, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f425986d = str;
        this.f425987e = q3Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "CdnImageView_download";
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str = this.f425986d;
        byte[] bArrT0 = x8.t0(str);
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putByteArray("k_data", bArrT0);
        bundle.putString("k_url", str);
        messageObtain.setData(bundle);
        this.f425987e.sendMessage(messageObtain);
    }
}
