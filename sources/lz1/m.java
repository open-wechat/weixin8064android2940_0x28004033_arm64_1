package lz1;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class m extends q3 {

    /* renamed from: a */
    public final /* synthetic */ w f301505a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(w wVar, Looper looper) {
        super(looper);
        this.f301505a = wVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 0) {
            return;
        }
        m2.j("MicroMsg.NumberFaceMotion", "hy: refresh number", null);
        this.f301505a.p();
    }
}
