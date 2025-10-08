package b23;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f11327d;

    /* renamed from: e */
    public final /* synthetic */ EditText f11328e;

    /* renamed from: f */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11329f;

    public z(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, EditText editText, EditText editText2) {
        this.f11329f = snsLuckyMoneyPrepareUI;
        this.f11327d = editText;
        this.f11328e = editText2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f11327d.setOnClickListener(null);
        this.f11328e.setOnClickListener(null);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11329f;
        snsLuckyMoneyPrepareUI.setEditFocusListener(snsLuckyMoneyPrepareUI.f137068i, 2, false);
        snsLuckyMoneyPrepareUI.setEditFocusListener(snsLuckyMoneyPrepareUI.f137067h, 0, false);
        snsLuckyMoneyPrepareUI.f137073q.setXMode(0);
        snsLuckyMoneyPrepareUI.f137073q.setInputEditText((EditText) view);
        SnsLuckyMoneyPrepareUI.M6(snsLuckyMoneyPrepareUI);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
