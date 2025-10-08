package cc2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22639d;

    /* renamed from: e */
    public Object f22640e;

    /* renamed from: f */
    public int f22641f;

    /* renamed from: g */
    public /* synthetic */ boolean f22642g;

    /* renamed from: h */
    public final /* synthetic */ View f22643h;

    /* renamed from: i */
    public final /* synthetic */ boolean f22644i;

    /* renamed from: m */
    public final /* synthetic */ y f22645m;

    /* renamed from: n */
    public final /* synthetic */ LoadingSwitchBtn f22646n;

    /* renamed from: o */
    public final /* synthetic */ boolean f22647o;

    /* renamed from: p */
    public final /* synthetic */ p8 f22648p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(View view, boolean z16, y yVar, LoadingSwitchBtn loadingSwitchBtn, boolean z17, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22643h = view;
        this.f22644i = z16;
        this.f22645m = yVar;
        this.f22646n = loadingSwitchBtn;
        this.f22647o = z17;
        this.f22648p = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f22643h, this.f22644i, this.f22645m, this.f22646n, this.f22647o, this.f22648p, continuation);
        tVar.f22642g = ((Boolean) obj).booleanValue();
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f22641f;
        if (i17 != 0) {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f22642g;
        View view = this.f22643h;
        y yVar = this.f22645m;
        if (z16 && this.f22644i) {
            yVar.t(1, this.f22646n.f197967x ? 1 : 2, !this.f22647o ? 1 : 0);
            i16 = 0;
        } else {
            i16 = 8;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentOption$addItem$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/moreaction/AnchorCommentOption$addItem$1$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        dc2.e.e(yVar, false, 1, null);
        p8 p8Var = this.f22648p;
        this.f22639d = p8Var;
        this.f22640e = yVar;
        this.f22642g = z16;
        this.f22641f = 1;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        p8Var.i(8, !z16, yVar.k(), new s(z16, yVar, p8Var, new us4.n(rVar)));
        Object objI = rVar.i();
        return objI == aVar ? aVar : objI;
    }
}
