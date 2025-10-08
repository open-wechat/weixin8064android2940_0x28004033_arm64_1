package y62;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.plugin.v10;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.en1;

/* loaded from: classes.dex */
public final class wn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zn f432091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn(zn znVar, Continuation continuation) {
        super(2, continuation);
        this.f432091d = znVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wn(this.f432091d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, Resources.NotFoundException {
        wn wnVar = (wn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wnVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        LinkedList list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        zn znVar = this.f432091d;
        en1 en1Var = znVar.f432358n;
        if ((en1Var == null || (list = en1Var.getList(1)) == null || !(list.isEmpty() ^ true)) ? false : true) {
            en1 en1Var2 = znVar.f432358n;
            if (en1Var2 != null) {
                com.tencent.mm.plugin.finder.live.widget.zs zsVarO3 = znVar.O3();
                if (zsVarO3 != null) {
                    com.tencent.mm.plugin.finder.live.widget.d0.J(zsVarO3, null, false, 0, 7, null);
                }
                com.tencent.mm.plugin.finder.live.widget.zs zsVarO32 = znVar.O3();
                if (zsVarO32 != null) {
                    LinkedList list2 = en1Var2.getList(1);
                    kotlin.jvm.internal.o.f(list2, "getItem_list(...)");
                    zsVarO32.K = list2;
                    ((com.tencent.mm.plugin.finder.live.widget.qs) ((oh5.n) zsVarO32.U).getValue()).notifyDataSetChanged();
                    zsVarO32.V();
                }
            }
        } else {
            v10 v10Var = (v10) znVar.E3(v10.class);
            if (v10Var != null) {
                v10Var.t1(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
