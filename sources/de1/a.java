package de1;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.utils.s0;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import m51.q;
import m51.u;

/* loaded from: classes12.dex */
public class a extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210310a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Looper looper) {
        super(looper);
        this.f210310a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (1000 == message.what) {
            String str = (String) message.obj;
            int i16 = message.arg1;
            if (this.f210310a.f210312b != null) {
                q qVar = (q) this.f210310a.f210312b;
                p0 p0Var = qVar.f302649a;
                int i17 = p0Var.f86340p;
                if (p0Var.f86341q == null) {
                    m2.e("MicroMsg.JsApiShowKeyboard", "dispatchKBValue(%s), but get NULL inputWidget", qVar.f302650b);
                    return;
                }
                m5 uVar = new u();
                HashMap map = new HashMap();
                map.put("value", s0.d(str));
                map.put("data", qVar.f302652d.F(i17));
                map.put("cursor", Integer.valueOf(i16));
                map.put("inputId", Integer.valueOf(i17));
                map.put("keyCode", Integer.valueOf(p0Var.f86341q.getLastKeyPressed()));
                uVar.t(map);
                qVar.f302651c.j(uVar, null);
            }
        }
    }
}
