package eb3;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f220138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f220138d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f220138d.findViewById(R.id.jzg);
        kotlin.jvm.internal.o.d(viewFindViewById);
        return viewFindViewById;
    }
}
