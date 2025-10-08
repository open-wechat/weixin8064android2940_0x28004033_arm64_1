package m04;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f301838d;

    public t(View view) {
        this.f301838d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1$1");
        this.f301838d.setClickable(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.sheet.ContactItemHolder$setContactInfo$$inlined$setThrottleOnClickListener$1$1");
    }
}
