package androidx.compose.ui.platform;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes11.dex */
public final class o5 extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk5.w f6365a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(zk5.w wVar, Handler handler) {
        super(handler);
        this.f6365a = wVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z16, Uri uri) {
        this.f6365a.g(oh5.f0.f319900a);
    }
}
