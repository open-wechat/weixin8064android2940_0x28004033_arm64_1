package j43;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276674d;

    public f1(MassSendMsgUI massSendMsgUI) {
        this.f276674d = massSendMsgUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendMsgUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MassSendMsgUI.K6(this.f276674d);
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendMsgUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
