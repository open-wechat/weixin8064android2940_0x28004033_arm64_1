package rw2;

import android.database.ContentObserver;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a0 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ b0 f350292a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, Handler handler) {
        super(handler);
        this.f350292a = b0Var;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16) {
        b0 b0Var = this.f350292a;
        int streamVolume = b0Var.f350303p.getStreamVolume(3);
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "user vol changed old:%d new:%d max:%d", Integer.valueOf(b0Var.f350305r), Integer.valueOf(streamVolume), Integer.valueOf(b0Var.f350304q));
        b0Var.f350305r = streamVolume;
    }
}
