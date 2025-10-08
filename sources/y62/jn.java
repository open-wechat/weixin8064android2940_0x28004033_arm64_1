package y62;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveModeItemView;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class jn implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f431027d;

    public jn(qn qnVar) {
        this.f431027d = qnVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        LinkedList linkedList = (LinkedList) obj;
        qn qnVar = this.f431027d;
        View viewF3 = qnVar.F3(R.id.qs5);
        qnVar.f431550n = viewF3;
        qnVar.f431551o = viewF3 != null ? (FinderLiveModeItemView) viewF3.findViewById(R.id.quj) : null;
        View view = qnVar.f431550n;
        qnVar.f431552p = view != null ? (FinderLiveModeItemView) view.findViewById(R.id.quf) : null;
        View view2 = qnVar.f431550n;
        qnVar.f431553q = view2 != null ? (FinderLiveModeItemView) view2.findViewById(R.id.qug) : null;
        qnVar.f431554r = linkedList;
        qnVar.R3(linkedList);
        return oh5.f0.f319900a;
    }
}
