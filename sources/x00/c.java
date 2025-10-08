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
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f419085d;

    /* renamed from: e, reason: collision with root package name */
    public int f419086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f419087f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f419088g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f419089h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f419090i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ byte[] f419091m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Map map, Context context, boolean z16, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.f419087f = hVar;
        this.f419088g = map;
        this.f419089h = context;
        this.f419090i = z16;
        this.f419091m = bArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f419087f, this.f419088g, this.f419089h, this.f419090i, this.f419091m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419086e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean boolValueOf = Boolean.valueOf(this.f419090i);
            Map map = this.f419088g;
            map.put("isAuthor", boolValueOf);
            byte[] bArr = this.f419091m;
            if (bArr != null) {
                map.put("categoryItem", bArr);
            }
            h hVar2 = this.f419087f;
            this.f419085d = hVar2;
            this.f419086e = 1;
            Object objA = h.a(hVar2, "audio_collection", map, this);
            if (objA == aVar) {
                return aVar;
            }
            hVar = hVar2;
            obj = objA;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            hVar = (h) this.f419085d;
            ResultKt.throwOnFailure(obj);
        }
        this.f419085d = null;
        this.f419086e = 2;
        if (h.b(hVar, (p1) obj, this.f419089h, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
