package fe4;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k f228423d = new k();

    public k() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMSwitchBtn mMSwitchBtn;
        View it = (View) obj;
        o.g(it, "it");
        ViewGroup viewGroup = it instanceof ViewGroup ? (ViewGroup) it : null;
        return Boolean.valueOf((viewGroup == null || (mMSwitchBtn = (MMSwitchBtn) viewGroup.findViewById(R.id.btf)) == null) ? false : mMSwitchBtn.f197967x);
    }
}
