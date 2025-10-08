package tm1;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import gm1.t0;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ic0;
import wq4.s20;

/* loaded from: classes13.dex */
public class v extends l {
    @Override // tm1.l, tm1.l0
    public void a(ViewGroup viewGroup, cm1.j jVar) {
        View viewFindViewById = viewGroup.findViewById(R.id.c0o);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "beforeShowCodeView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "beforeShowCodeView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = viewGroup.findViewById(R.id.c0m);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "beforeShowCodeView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "beforeShowCodeView", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // tm1.l, tm1.l0
    public boolean b(cm1.j jVar) {
        if (!jVar.q0().E) {
            m2.e("MicroMsg.CardDynamicQrCodeController", "isCanGetAndShowCode false : is_commom_card false!ban card show!", null);
            return false;
        }
        s20 s20Var = jVar.q0().D;
        if (s20Var == null || x8.K0(s20Var.f409521d)) {
            return true;
        }
        m2.e("MicroMsg.CardDynamicQrCodeController", "isCanGetAndShowCode false : unavailable_qrcode_field is not null  !ban card show!", null);
        return false;
    }

    @Override // tm1.l0
    public void c(ViewGroup viewGroup, cm1.j jVar) {
        m2.j("MicroMsg.CardDynamicQrCodeController", "onScreenShot! ", null);
        View viewFindViewById = viewGroup.findViewById(R.id.c0o);
        if (viewFindViewById.getVisibility() == 0) {
            m2.e("MicroMsg.CardDynamicQrCodeController", "code_qr_disable_layout is visible! do not show hint!", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = viewGroup.findViewById(R.id.c0q);
        if (viewFindViewById2.getVisibility() == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.c0m);
        imageView.setVisibility(8);
        View viewFindViewById3 = viewGroup.findViewById(R.id.c0t);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "onScreenShot", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) viewGroup.findViewById(R.id.c0_)).setText(this.f365825b.getResources().getString(R.string.art));
        Button button = (Button) viewGroup.findViewById(R.id.c08);
        button.setVisibility(0);
        h(button, jVar);
        fm1.n nVarMa = t0.ma();
        nVarMa.m();
        gm1.o oVarO0 = t0.Fa().O0(jVar.g());
        if (oVarO0 != null) {
            m2.j("MicroMsg.CardDynamicQrcodeOfflineMgr", "doScreenshotReport currentCode cardId =%s,codeId=%s", oVarO0.field_card_id, oVarO0.field_code_id);
            if (t0.Fa().x0(jVar.g(), oVarO0.field_code_id)) {
                nVarMa.d(jVar.g(), oVarO0.field_code_id, um1.e.CARDCODEREFRESHACTION_SNAPSHOT);
            } else {
                m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "doScreenshotReport delete failue! do not report! cardId =%s,codeId=%s", oVarO0.field_card_id, oVarO0.field_code_id);
            }
        } else {
            m2.e("MicroMsg.CardDynamicQrcodeOfflineMgr", "doScreenshotReport  failue! currentCode is null!", null);
        }
        button.setOnClickListener(new u(this, viewFindViewById, viewFindViewById3, imageView, button, viewGroup, jVar));
    }

    @Override // tm1.l0
    public void d(ViewGroup viewGroup, cm1.j jVar) {
        t0.ma().m();
        View viewFindViewById = viewGroup.findViewById(R.id.c0o);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = viewGroup.findViewById(R.id.c0m);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s20 s20Var = jVar.q0().D;
        if (s20Var != null) {
            View viewFindViewById3 = viewGroup.findViewById(R.id.c0t);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateShadeLayout", "(Landroid/view/View;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (x8.K0(s20Var.f409521d)) {
                return;
            }
            Button button = (Button) viewGroup.findViewById(R.id.c08);
            button.setText(s20Var.f409521d);
            button.setVisibility(0);
            h(button, jVar);
            button.setOnClickListener(new t(this, s20Var, jVar));
            if (!x8.K0(s20Var.f409522e)) {
                ((TextView) viewGroup.findViewById(R.id.c0_)).setText(s20Var.f409522e);
            }
            TextView textView = (TextView) viewGroup.findViewById(R.id.c0s);
            if (x8.K0(s20Var.f409523f)) {
                textView.setVisibility(8);
            } else {
                textView.setText(s20Var.f409523f);
                textView.setVisibility(0);
            }
        }
    }

    @Override // tm1.l, tm1.l0
    public void e(ViewGroup viewGroup, cm1.j jVar) {
        super.e(viewGroup, jVar);
        i(viewGroup, jVar);
    }

    @Override // tm1.l
    public boolean f() {
        return false;
    }

    @Override // tm1.l
    public boolean g() {
        return true;
    }

    @Override // tm1.l0
    public int getLayoutId() {
        return R.layout.f44382oz;
    }

    public final void h(Button button, cm1.j jVar) {
        String str = jVar.x0().f397571p;
        if (x8.K0(str)) {
            return;
        }
        int iD = um1.a0.d(str);
        MMActivity mMActivity = this.f365825b;
        button.setText(mMActivity.getResources().getString(R.string.aru));
        button.setTextColor(iD);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(mMActivity.getResources().getColor(R.color.f35622h4));
        gradientDrawable.setStroke(2, iD);
        gradientDrawable.setCornerRadius(8.0f);
        button.setBackground(gradientDrawable);
    }

    public final void i(ViewGroup viewGroup, cm1.j jVar) {
        ic0 ic0Var = jVar.x0().f397572p0;
        View viewFindViewById = viewGroup.findViewById(R.id.c0q);
        if (ic0Var == null || !ic0Var.f401476e) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateRefreshLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateRefreshLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateRefreshLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController", "updateRefreshLayout", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/card/base/ICardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (x8.K0(ic0Var.f401477f)) {
            return;
        }
        ((TextView) viewGroup.findViewById(R.id.c0r)).setText(ic0Var.f401477f);
        ((ImageView) viewGroup.findViewById(R.id.c0p)).setOnClickListener(new s(this, viewGroup));
    }
}
