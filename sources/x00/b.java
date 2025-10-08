package x00;

import android.content.Context;
import bd0.p1;
import di5.p;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f419079d;

    /* renamed from: e, reason: collision with root package name */
    public int f419080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f419081f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f419082g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f419083h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f419084i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, Map map, Context context, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f419081f = hVar;
        this.f419082g = map;
        this.f419083h = context;
        this.f419084i = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f419081f, this.f419082g, this.f419083h, this.f419084i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419080e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Map map = this.f419082g;
            byte[] bArr = this.f419084i;
            if (bArr != null) {
                map.put("categoryItem", bArr);
            }
            hVar = this.f419081f;
            this.f419079d = hVar;
            this.f419080e = 1;
            obj = h.a(hVar, "audio_author_category", map, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            hVar = (h) this.f419079d;
            ResultKt.throwOnFailure(obj);
        }
        this.f419079d = null;
        this.f419080e = 2;
        if (h.b(hVar, (p1) obj, this.f419083h, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
