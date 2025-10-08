package ib3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes10.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f269193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f269194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cc4.a f269195f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f269196g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f269197h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, long j16, cc4.a aVar2, Bitmap bitmap, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f269193d = aVar;
        this.f269194e = j16;
        this.f269195f = aVar2;
        this.f269196g = bitmap;
        this.f269197h = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f269193d, this.f269194e, this.f269195f, this.f269196g, this.f269197h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = this.f269193d;
        Set set = aVar2.f269186c;
        long j16 = this.f269194e;
        set.remove(new Long(j16));
        StringBuilder sb6 = new StringBuilder();
        cc4.a aVar3 = this.f269195f;
        sb6.append(aVar3);
        sb6.append(" receives ");
        sb6.append(j16);
        m2.j("MicroMsg.ThumbCachedLoader", sb6.toString(), null);
        Bitmap bitmap = this.f269196g;
        if (bitmap != null) {
            this.f269197h.f269212d.put(new b(aVar3, j16), bitmap);
            aVar2.f269187d.add(new Long(j16));
            aVar2.f269188e.g(new Long(j16));
        }
        return f0.f319900a;
    }
}
