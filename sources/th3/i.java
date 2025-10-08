package th3;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class i extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f364578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(1);
        this.f364578d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        return it.getTag(R.id.f39512nk) + is4.a.r(this.f364578d.getActivity(), R.string.f45915gd);
    }
}
