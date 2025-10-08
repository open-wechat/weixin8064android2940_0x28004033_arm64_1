package f54;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import r44.f0;

/* loaded from: classes10.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f226021d;

    /* renamed from: e */
    public final /* synthetic */ z54.c f226022e;

    /* renamed from: f */
    public final /* synthetic */ j f226023f;

    /* renamed from: g */
    public final /* synthetic */ s0 f226024g;

    public h(String str, z54.c cVar, j jVar, s0 s0Var) {
        this.f226021d = str;
        this.f226022e = cVar;
        this.f226023f = jVar;
        this.f226024g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/LikeItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j54.a aVarH = f0.f341985a.H();
        String statusId = this.f226021d;
        o.f(statusId, "$statusId");
        b64.f fVarR = aVarH.r(statusId);
        StringBuilder sb6 = new StringBuilder("item onClick ");
        sb6.append(statusId);
        sb6.append(", ");
        sb6.append(this.f226022e.f442005d.field_LikeId);
        sb6.append(", exist=");
        sb6.append(fVarR != null);
        m2.j("MicroMsg.TextStatus.LikeItemConvert", sb6.toString(), null);
        j jVar = this.f226023f;
        if (fVarR != null) {
            String strA = tf1.a.a();
            o.f(strA, "username(...)");
            jVar.n(strA, fVarR, null);
        } else {
            Context context = this.f226024g.f20431e;
            o.f(context, "getContext(...)");
            jVar.p(context, statusId, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/like/LikeItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
