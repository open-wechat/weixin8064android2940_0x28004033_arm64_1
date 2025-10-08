package w63;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class q extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f389315a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, Looper looper) {
        super(looper);
        this.f389315a = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        u uVar = this.f389315a;
        h hVar = uVar.f389333l;
        if (hVar != null) {
            hVar.a();
            uVar.f389333l = null;
        }
    }
}
