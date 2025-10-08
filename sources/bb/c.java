package bb;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.tencent.rtmp.TXLiveConstants;
import dq2.l;

/* loaded from: classes10.dex */
public class c extends Handler {

    /* renamed from: a */
    public final /* synthetic */ e f13958a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, Looper looper) {
        super(looper);
        this.f13958a = eVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16;
        int i17 = message.what;
        e eVar = this.f13958a;
        if (i17 == 1) {
            d dVar = eVar.f13962d;
            if (dVar != null) {
                ((l) dVar).b(1, eVar.f13963e, -1);
                return;
            }
            return;
        }
        if (i17 == 2) {
            d dVar2 = eVar.f13962d;
            if (dVar2 != null) {
                ((l) dVar2).b(2, eVar.f13963e, -1);
                return;
            }
            return;
        }
        if (i17 == 3) {
            d dVar3 = eVar.f13962d;
            if (dVar3 != null) {
                ((l) dVar3).b(3, eVar.f13963e, -1);
                return;
            }
            return;
        }
        if (i17 == 6) {
            d dVar4 = eVar.f13962d;
            if (dVar4 != null) {
                ((l) dVar4).a(0, message.arg1, eVar.f13963e, -1);
            }
            removeMessages(8);
            return;
        }
        if (i17 != 7) {
            if (i17 != 8) {
                return;
            }
            d dVar5 = eVar.f13962d;
            if (dVar5 != null) {
                ((l) dVar5).a(2001, -1, eVar.f13963e, -1);
            }
            removeMessages(8);
            c cVar = eVar.f13961c;
            if (cVar != null) {
                cVar.removeMessages(8);
            }
            try {
                ((h) eVar.f13959a).c(eVar.f13960b);
                return;
            } catch (RemoteException unused) {
                return;
            }
        }
        d dVar6 = eVar.f13962d;
        if (dVar6 != null) {
            switch (message.arg1) {
                case 2001:
                    i16 = 2002;
                    break;
                case 2002:
                    i16 = 2003;
                    break;
                case 2003:
                case TXLiveConstants.PLAY_EVT_PLAY_END /* 2006 */:
                    i16 = TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
                    break;
                case 2004:
                    i16 = 2000;
                    break;
                case TXLiveConstants.PLAY_EVT_PLAY_PROGRESS /* 2005 */:
                    i16 = TXLiveConstants.PLAY_EVT_PLAY_END;
                    break;
                default:
                    i16 = 2020;
                    break;
            }
            ((l) dVar6).a(i16, -1, eVar.f13963e, -1);
        }
        removeMessages(8);
    }
}
