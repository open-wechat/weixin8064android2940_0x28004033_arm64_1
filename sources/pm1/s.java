package pm1;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.ui.MMActivity;
import gm1.t0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class s {

    /* renamed from: a */
    public final View f328776a;

    /* renamed from: b */
    public final MMActivity f328777b;

    /* renamed from: c */
    public View f328778c;

    /* renamed from: d */
    public TextView f328779d;

    /* renamed from: e */
    public TextView f328780e;

    public s(MMActivity mMActivity, View view) {
        this.f328777b = mMActivity;
        this.f328776a = view;
    }

    public void a() {
        Integer num = (Integer) t0.ga().a("key_share_card_show_type");
        if (num == null) {
            num = 0;
        }
        if (num.intValue() == 0 || nm1.f.b()) {
            View view = this.f328778c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f328778c;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/card/sharecard/ui/ShareCardNoLocalCityController", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f328779d.setVisibility(0);
        ShareCardInfo shareCardInfo = new ShareCardInfo();
        if (TextUtils.isEmpty(shareCardInfo.A(10))) {
            this.f328779d.setVisibility(8);
        } else {
            this.f328779d.setVisibility(0);
            this.f328779d.setText(shareCardInfo.A(10));
        }
        if (TextUtils.isEmpty("")) {
            this.f328780e.setVisibility(8);
        } else {
            this.f328780e.setVisibility(0);
            this.f328780e.setText("");
        }
    }
}
