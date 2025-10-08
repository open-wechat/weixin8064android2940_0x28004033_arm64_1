package c52;

import com.tencent.pigeon.finder.FinderDislikeFlutterAPI;
import com.tencent.pigeon.finder.FinderDislikeReasonFetchResult;
import eo.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import ph5.d0;
import wq4.dl4;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f19626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(1);
        this.f19626d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList reasons = (LinkedList) obj;
        kotlin.jvm.internal.o.g(reasons, "reasons");
        ArrayList arrayList = new ArrayList(d0.q(reasons, 10));
        Iterator it = reasons.iterator();
        while (it.hasNext()) {
            arrayList.add(i0.a((dl4) it.next()));
        }
        FinderDislikeReasonFetchResult finderDislikeReasonFetchResult = new FinderDislikeReasonFetchResult(false, false, arrayList);
        g gVar = this.f19626d;
        gVar.f19635i = finderDislikeReasonFetchResult;
        FinderDislikeFlutterAPI finderDislikeFlutterAPI = gVar.f19634h;
        if (finderDislikeFlutterAPI != null) {
            finderDislikeFlutterAPI.updateDislikeReasonFetchResult(finderDislikeReasonFetchResult, f.f19629d);
        }
        return f0.f319900a;
    }
}
