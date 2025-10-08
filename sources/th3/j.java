package th3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class j extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f364579d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f364579d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        return it.getTag(R.id.ni) + is4.a.r(this.f364579d.getActivity(), R.string.gb);
    }
}
