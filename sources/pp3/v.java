package pp3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes6.dex */
public class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsUplogUI f329698d;

    public v(FixToolsUplogUI fixToolsUplogUI) {
        this.f329698d = fixToolsUplogUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = FixToolsUplogUI.f150708t;
        FixToolsUplogUI fixToolsUplogUI = this.f329698d;
        fixToolsUplogUI.getClass();
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = ((System.currentTimeMillis() / 86400000) * 86400000) + 57600000;
        long j16 = jCurrentTimeMillis - 1;
        long j17 = jCurrentTimeMillis - 691200000;
        if (j17 <= 0) {
            j17 = 0;
        }
        calendar.setTimeInMillis(j17);
        calendar2.setTimeInMillis(j16);
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(fixToolsUplogUI.getContext());
        oVar.f198901o = new z(fixToolsUplogUI, j16);
        oVar.d(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5));
        oVar.f(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        oVar.e(calendar2.get(1), calendar2.get(2) + 1, calendar2.get(5));
        oVar.h();
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
