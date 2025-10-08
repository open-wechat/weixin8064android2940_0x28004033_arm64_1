package hy4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ix4.c0;
import ix4.k0;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class t implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f265762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f265763b;

    public t(s sVar, p pVar) {
        this.f265763b = sVar;
        this.f265762a = pVar;
    }

    @Override // hy4.n
    public void next() {
        o oVar = this.f265763b.f265758f;
        p pVar = this.f265762a;
        hz4.a aVar = (hz4.a) oVar;
        aVar.getClass();
        int i16 = pVar.f265749f;
        hz4.e eVar = aVar.f265876c;
        eVar.getClass();
        eVar.f265893d = pVar.f265747d;
        LinkedList linkedList = (LinkedList) pVar.f265746c;
        if (linkedList.size() > 0) {
            i8 i8Var = (i8) linkedList.get(0);
            if (i8Var != null) {
                i8Var.getCreateTime();
                eVar.getClass();
            }
            i8 i8Var2 = (i8) linkedList.get(linkedList.size() - 1);
            if (i8Var2 != null) {
                i8Var2.getCreateTime();
                eVar.getClass();
                i8Var2.L0();
                eVar.getClass();
            }
        }
        s sVar = this.f265763b;
        m mVar = sVar.f265756d;
        ((c0) ((k0) sVar.f265760h.f265769f.f315255c.a(k0.class))).i0("sendFinishMessage", this.f265763b.f265756d);
        s sVar2 = this.f265763b;
        p pVar2 = this.f265762a;
        synchronized (sVar2.f265760h) {
            if (sVar2.f265759g.get()) {
                m2.s("MicroMsg.ChattingLoader.ListDataLoader", "has cancel!", null);
                return;
            }
            Message message = new Message();
            message.what = 1;
            message.obj = pVar2;
            if (sVar2.f265757e && Looper.myLooper() == Looper.getMainLooper()) {
                sVar2.f265760h.f265766c.handleMessage(message);
            } else {
                sVar2.f265760h.f265766c.sendMessage(message);
            }
        }
    }
}
