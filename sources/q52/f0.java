package q52;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f333205d;

    public f0(u0 u0Var) {
        this.f333205d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f333205d;
        u0Var.getClass();
        Intent intent = new Intent();
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderOriginalDeclareHelpUrl");
        if (strD == null) {
            strD = "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/Vc24Lkjri1oIRvRM#1-6-%E5%8E%9F%E5%88%9B%E4%BF%9D%E6%8A%A4";
        }
        m2.j("FinderConfig", "FINDER_ORIGINAL_DECLARE_HELP_URL info = ".concat(strD), null);
        intent.putExtra("rawUrl", strD);
        oq4.l.j(u0Var.f333282a, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
