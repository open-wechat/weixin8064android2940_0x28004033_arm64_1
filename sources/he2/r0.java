package he2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftTextView;
import md2.k4;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f260884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(x0 x0Var) {
        super(0);
        this.f260884d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveGiftTextView finderLiveGiftTextView = (FinderLiveGiftTextView) this.f260884d.f260911a.findViewById(R.id.ezr);
        k4.f304092a.a3(finderLiveGiftTextView);
        return finderLiveGiftTextView;
    }
}
