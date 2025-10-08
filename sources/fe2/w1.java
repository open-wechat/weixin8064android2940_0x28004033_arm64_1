package fe2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.xb0;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228368e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(ViewGroup viewGroup, td2.c cVar) {
        super(0);
        this.f228367d = viewGroup;
        this.f228368e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f228367d;
        View viewFindViewById = viewGroup.findViewById(R.id.ozm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewGroup.findViewById(R.id.fo5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new xb0(viewGroup, (ImageView) viewFindViewById, (ViewGroup) viewFindViewById2, this.f228368e);
    }
}
