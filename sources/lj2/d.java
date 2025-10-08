package lj2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.af4;
import y42.l0;
import y42.t2;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ af4 f298341d;

    /* renamed from: e */
    public final /* synthetic */ h3 f298342e;

    public d(af4 af4Var, h3 h3Var) {
        this.f298341d = af4Var;
        this.f298342e = h3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) this.f298341d.getCustom(3);
        if (finderJumpInfo != null) {
            t2 t2Var = t2.f429717a;
            Context context = this.f298342e.itemView.getContext();
            o.f(context, "getContext(...)");
            t2.g(t2Var, context, new l0(finderJumpInfo), 0, null, 12, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer$InfoItemDetailAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
