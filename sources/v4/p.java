package v4;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaSessionCompat$Token f378177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f378178e;

    public p(s sVar, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f378178e = sVar;
        this.f378177d = mediaSessionCompat$Token;
    }

    @Override // java.lang.Runnable
    public void run() {
        android.support.v4.media.session.f fVar;
        s sVar = this.f378178e;
        ArrayList arrayList = (ArrayList) sVar.f378184a;
        boolean zIsEmpty = arrayList.isEmpty();
        MediaSessionCompat$Token mediaSessionCompat$Token = this.f378177d;
        if (!zIsEmpty) {
            synchronized (mediaSessionCompat$Token.f4798d) {
                fVar = mediaSessionCompat$Token.f4800f;
            }
            if (fVar != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c4.e.b((Bundle) it.next(), "extra_session_binder", fVar.asBinder());
                }
            }
            arrayList.clear();
        }
        sVar.f378185b.setSessionToken((MediaSession.Token) mediaSessionCompat$Token.f4799e);
    }
}
