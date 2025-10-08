package d54;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.y;
import b54.w;
import b54.x;
import b64.r;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import rg0.j1;
import tw4.e1;
import y44.k;
import y44.m;

/* loaded from: classes9.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f208216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f208217e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f208218f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y44.e f208219g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f208220h;

    public g(boolean z16, r rVar, Context context, y44.e eVar, h hVar) {
        this.f208216d = z16;
        this.f208217e = rVar;
        this.f208218f = context;
        this.f208219g = eVar;
        this.f208220h = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/conversation/ui/TextStatusProfileBottomDialog$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f208216d;
        r rVar = this.f208217e;
        h hVar = this.f208220h;
        Context context = this.f208218f;
        if (z16) {
            ((x) n0.c(x.class)).ga(rVar.field_sessionId, rVar.field_userName, context);
        } else {
            k kVar = m.f429761f;
            w44.c cVar = null;
            y44.e eVar = this.f208219g;
            String str = eVar != null ? eVar.field_session_id : null;
            if (str == null) {
                str = "";
            }
            kVar.d(str, 105);
            if (eVar != null) {
                x xVar = (x) n0.c(x.class);
                y yVar = context instanceof y ? (y) context : null;
                f fVar = new f(hVar, rVar, context);
                xVar.getClass();
                if (eVar != null) {
                    e64.n0 n0Var = new e64.n0();
                    n0Var.f219244e = eVar.field_tag;
                    n0Var.f219245f = eVar.field_source_id;
                    n0Var.f219247h = eVar.field_status_id;
                    n0Var.f219248i = eVar.field_modify_count;
                    n0Var.f219246g = eVar.field_card_key;
                    n0Var.f219243d = 1;
                    cVar = new w44.c(eVar);
                    s1 s1VarD = j1.d();
                    o.f(s1VarD, "getNetSceneQueue(...)");
                    z44.a.a(s1VarD, cVar, yVar, new w(cVar, fVar));
                }
                Context context2 = this.f208218f;
                hVar.L = e1.P(context2, context2.getString(R.string.jw7), context.getString(R.string.jw7), false, true, new d(cVar));
            }
        }
        hVar.z();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/conversation/ui/TextStatusProfileBottomDialog$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
