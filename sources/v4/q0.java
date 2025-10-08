package v4;

import android.media.session.MediaSessionManager;

/* loaded from: classes11.dex */
public final class q0 extends r0 {
    public q0(String str, int i16, int i17) {
        super(str, i16, i17);
        new MediaSessionManager.RemoteUserInfo(str, i16, i17);
    }

    public q0(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
    }
}
