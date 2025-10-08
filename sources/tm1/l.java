package tm1;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.s20;

/* loaded from: classes13.dex */
public abstract class l implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final i f365824a;

    /* renamed from: b, reason: collision with root package name */
    public final MMActivity f365825b;

    public l(i iVar, MMActivity mMActivity) {
        this.f365824a = iVar;
        this.f365825b = mMActivity;
    }

    @Override // tm1.l0
    public void a(ViewGroup viewGroup, cm1.j jVar) {
    }

    @Override // tm1.l0
    public boolean b(cm1.j jVar) {
        return true;
    }

    @Override // tm1.l0
    public void e(ViewGroup viewGroup, cm1.j jVar) {
        if (f()) {
            TextView textView = (TextView) viewGroup.findViewById(R.id.c0u);
            i iVar = this.f365824a;
            String str = iVar.f365794i;
            if (jVar.K() || (!x8.K0(str) && str.length() <= 40)) {
                textView.setText(um1.g0.a(4, str, true));
                if (jVar.l()) {
                    textView.setVisibility(0);
                    textView.setOnLongClickListener(new j(this, jVar));
                    iVar.l(um1.e.CARDCODEREFRESHACTION_ENTERCHANGE);
                } else {
                    textView.setVisibility(8);
                }
            } else {
                textView.setVisibility(8);
            }
        }
        if (g()) {
            LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.c0h);
            if (jVar == null || jVar.x0() == null || jVar.x0().Z == null || x8.K0(jVar.x0().Z.f409521d)) {
                linearLayout.setVisibility(8);
                return;
            }
            View viewFindViewById = viewGroup.findViewById(R.id.c09);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController", "updateJumpLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardBaseCodeViewController", "updateJumpLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            linearLayout.setVisibility(0);
            s20 s20Var = jVar.x0().Z;
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.c0j);
            textView2.setText(s20Var.f409521d);
            String str2 = jVar.x0().f397571p;
            if (!x8.K0(str2)) {
                textView2.setTextColor(um1.a0.d(str2));
            }
            TextView textView3 = (TextView) viewGroup.findViewById(R.id.c0i);
            String str3 = s20Var.f409523f;
            if (TextUtils.isEmpty(str3)) {
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else if (textView3 != null) {
                textView3.setText(str3);
                textView3.setVisibility(0);
            }
            linearLayout.setOnClickListener(new k(this, jVar));
        }
    }

    public abstract boolean f();

    public abstract boolean g();
}
