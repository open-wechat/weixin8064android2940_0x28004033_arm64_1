package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.fts.ui.t2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f349073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f349074e;

    public j1(k1 k1Var, Context context) {
        this.f349074e = k1Var;
        this.f349073d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifySenderHeaderDataItem$FTSServiceNotifySenderHeaderViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("Search_Scene", 4);
        intent.putExtra("Search_Str", this.f349074e.f349080b.f283907e.f233099a);
        es2.n.p(this.f349073d, ".ui.FTSServiceNotifyUI", intent);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 5, Long.valueOf(x8.i1()), null, 0, t2.f129854a);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSServiceNotifySenderHeaderDataItem$FTSServiceNotifySenderHeaderViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
