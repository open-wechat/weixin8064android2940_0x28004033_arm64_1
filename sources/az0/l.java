package az0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;
import tw4.e1;
import yo.u0;

/* loaded from: classes10.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f10407e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f10407e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f10407e, continuation);
        lVar.f10406d = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f10406d;
        p pVar = this.f10407e;
        bz0.c cVar = pVar.f10418k;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("sourceConfig");
            throw null;
        }
        String str = cVar.f18683c;
        kotlin.jvm.internal.o.d(str);
        if (str.length() == 0) {
            throw new IllegalArgumentException("first start play finish path is empty");
        }
        boolean zH = y0.h(x0Var);
        f0 f0Var = f0.f319900a;
        if (!zH) {
            pVar.g("parse job is cancel");
            return f0Var;
        }
        pVar.f10420m = true;
        if (!pVar.f10421n) {
            c cVar2 = (c) pVar.a(c.class);
            boolean z16 = ((c) pVar.a(c.class)).f10390h;
            pVar.f("parsed no finish case >> parseIsSuccess: " + z16);
            if (z16) {
                zy0.d dVar = pVar.f10417j;
                if (dVar != null) {
                    bz0.c cVar3 = pVar.f10418k;
                    if (cVar3 == null) {
                        kotlin.jvm.internal.o.o("sourceConfig");
                        throw null;
                    }
                    Long l16 = cVar3.f18684d;
                    kotlin.jvm.internal.o.f(l16, "getMediaId(...)");
                    long jLongValue = l16.longValue();
                    u0 u0Var = cVar2.f10391i;
                    kotlin.jvm.internal.o.d(u0Var);
                    dVar.b(jLongValue, u0Var);
                }
                pVar.f10422o = true;
                ThumbPlayerViewContainer thumbPlayerViewContainer = pVar.f10414g;
                if (thumbPlayerViewContainer == null) {
                    kotlin.jvm.internal.o.o("tpPlayerView");
                    throw null;
                }
                bz0.c cVar4 = pVar.f10418k;
                if (cVar4 == null) {
                    kotlin.jvm.internal.o.o("sourceConfig");
                    throw null;
                }
                thumbPlayerViewContainer.setVideoPath(cVar4.f18683c);
            } else {
                fs4.m.b(fs4.m.f233264a, "play_local_live_photo", -1, 0L, null, 12, null);
                zy0.d dVar2 = pVar.f10417j;
                if (dVar2 != null) {
                    bz0.c cVar5 = pVar.f10418k;
                    if (cVar5 == null) {
                        kotlin.jvm.internal.o.o("sourceConfig");
                        throw null;
                    }
                    Long l17 = cVar5.f18684d;
                    kotlin.jvm.internal.o.f(l17, "getMediaId(...)");
                    long jLongValue2 = l17.longValue();
                    u0 u0Var2 = cVar2.f10391i;
                    kotlin.jvm.internal.o.d(u0Var2);
                    dVar2.a(jLongValue2, u0Var2.f438078a.f438064b);
                }
                h hVar = (h) pVar.a(h.class);
                hVar.f("showErrorTipAlert " + hVar.f10401f);
                if (hVar.f10401f) {
                    Context contextB = hVar.b();
                    String tips = hVar.f10402g;
                    kotlin.jvm.internal.o.g(tips, "tips");
                    e1.D(contextB, tips, "", is4.a.r(contextB, R.string.f46425vi), false, cz0.a.f206985d);
                }
            }
        }
        return f0Var;
    }
}
