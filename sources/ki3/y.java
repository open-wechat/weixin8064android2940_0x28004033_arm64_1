package ki3;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f290318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(1);
        this.f290318d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        KeyEvent.Callback callback = (View) obj;
        if (callback instanceof jk3.s) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_DELETE_VIEW_TYPE_INT", ((jk3.s) callback).getType().ordinal());
            this.f290318d.f290330e.l(ui3.y.f373254w1, bundle);
        }
        return oh5.f0.f319900a;
    }
}
