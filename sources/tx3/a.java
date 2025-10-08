package tx3;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f368004d;

    public a(b bVar, View view) {
        super(view);
        this.f368004d = (LinearLayout) view.findViewById(R.id.cgi);
    }

    public static /* synthetic */ LinearLayout h(a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter$ContentView");
        LinearLayout linearLayout = aVar.f368004d;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter$ContentView");
        return linearLayout;
    }
}
