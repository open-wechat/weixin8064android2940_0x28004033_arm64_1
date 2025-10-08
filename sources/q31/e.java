package q31;

import android.database.ContentObserver;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f332862a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Handler handler) {
        super(handler);
        this.f332862a = fVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        f fVar = this.f332862a;
        int streamVolume = fVar.f332866d.getStreamVolume(3);
        m2.j("MicroMsg.GameRecordAudioLogic", "user vol changed old:%d new:%d max:%d", Integer.valueOf(fVar.f332868f), Integer.valueOf(streamVolume), Integer.valueOf(fVar.f332867e));
        fVar.f332868f = streamVolume;
    }
}
