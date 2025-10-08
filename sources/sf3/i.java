package sf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class i extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final i f355715d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        return Boolean.valueOf(((MMSwitchBtn) it.findViewById(R.id.kdu)).f197967x);
    }
}
