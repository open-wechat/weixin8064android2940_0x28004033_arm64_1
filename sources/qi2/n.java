package qi2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f337396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(1);
        this.f337396d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        bo2.q qVar = this.f337396d.f337410f;
        if (qVar != null) {
            FinderDraggableLayout.m(qVar, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
