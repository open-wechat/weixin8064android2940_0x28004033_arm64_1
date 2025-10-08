package pu4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sticker.loader.StickerLoadInfo;

/* loaded from: classes10.dex */
public final class n extends o {

    /* renamed from: h, reason: collision with root package name */
    public final String f330817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(StickerLoadInfo info) {
        super(info);
        kotlin.jvm.internal.o.g(info, "info");
        this.f330817h = "MicroMsg.StickerProcessTask";
    }

    @Override // pj0.d
    public void a() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("load_info", this.f330818f);
        d0.d(a3.f181961b, bundle, l.class, new m(this));
    }

    @Override // pj0.d
    public String d() {
        return this.f330818f.a();
    }

    @Override // pu4.o
    public void e(boolean z16) {
        m2.j(this.f330817h, "onResult: " + d() + ' ' + z16, null);
        super.e(z16);
    }
}
