package e32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h0 implements vo.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f218178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f218179b;

    public h0(l0 l0Var, View view) {
        this.f218178a = l0Var;
        this.f218179b = view;
    }

    @Override // vo.f
    public final void a(uo.a aVar) throws JSONException {
        l0 l0Var = this.f218178a;
        if (l0Var.e()) {
            Object obj = aVar.f374547y;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.bullet.FinderBulletInfo");
            c cVar = (c) obj;
            y yVar = y.f218296a;
            View view = this.f218179b;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bs_id", ah0.v.t(cVar.f218146a.getLong(0)));
            jSONObject.put("feedid", ah0.v.t(l0Var.d().getItemId()));
            yVar.a(context, al2VarJ3, "bullet_screen", false, jSONObject, l0Var.f218215q, cVar.f218146a.getInteger(6));
        }
    }
}
