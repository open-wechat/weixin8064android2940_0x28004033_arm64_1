package h63;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes13.dex */
public class i implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f259369d;

    public i(j jVar) {
        this.f259369d = jVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        j jVar = this.f259369d;
        switch (i16) {
            case 1:
                m2.j("MicroMsg.VideoPlayer", "%s call prepared ", jVar.d());
                c cVar = jVar.f259376g;
                if (cVar != null) {
                    cVar.onPrepared();
                    break;
                }
                break;
            case 2:
                m2.j("MicroMsg.VideoPlayer", "%s call completion ", jVar.d());
                c cVar2 = jVar.f259376g;
                if (cVar2 != null) {
                    cVar2.onCompletion();
                    break;
                }
                break;
            case 3:
                m2.j("MicroMsg.VideoPlayer", "%s call seek completion ", jVar.d());
                c cVar3 = jVar.f259376g;
                if (cVar3 != null) {
                    cVar3.onSeekComplete();
                    break;
                }
                break;
            case 4:
                m2.j("MicroMsg.VideoPlayer", "%s call video size changed size [%d, %d] degrees[%d]", jVar.d(), Integer.valueOf(message.arg1), Integer.valueOf(message.arg2), Integer.valueOf(((Integer) message.obj).intValue()));
                c cVar4 = jVar.f259376g;
                if (cVar4 != null) {
                    cVar4.a(message.arg1, message.arg2, ((Integer) message.obj).intValue());
                    break;
                }
                break;
            case 5:
                m2.e("MicroMsg.VideoPlayer", "%s call play error [%d, %d]", jVar.d(), Integer.valueOf(message.arg1), Integer.valueOf(message.arg2));
                c cVar5 = jVar.f259376g;
                if (cVar5 != null) {
                    cVar5.onError(message.arg1, message.arg2);
                    break;
                }
                break;
            case 6:
                try {
                    j.a(jVar);
                    break;
                } catch (Exception unused) {
                    return false;
                }
            default:
                m2.s("MicroMsg.VideoPlayer", "%s it has no idea for msg %d ", jVar.d(), Integer.valueOf(i16));
                break;
        }
        return false;
    }
}
