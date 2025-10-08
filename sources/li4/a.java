package li4;

import android.view.View;
import com.tencent.mm.plugin.websearch.teach.global.setting.FTSGlobalTeachSettingActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSGlobalTeachSettingActivity f298301d;

    public a(FTSGlobalTeachSettingActivity fTSGlobalTeachSettingActivity) {
        this.f298301d = fTSGlobalTeachSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/global/setting/FTSGlobalTeachSettingActivity$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f298301d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/global/setting/FTSGlobalTeachSettingActivity$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
