package kg3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tw4.n4;

/* loaded from: classes13.dex */
public class o implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f289306d;

    /* renamed from: e, reason: collision with root package name */
    public o55.r f289307e;

    /* renamed from: f, reason: collision with root package name */
    public final n4 f289308f;

    /* renamed from: g, reason: collision with root package name */
    public final m f289309g;

    public o(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f289306d = context;
        this.f289308f = new g(this);
        this.f289309g = new m(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil$ProfileItemLongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view == null) {
            m2.s("FeatureMsgUtil", "long click view null", null);
            ie0.a.i(true, this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil$ProfileItemLongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.profile.ui.tab.msg.holder.FeatureMsgUtil.BizProfileDataTag");
        f fVar = (f) tag;
        m mVar = this.f289309g;
        if (mVar != null) {
            mVar.f289295d = fVar;
        }
        o55.r rVar = this.f289307e;
        if (rVar != null) {
            rVar.a();
            this.f289307e = null;
        }
        o55.r rVar2 = new o55.r(this.f289306d);
        this.f289307e = rVar2;
        rVar2.C = true;
        rVar2.L = null;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = iArr[0] + ((int) (view.getWidth() / 2.0f));
        int i16 = iArr[1];
        o55.r rVar3 = this.f289307e;
        kotlin.jvm.internal.o.d(rVar3);
        rVar3.f(view, this.f289308f, this.f289309g, width, i16);
        ie0.a.i(true, this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeatureMsgUtil$ProfileItemLongClickListener", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
