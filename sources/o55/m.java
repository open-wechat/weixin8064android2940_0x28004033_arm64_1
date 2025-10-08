package o55;

import android.content.Intent;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.fts.ui.o2;
import java.net.URLEncoder;
import java.util.ArrayList;
import tw4.q4;

/* loaded from: classes6.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f316725e;

    public m(r rVar, View view) {
        this.f316725e = rVar;
        this.f316724d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f316725e;
        q4 q4Var = rVar.f316749w;
        if (q4Var != null) {
            o2 o2Var = (o2) q4Var;
            String str = "https://search.weixin.qq.com/cgi-bin/newsearchweb/userclientjump?scene=3&path=page%2Fsearch%2Ffeedback&feedbackType=4&taskId=bfmVV8tHh7c9dPgSFL38kZ&tplId=B9deHvCoSNg4K7MWHPhFEb&clientType=2048&subType=4&query=" + URLEncoder.encode(o2Var.f129827a, rv.f32703b) + "&relatedWords=" + URLEncoder.encode(o2Var.f129828b, rv.f32703b);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            oq4.l.j(o2Var.f129829c.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
        rVar.f316740n.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
