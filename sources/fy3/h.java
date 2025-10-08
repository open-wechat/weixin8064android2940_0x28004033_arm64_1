package fy3;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.EndMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: a */
    public View f234147a;

    /* renamed from: b */
    public TextView f234148b;

    /* renamed from: c */
    public TextView f234149c;

    /* renamed from: d */
    public TextView f234150d;

    /* renamed from: e */
    public LinearLayout f234151e;

    /* renamed from: f */
    public ImageView f234152f;

    /* renamed from: g */
    public TextView f234153g;

    /* renamed from: h */
    public LinearLayout f234154h;

    /* renamed from: i */
    public View f234155i;

    /* renamed from: j */
    public EndMaskView f234156j;

    /* renamed from: k */
    public final /* synthetic */ e f234157k;

    public h(e eVar) {
        this.f234157k = eVar;
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$BaseHolder");
        this.f234148b.setVisibility(8);
        this.f234149c.setVisibility(8);
        this.f234150d.setVisibility(8);
        this.f234151e.setVisibility(4);
        this.f234152f.setVisibility(4);
        View view = this.f234155i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$BaseHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$BaseHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f234153g.setVisibility(8);
        this.f234156j.setVisibility(8);
        this.f234153g.setTextSize(0, is4.a.f(this.f234157k.f234102d, R.dimen.c9));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$BaseHolder");
    }
}
