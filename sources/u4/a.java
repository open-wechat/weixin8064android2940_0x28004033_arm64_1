package u4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public class a extends Handler {

    /* renamed from: a */
    public final /* synthetic */ d f369733a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Looper looper) {
        super(looper);
        this.f369733a = dVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int size;
        b[] bVarArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        d dVar = this.f369733a;
        while (true) {
            synchronized (dVar.f369743b) {
                size = dVar.f369745d.size();
                if (size <= 0) {
                    return;
                }
                bVarArr = new b[size];
                dVar.f369745d.toArray(bVarArr);
                dVar.f369745d.clear();
            }
            for (int i16 = 0; i16 < size; i16++) {
                b bVar = bVarArr[i16];
                int size2 = bVar.f369735b.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    c cVar = (c) bVar.f369735b.get(i17);
                    if (!cVar.f369739d) {
                        cVar.f369737b.onReceive(dVar.f369742a, bVar.f369734a);
                    }
                }
            }
        }
    }
}
