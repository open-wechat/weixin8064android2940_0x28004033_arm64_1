package hd3;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SendMsgFailEvent f260686d;

    /* renamed from: e */
    public final /* synthetic */ k f260687e;

    public h(k kVar, SendMsgFailEvent sendMsgFailEvent) {
        this.f260687e = kVar;
        this.f260686d = sendMsgFailEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        i8 i8Var = this.f260686d.f52095g.f213711a;
        String strV0 = i8Var.V0();
        if (!(d3.w4(strV0) || d3.j4(strV0)) || d3.E3(strV0)) {
            this.f260687e.q(i8Var);
        }
    }
}
