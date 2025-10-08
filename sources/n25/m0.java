package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import f74.k8;
import gf5.jx;
import gf5.vc0;
import java.util.ArrayList;
import vj.h9;
import vj.i9;

/* loaded from: classes7.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jx f308487d;

    public m0(jx jxVar) {
        this.f308487d = jxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ForwardTingChatRoomView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f308487d != null) {
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h9.a(h9VarKa, context, this.f308487d, vc0.TingScene_Chat, false, null, 24, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingChatRoomView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
