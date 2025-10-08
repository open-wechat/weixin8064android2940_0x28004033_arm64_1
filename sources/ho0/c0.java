package ho0;

import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f263500d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f263501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f263502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f263503g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(List list, o0 o0Var, Continuation continuation) {
        super(2, continuation);
        this.f263502f = list;
        this.f263503g = o0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c0 c0Var = new c0(this.f263502f, this.f263503g, continuation);
        c0Var.f263501e = obj;
        return c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f263500d;
        o0 o0Var = this.f263503g;
        boolean z16 = true;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f263501e;
            List list = this.f263502f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new b0(o0Var, (ClipSegment) it.next(), null), 3, null));
            }
            this.f263500d = 1;
            obj = kotlinx.coroutines.h.a(arrayList, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z16 = false;
        } else {
            Iterator it5 = iterable.iterator();
            while (it5.hasNext()) {
                if (((ko0.d) it5.next()) != null) {
                    break;
                }
            }
            z16 = false;
        }
        if (!z16) {
            m2.j("VideoSubtitleService", "automaticSubtitles: not any group", null);
            o0Var.f263571c.c(o0Var.f263573e.a());
        }
        return oh5.f0.f319900a;
    }
}
