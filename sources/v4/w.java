package v4;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import androidx.media.MediaBrowserServiceCompat;

/* loaded from: classes11.dex */
public class w extends t {

    /* renamed from: f */
    public final /* synthetic */ x f378193f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, Context context) {
        super(xVar, context);
        this.f378193f = xVar;
    }

    @Override // android.service.media.MediaBrowserService
    public void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        android.support.v4.media.session.y.a(bundle);
        x xVar = this.f378193f;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = xVar.f378194f;
        n nVar = mediaBrowserServiceCompat.f7378e;
        mediaBrowserServiceCompat.getClass();
        a0 a0Var = new a0(result);
        xVar.getClass();
        v vVar = new v(xVar, str, a0Var, bundle);
        MediaBrowserServiceCompat mediaBrowserServiceCompat2 = xVar.f378194f;
        n nVar2 = mediaBrowserServiceCompat2.f7378e;
        vVar.f378198d = 1;
        mediaBrowserServiceCompat2.a0(str, vVar);
        xVar.f378194f.getClass();
    }
}
