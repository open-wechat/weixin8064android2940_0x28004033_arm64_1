package dw4;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f216910d = new r0();

    public r0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMSwitchBtn mMSwitchBtn;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ViewParent parent = it.getParent().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        return Boolean.valueOf((viewGroup == null || (mMSwitchBtn = (MMSwitchBtn) viewGroup.findViewById(R.id.btf)) == null) ? false : mMSwitchBtn.f197967x);
    }
}
