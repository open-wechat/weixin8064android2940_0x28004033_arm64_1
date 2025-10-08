package y62;

import com.tencent.mm.plugin.finder.live.view.FinderLiveModeItemView;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class nn implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f431355d;

    public nn(qn qnVar) {
        this.f431355d = qnVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String string;
        zw2 zw2Var;
        ny2 ny2Var = (ny2) obj;
        md2.k4 k4Var = md2.k4.f304092a;
        qn qnVar = this.f431355d;
        if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.getStore().business(zd2.z0.class)).f444362f).getValue())) {
            FinderLiveModeItemView finderLiveModeItemView = qnVar.f431553q;
            if (finderLiveModeItemView != null) {
                if (ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null || (string = zw2Var.getString(1)) == null) {
                    string = "";
                }
                finderLiveModeItemView.setGameModeSelected(string);
            }
            qn.O3(qnVar);
        }
        return oh5.f0.f319900a;
    }
}
