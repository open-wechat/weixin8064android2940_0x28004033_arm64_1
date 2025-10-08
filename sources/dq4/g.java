package dq4;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import rd5.t0;
import tw4.e1;

/* loaded from: classes7.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f215578d;

    public g(d dVar) {
        this.f215578d = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/preference/FMessageItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f215578d.f215568i;
        if (kVar != null) {
            com.tencent.mm.plugin.profile.y yVar = (com.tencent.mm.plugin.profile.y) kVar;
            String strH1 = yVar.f145524b.f144802e.h1();
            ((t0) t0.f344539d).g(new com.tencent.mm.plugin.profile.m(yVar, strH1));
        }
        View viewInflate = View.inflate(this.f215578d.f215563d, R.layout.ckf, null);
        ((TextView) viewInflate.findViewById(R.id.mmq)).setVisibility(8);
        MMLimitedClearEditText mMLimitedClearEditText = (MMLimitedClearEditText) viewInflate.findViewById(R.id.mmp);
        Context context = this.f215578d.f215563d;
        if (context instanceof Activity) {
            l1.fa(((Activity) context).getIntent(), 28, 1, d.f215562o.f215582a);
        }
        Context context2 = this.f215578d.f215563d;
        e1.w(context2, context2.getString(R.string.f46513y0), null, viewInflate, new e(this, mMLimitedClearEditText), null);
        mMLimitedClearEditText.post(new f(this));
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/preference/FMessageItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
