package xa1;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f421807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.f421807d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f421807d.f421808d;
        if (!(context instanceof Activity)) {
            return null;
        }
        View viewFindViewById = ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.View");
        return viewFindViewById;
    }
}
