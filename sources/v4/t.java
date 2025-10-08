package v4;

import android.content.Context;
import android.service.media.MediaBrowserService;

/* loaded from: classes11.dex */
public class t extends r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f378188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Context context) {
        super(uVar, context);
        this.f378188e = uVar;
    }

    @Override // android.service.media.MediaBrowserService
    public void onLoadItem(String str, MediaBrowserService.Result result) {
        a0 a0Var = new a0(result);
        n nVar = this.f378188e.f378189e.f7378e;
        a0Var.a(null);
    }
}
