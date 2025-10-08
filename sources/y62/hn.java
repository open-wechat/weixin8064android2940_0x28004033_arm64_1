package y62;

import com.tencent.mm.plugin.finder.live.view.FinderLiveModeItemView;
import kotlin.coroutines.Continuation;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class hn implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f430835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430836e;

    public hn(qn qnVar, kotlin.jvm.internal.h0 h0Var) {
        this.f430835d = qnVar;
        this.f430836e = h0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String string;
        ny2 ny2Var = (ny2) obj;
        if (ny2Var != null) {
            FinderLiveModeItemView finderLiveModeItemView = this.f430835d.f431553q;
            if (finderLiveModeItemView != null) {
                zw2 zw2Var = (zw2) ny2Var.getCustom(1);
                if (zw2Var == null || (string = zw2Var.getString(1)) == null) {
                    string = "";
                }
                finderLiveModeItemView.setGameModeSelected(string);
            }
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) this.f430836e.f292782d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
