package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;

/* loaded from: classes11.dex */
public class u extends t {
    @Override // android.support.v4.media.session.r
    public MediaSession e(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str, bundle);
    }
}
