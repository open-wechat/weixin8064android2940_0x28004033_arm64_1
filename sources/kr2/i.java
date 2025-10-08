package kr2;

import bv4.n0;
import com.tencent.mm.flutter.plugin.proto.p0;
import com.tencent.mm.sdk.platformtools.z2;
import di5.p;
import ia0.t0;
import ja0.d0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import p64.n;
import vh5.l;

/* loaded from: classes9.dex */
public final class i extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f293756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f293757e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f293756d = jVar;
        this.f293757e = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f293756d, this.f293757e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            p0 p0Var = new p0();
            p0Var.parseFrom(this.f293757e);
            String strA = z2.a(p0Var.f64074n);
            d0 d0Var = (d0) n0.c(d0.class);
            String id6 = p0Var.f64067d;
            o.f(id6, "id");
            String mediaUrl = p0Var.f64074n;
            o.f(mediaUrl, "mediaUrl");
            ((t0) d0Var).getClass();
            String strG = n.f325388a.g("video", id6, mediaUrl);
            o.d(strG);
            q64.c cVar = q64.c.f333499a;
            o.d(strA);
            String mediaUrl2 = p0Var.f64074n;
            o.f(mediaUrl2, "mediaUrl");
            this.f293756d.getClass();
            return cVar.b(strA, mediaUrl2, strG, 0, "xV2", "", "", "", null, "MicroMsg.TextStatusCdnTaskFactory");
        } catch (Exception unused) {
            return null;
        }
    }
}
