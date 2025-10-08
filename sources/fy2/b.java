package fy2;

import android.content.Context;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f234079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f234080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f234081f;

    public b(Context context, String str, TinkerSyncResponse tinkerSyncResponse) {
        this.f234079d = context;
        this.f234080e = str;
        this.f234081f = tinkerSyncResponse;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.c(this.f234079d, this.f234080e, this.f234081f);
    }
}
