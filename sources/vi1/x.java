package vi1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wk5.i0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f382171d;

    public x(d0 d0Var) {
        this.f382171d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f382171d;
        d0Var.b();
        w wVar = d0Var.f382148v;
        if (wVar != null) {
            xi1.l lVar = (xi1.l) wVar;
            Context context = lVar.f424007a;
            m2.j("BizMpUtil", "launchApplication: handle schemeUrl: list is avaliable", null);
            WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
            String strU = lVar.f424008b;
            if (n0.A(strU, "wx50a3272e1669f0c0://", false, 2, null)) {
                strU = i0.u(strU, "wx50a3272e1669f0c0://", "", false);
            }
            wXAppExtendObject.extInfo = strU;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
            wXMediaMessage.sdkVer = Build.SDK_INT;
            wXMediaMessage.messageExt = strU;
            m2.j("BizMpUtil", "launchApplication: handle schemeUrl: launchAppByWeChat and result: " + ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(context, "wx50a3272e1669f0c0", wXMediaMessage, 2, null, null), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/biz/scheme/LaunchMpBottomSheet$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
