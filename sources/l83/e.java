package l83;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;

/* loaded from: classes13.dex */
public final class e implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f296603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f296604e;

    public e(h hVar, Context context) {
        this.f296603d = hVar;
        this.f296604e = context;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        h hVar = this.f296603d;
        MultiTalkSmallControlIconLayout virtualBackgroundSwitcher = hVar.getVirtualBackgroundSwitcher();
        kotlin.jvm.internal.o.d(bool);
        virtualBackgroundSwitcher.setChecked(bool.booleanValue());
        boolean zBooleanValue = bool.booleanValue();
        Context context = this.f296604e;
        if (zBooleanValue) {
            hVar.getVirtualBackgroundSwitcher().setContentDescription(context.getString(R.string.h3c));
        } else {
            hVar.getVirtualBackgroundSwitcher().setContentDescription(context.getString(R.string.h3b));
        }
    }
}
