package x32;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public long f419824d;

    /* renamed from: e, reason: collision with root package name */
    public Object f419825e;

    /* renamed from: f, reason: collision with root package name */
    public int f419826f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f419827g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f419828h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f419829i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k f419830m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f419831n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, long j16, long j17, k kVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f419827g = str;
        this.f419828h = j16;
        this.f419829i = j17;
        this.f419830m = kVar;
        this.f419831n = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f419827g, this.f419828h, this.f419829i, this.f419830m, this.f419831n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|48|(1:(3:5|6|7)(2:8|9))(6:10|11|(1:13)|(1:17)|18|(3:20|(1:22)(1:23)|(1:25))(5:28|42|29|34|35))|26|27|42|29|34|35|(1:(0))) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r2v12, types: [android.media.MediaMetadataRetriever, fo.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17, types: [fo.d] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x32.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
