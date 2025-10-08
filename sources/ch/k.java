package ch;

import android.view.View;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventDumpItem;

/* loaded from: classes11.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23732d;

    public k(m mVar) {
        this.f23732d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m mVar = this.f23732d;
        h hVar = mVar.f23759d;
        ((BatteryStatsAdapter$Item$EventDumpItem) hVar).f34040q = !((BatteryStatsAdapter$Item$EventDumpItem) hVar).f34040q;
        mVar.i((BatteryStatsAdapter$Item$EventDumpItem) hVar);
    }
}
