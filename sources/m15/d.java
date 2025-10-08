package m15;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.n3;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class d implements n3 {

    /* renamed from: d */
    public final /* synthetic */ e f301995d;

    public d(e eVar) {
        this.f301995d = eVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        o.g(msg, "msg");
        Object obj = msg.obj;
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.ui.inflate.WxAsyncLayoutInflater.InflateRequest");
        a aVar = (a) obj;
        this.f301995d.getClass();
        aVar.f301991e = null;
        aVar.f301987a = null;
        aVar.f301988b = null;
        aVar.f301989c = 0;
        aVar.f301990d = null;
        e.f301996f.b(aVar);
        return true;
    }
}
