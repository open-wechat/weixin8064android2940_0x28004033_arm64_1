package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PrepareBindXMailUI f15980d;

    public e3(PrepareBindXMailUI prepareBindXMailUI) {
        this.f15980d = prepareBindXMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f15980d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
