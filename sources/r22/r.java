package r22;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.vr2;
import wq4.wt2;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f341541d;

    /* renamed from: e */
    public final /* synthetic */ vr2 f341542e;

    public r(t tVar, vr2 vr2Var) {
        this.f341541d = tVar;
        this.f341542e = vr2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        FinderContact finderContact;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$updateViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f341541d;
        if (tVar.getActivity().getIntent().getIntExtra("key_entrance_source_type", 0) == 0) {
            tVar.getActivity().finish();
        } else {
            Intent intent = new Intent();
            wt2 wt2Var = (wt2) this.f341542e.getCustom(23);
            intent.putExtra("finder_username", (wt2Var == null || (finderContact = (FinderContact) wt2Var.getCustom(0)) == null) ? null : finderContact.getUsername());
            fz.e(jz.f126821y1, tVar.getContext(), intent, 0L, null, 0, 1, false, 0, 192, null);
            ((j0) n0.c(j0.class)).pe(tVar.getContext(), intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/template/FinderTemplateTopicHeaderUIC$updateViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
