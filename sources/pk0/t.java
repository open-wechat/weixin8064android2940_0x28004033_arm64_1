package pk0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f327945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f327946f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f327947g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f327948h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f327949i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ qk0.d f327950m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c0 c0Var, String str, String str2, String str3, String str4, qk0.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f327945e = c0Var;
        this.f327946f = str;
        this.f327947g = str2;
        this.f327948h = str3;
        this.f327949i = str4;
        this.f327950m = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f327945e, this.f327946f, this.f327947g, this.f327948h, this.f327949i, this.f327950m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327944d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f327944d = 1;
            if (j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c0 c0Var = this.f327945e;
        ConcurrentHashMap concurrentHashMap = c0Var.E;
        String str = this.f327946f;
        if (concurrentHashMap.containsKey(str)) {
            c0Var.E.remove(str);
            m2.e(c0Var.f327863y, "innerGenerateCover preload, bindFrameSetView timeout, : " + this.f327947g, null);
            ((tk0.d0) ((tk0.s) bv4.n0.c(tk0.s.class))).aa("preloadCover", "endForce", this.f327948h, this.f327949i, this.f327950m.f337756a, this.f327947g, "");
            if (c0Var.E.isEmpty()) {
                if (!c0Var.H || c0Var.f327897t) {
                    m2.j(c0Var.f327863y, "innerGenerateCover preload all force end, but isOnlyPreload is false", null);
                } else {
                    m2.j(c0Var.f327863y, "innerGenerateCover preload all force end, auto destroy biz", null);
                    c0Var.I();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
