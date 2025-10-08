package ke2;

import com.tencent.mm.plugin.finder.live.widget.bv;
import com.tencent.mm.plugin.finder.live.widget.requestsong.FinderLiveRequestedSongPlayListTabView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import od2.j7;
import od2.k7;
import od2.y7;
import wq4.eq1;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288898d;

    /* renamed from: e */
    public /* synthetic */ Object f288899e;

    /* renamed from: f */
    public final /* synthetic */ k72.r0 f288900f;

    /* renamed from: g */
    public final /* synthetic */ FinderLiveRequestedSongPlayListTabView f288901g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(k72.r0 r0Var, FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView, Continuation continuation) {
        super(2, continuation);
        this.f288900f = r0Var;
        this.f288901g = finderLiveRequestedSongPlayListTabView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o0 o0Var = new o0(this.f288900f, this.f288901g, continuation);
        o0Var.f288899e = obj;
        return o0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((com.tencent.mm.protobuf.g) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objR3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288898d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) this.f288899e;
            this.f288898d = 1;
            objR3 = this.f288900f.R3(gVar, false, this);
            if (objR3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objR3 = obj;
        }
        eq1 eq1Var = (eq1) objR3;
        FinderLiveRequestedSongPlayListTabView finderLiveRequestedSongPlayListTabView = this.f288901g;
        y7 y7Var = finderLiveRequestedSongPlayListTabView.f113049g;
        if (y7Var == null) {
            kotlin.jvm.internal.o.o("rvAdapter");
            throw null;
        }
        List list = eq1Var != null ? eq1Var.f398395d : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        ArrayList arrayList = (ArrayList) y7Var.f318736p;
        int size = arrayList.size() - 1;
        if (size < 0) {
            size = 0;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new j7(k7.f318335e, (sq1) it.next(), null, 4, null));
        }
        arrayList.addAll(size, arrayList2);
        y7Var.notifyItemRangeInserted(size, list.size());
        bv bvVar = finderLiveRequestedSongPlayListTabView.f113047e;
        if (bvVar != null) {
            bvVar.d();
        }
        return new oh5.l(eq1Var != null ? eq1Var.f398396e : null, new Integer(eq1Var != null ? eq1Var.f398397f : 0));
    }
}
