package mh1;

import android.content.Intent;
import com.tencent.mm.ui.rc;

/* loaded from: classes7.dex */
public final class e implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kh1.h f304944a;

    public e(kh1.h hVar) {
        this.f304944a = hVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("deviceId") : null;
        kh1.h hVar = this.f304944a;
        if (i16 != 0) {
            if (!(stringExtra == null || stringExtra.length() == 0)) {
                hVar.a(stringExtra);
                return;
            }
        }
        hVar.onFailed(-2);
    }
}
