package su4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class n extends k implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public j f359254d;

    public n(int i16, byte[] bArr, byte[] bArr2, c65.b bVar, j jVar) {
        this.f359254d = jVar;
        if (bVar != null) {
            bVar.keep(this);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("type", i16);
        bundle.putByteArray("page_buff", bArr);
        bundle.putByteArray("ctx_buff", bArr2);
        d0.d(a3.f181961b, bundle, r.class, new m(this));
    }

    @Override // c65.a
    public void dead() {
        this.f359254d = null;
    }
}
