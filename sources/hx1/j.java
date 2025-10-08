package hx1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import rd5.t0;

/* loaded from: classes13.dex */
public final class j extends a {

    /* renamed from: b */
    public final q3 f265564b;

    /* renamed from: c */
    public final c f265565c;

    /* renamed from: d */
    public final de5.h f265566d;

    public j() {
        h hVar = new h(this);
        this.f265566d = hVar;
        this.f265565c = new c();
        if (fx1.b.o()) {
            gx1.c.d("key_hellhound_msgQ", new byte[0]);
        }
        i iVar = new i(this, "hellhound_msgq");
        this.f265564b = iVar;
        iVar.setLogging(false);
        ((t0) t0.f344539d).p(hVar);
    }

    @Override // hx1.a
    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        q3 q3Var = this.f265564b;
        Message messageObtainMessage = q3Var.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = bVar;
        q3Var.sendMessage(messageObtainMessage);
    }
}
