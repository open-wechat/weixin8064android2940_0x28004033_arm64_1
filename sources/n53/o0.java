package n53;

import com.tencent.mm.plugin.finder.feed.model.fa;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.w30;

/* loaded from: classes2.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f308973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f308974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f308975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f308976g;

    public o0(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16, di5.l lVar) {
        this.f308973d = bArr;
        this.f308974e = bArr2;
        this.f308975f = bArr3;
        this.f308976g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] finderObject = this.f308973d;
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        byte[] lastBuffer = this.f308974e;
        kotlin.jvm.internal.o.g(lastBuffer, "lastBuffer");
        byte[] relatedListLastBuffer = this.f308975f;
        kotlin.jvm.internal.o.g(relatedListLastBuffer, "relatedListLastBuffer");
        di5.l callback = this.f308976g;
        kotlin.jvm.internal.o.g(callback, "callback");
        try {
            com.tencent.mm.protobuf.f from = new FinderObject().parseFrom(finderObject);
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderObject");
            FinderObject finderObject2 = (FinderObject) from;
            oh5.g gVar = fa.f102003d;
            ((fa) ((oh5.n) fa.f102005f).getValue()).a(finderObject2.getId(), finderObject2.getObjectNonceId(), null, ah0.b0.h(lastBuffer), ah0.b0.h(relatedListLastBuffer), new p0(callback, finderObject2));
        } catch (Exception unused) {
            byte[] byteArray = new w30().toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            callback.invoke(byteArray);
            m2.e("MicroMsg.NativeCgiJavaStatic", "fetchContinuePlayNextFeed but finderObject invalid", null);
        }
    }
}
