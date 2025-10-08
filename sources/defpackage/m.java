package defpackage;

import com.tencent.maas.camstudio.MJCDNDownloadRequest;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes5.dex */
public final class m extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f301577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str) {
        super(1);
        this.f301577d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJCDNDownloadRequest it = (MJCDNDownloadRequest) obj;
        o.g(it, "it");
        return Boolean.valueOf(o.b(it.f29377a, this.f301577d));
    }
}
