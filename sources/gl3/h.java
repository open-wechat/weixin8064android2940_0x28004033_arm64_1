package gl3;

import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f254272d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        MMSwitchBtn mMSwitchBtn = it instanceof MMSwitchBtn ? (MMSwitchBtn) it : null;
        return Boolean.valueOf(mMSwitchBtn != null ? mMSwitchBtn.f197967x : false);
    }
}
