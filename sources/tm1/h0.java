package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class h0 extends m {

    /* renamed from: b, reason: collision with root package name */
    public View f365784b;

    /* renamed from: c, reason: collision with root package name */
    public MMActivity f365785c;

    /* renamed from: d, reason: collision with root package name */
    public cm1.j f365786d;

    @Override // tm1.m
    public void c() {
        this.f365785c = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).f89558e;
    }

    @Override // tm1.m
    public void d(int i16) {
        View view = this.f365784b;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardStatusView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/view/CardStatusView", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // tm1.m
    public void e() {
        this.f365786d = ((com.tencent.mm.plugin.card.ui.b0) this.f365826a).E;
        if (this.f365784b == null) {
            this.f365784b = ((ViewStub) b(R.id.f40273bc5)).inflate();
        }
        if (this.f365786d.W()) {
            View view = this.f365784b;
            MMActivity mMActivity = this.f365785c;
            view.setBackgroundDrawable(um1.a0.m(mMActivity, mMActivity.getResources().getColor(R.color.f35620h2)));
        }
        TextView textView = (TextView) this.f365784b.findViewById(R.id.bc6);
        if (this.f365786d.q0() == null) {
            m2.e("MicroMsg.CardStatusView", "updateState() mCardInfo.getDataInfo() == null", null);
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setTextColor(this.f365785c.getResources().getColor(R.color.f36041sz));
        if (TextUtils.isEmpty(this.f365786d.x0().T)) {
            um1.g0.e(textView, this.f365786d.q0().f416314d);
        } else {
            textView.setText(this.f365786d.x0().T);
        }
    }
}
