package f43;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f225870d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        View viewFindViewById = it.findViewById(R.id.jim);
        MMSwitchBtn mMSwitchBtn = viewFindViewById instanceof MMSwitchBtn ? (MMSwitchBtn) viewFindViewById : null;
        return Boolean.valueOf(mMSwitchBtn != null ? mMSwitchBtn.f197967x : false);
    }
}
