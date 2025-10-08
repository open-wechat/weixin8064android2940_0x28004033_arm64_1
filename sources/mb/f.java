package mb;

import android.os.Handler;
import com.qq.wx.voice.embed.recognizer.Grammar;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303727d;

    public f(g gVar, byte b16) {
        this.f303727d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar;
        int i16;
        g gVar = this.f303727d;
        if (gVar.f303728a.begin() != 0) {
            iVar = gVar.f303729b;
            i16 = -102;
        } else {
            Grammar grammar = gVar.f303728a;
            byte[] bArr = gVar.f303730c;
            if (grammar.recognize(bArr, bArr.length) != 0) {
                iVar = gVar.f303729b;
                i16 = -103;
            } else {
                if (gVar.f303728a.end() == 0) {
                    a aVar = new a();
                    if (gVar.f303728a.getResult(aVar) != 0) {
                        gVar.f303729b.a(-105);
                    }
                    Handler handler = gVar.f303729b.f303736b;
                    handler.sendMessage(handler.obtainMessage(200, aVar));
                    return;
                }
                iVar = gVar.f303729b;
                i16 = -104;
            }
        }
        iVar.a(i16);
    }
}
