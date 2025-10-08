package db3;

import android.view.View;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f209817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f209818e;

    public w(e eVar, e1 e1Var) {
        this.f209817d = eVar;
        this.f209818e = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderContact finderContact = this.f209817d.f209781d.f421973j;
        if (finderContact != null && (username = finderContact.getUsername()) != null) {
            this.f209818e.B3(username, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$5$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
