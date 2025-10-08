package x24;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.subapp.ui.pluginapp.QRCodeFooterPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.BasePopupWindow;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ QRCodeFooterPreference f419551d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f419552e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f419553f;

    public k0(QRCodeFooterPreference qRCodeFooterPreference, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f419551d = qRCodeFooterPreference;
        this.f419552e = h0Var;
        this.f419553f = h0Var2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/pluginapp/QRCodeFooterPreference$setUpViewsAppear$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        try {
            QRCodeFooterPreference qRCodeFooterPreference = this.f419551d;
            TextView textView = qRCodeFooterPreference.L;
            if (textView != null) {
                kotlin.jvm.internal.h0 h0Var = this.f419552e;
                kotlin.jvm.internal.h0 h0Var2 = this.f419553f;
                float fT = QRCodeFooterPreference.T(qRCodeFooterPreference);
                Context context = qRCodeFooterPreference.f186180d;
                int i16 = (int) fT;
                int width = (textView.getWidth() / 2) - (i16 / 2);
                m2.j("MicroMsg.QRCodeFooterPreference", "lenOfNickname = %d, xOffset = %d ", Integer.valueOf(i16), Integer.valueOf(width));
                View viewInflate = ad.b(context).inflate(R.layout.e1i, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.sp4)).setText(context.getString(R.string.sr));
                new BasePopupWindow(viewInflate).a(textView, y45.f.f429823d, y45.g.f429833d, width, 0, new i0(h0Var), new j0(qRCodeFooterPreference, h0Var2));
            }
            z16 = true;
        } catch (Throwable unused) {
            z16 = false;
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/subapp/ui/pluginapp/QRCodeFooterPreference$setUpViewsAppear$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
