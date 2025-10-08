package hd3;

import com.tencent.mm.autogen.events.SendMsgSuccessEvent;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SendMsgSuccessEvent f260688d;

    /* renamed from: e */
    public final /* synthetic */ k f260689e;

    public i(k kVar, SendMsgSuccessEvent sendMsgSuccessEvent) {
        this.f260689e = kVar;
        this.f260688d = sendMsgSuccessEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        i8 i8Var = this.f260688d.f52097g.f213874a;
        String strV0 = i8Var.V0();
        if (!(d3.w4(strV0) || d3.j4(strV0)) || d3.E3(strV0)) {
            this.f260689e.r(i8Var);
        }
    }
}
