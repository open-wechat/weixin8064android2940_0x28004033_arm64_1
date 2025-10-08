package ib;

import android.os.Message;
import java.util.HashMap;

/* loaded from: classes14.dex */
public abstract class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final String f269034a;

    /* renamed from: b, reason: collision with root package name */
    public final d f269035b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f269036c;

    public a(d dVar, j jVar, HashMap map, String str) {
        this.f269034a = "";
        this.f269035b = dVar;
        this.f269036c = map;
        this.f269034a = str;
        HashMap map2 = dVar.f269053a;
        if (map2 != null) {
            map2.put(str, jVar);
        }
    }

    public abstract void a(c cVar);

    public void b(c cVar) {
        this.f269036c.remove(this.f269034a);
        byte[] bArr = cVar.f269050g;
        d dVar = this.f269035b;
        if (bArr == null) {
            Message message = new Message();
            message.what = 4;
            message.obj = this;
            dVar.sendMessage(message);
            return;
        }
        c(bArr, cVar);
        Message message2 = new Message();
        message2.what = 3;
        message2.obj = this;
        dVar.sendMessage(message2);
    }

    public abstract void c(byte[] bArr, c cVar);

    public abstract void d(byte[] bArr, int i16, long j16, c cVar);

    public abstract void e(c cVar);
}
