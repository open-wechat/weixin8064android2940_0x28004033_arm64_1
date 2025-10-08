package b23;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditText f11324d;

    /* renamed from: e */
    public final /* synthetic */ EditText f11325e;

    /* renamed from: f */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11326f;

    public y(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, EditText editText, EditText editText2) {
        this.f11326f = snsLuckyMoneyPrepareUI;
        this.f11324d = editText;
        this.f11325e = editText2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f11324d.setOnClickListener(null);
        this.f11325e.setOnClickListener(null);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11326f;
        snsLuckyMoneyPrepareUI.setEditFocusListener(snsLuckyMoneyPrepareUI.f137068i, 2, false);
        snsLuckyMoneyPrepareUI.setEditFocusListener(snsLuckyMoneyPrepareUI.f137067h, 0, false);
        snsLuckyMoneyPrepareUI.f137073q.setXMode(2);
        snsLuckyMoneyPrepareUI.f137073q.setInputEditText((EditText) view);
        SnsLuckyMoneyPrepareUI.M6(snsLuckyMoneyPrepareUI);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
