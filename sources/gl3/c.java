package gl3;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f254267d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        MMSwitchBtn mMSwitchBtn = it instanceof MMSwitchBtn ? (MMSwitchBtn) it : null;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(false);
        }
        return f0.f319900a;
    }
}
