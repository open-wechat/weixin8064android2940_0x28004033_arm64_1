package fi0;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.rc;

/* loaded from: classes3.dex */
public final class q implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f229496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ us4.n f229497b;

    public q(boolean z16, us4.n nVar) {
        this.f229496a = z16;
        this.f229497b = nVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        m2.j("FinderLiveScreenRecordHelper", "#requestPermission onResult resultCode=" + i16, null);
        h hVar = new h(false, null, 0, false, null, 0L, null, 0, 0, null, null, null, null, null, 16383, null);
        boolean z16 = i16 == -1;
        hVar.f229442a = z16;
        hVar.f229445d = this.f229496a;
        if (z16 && intent != null) {
            hVar.f229443b = intent;
        }
        hVar.f229444c = i16;
        this.f229497b.a(hVar);
    }
}
