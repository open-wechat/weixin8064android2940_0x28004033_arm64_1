package ef4;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f220966d;

    public f(s sVar) {
        this.f220966d = sVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Long l16 = (Long) obj;
        s sVar = this.f220966d;
        sVar.getClass();
        if (l16 != null) {
            long jLongValue = l16.longValue();
            View view = sVar.f221086i;
            if (view == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            View viewFindViewById = view.findViewById(R.id.m3i);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog", "updateTitleBalance", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog", "updateTitleBalance", "(Ljava/lang/Long;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = sVar.f221086i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            View viewFindViewById2 = view2.findViewById(R.id.f42846ln5);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById2;
            ff4.h.m(textView, 15);
            oj.o0(textView.getPaint(), 0.8f);
            boolean z16 = sVar.f221083f;
            FragmentActivity fragmentActivity = sVar.f221078a;
            if (z16) {
                textView.setTextColor(fragmentActivity.getResources().getColor(R.color.BW_100_Alpha_0_8));
            }
            textView.setText("" + jLongValue);
            viewFindViewById.setContentDescription(fragmentActivity.getString(R.string.l8t, String.valueOf(jLongValue)));
        }
    }
}
