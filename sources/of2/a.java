package of2;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f319294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f319294d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f319294d.f319301d;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.onChanged();
        }
        return f0.f319900a;
    }
}
