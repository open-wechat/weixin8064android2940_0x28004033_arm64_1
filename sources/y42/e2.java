package y42;

import android.R;
import com.tencent.mm.ui.widget.listview.PullDownListView;

/* loaded from: classes2.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bo2.q f429531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(bo2.q qVar) {
        super(0);
        this.f429531d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        bo2.q qVar = this.f429531d;
        PullDownListView pullDownListView = qVar != null ? (PullDownListView) qVar.findViewById(R.id.list) : null;
        return Boolean.valueOf(pullDownListView == null || !pullDownListView.canScrollVertically(-1));
    }
}
