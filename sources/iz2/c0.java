package iz2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegSuccessUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes12.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegSuccessUI f275206d;

    public c0(KidsWatchRegSuccessUI kidsWatchRegSuccessUI) {
        this.f275206d = kidsWatchRegSuccessUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegSuccessUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[1];
        KidsWatchRegSuccessUI kidsWatchRegSuccessUI = this.f275206d;
        String str = kidsWatchRegSuccessUI.f134704g;
        if (str == null) {
            kotlin.jvm.internal.o.o("openId");
            throw null;
        }
        objArr[0] = str;
        String str2 = String.format("/pages/home/home.html?scene=register&openid=%s", Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        m2.j("MicroMsg.KidsWatchRegSuccessUI", "goWebUIBtn, path:".concat(str2), null);
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = kidsWatchRegSuccessUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar.a(context, "", true);
        AppCompatActivity context2 = kidsWatchRegSuccessUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        aVar.b(context2, "wxaaff6b96fc2cd3c6", str2, x31.d.CTRL_INDEX, "2");
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegSuccessUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
