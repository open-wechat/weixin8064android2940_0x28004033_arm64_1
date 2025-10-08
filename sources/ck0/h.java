package ck0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import vh5.l;

/* loaded from: classes9.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f24407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f24407d = jSONObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f24407d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return com.tencent.mm.sdk.platformtools.j.e(this.f24407d.optString("imageUrl"));
    }
}
