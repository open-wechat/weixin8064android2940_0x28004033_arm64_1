package te2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.tr1;
import wq4.zh1;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f364030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rb2.l0 f364031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f364032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0 f364033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r3 r3Var, rb2.l0 l0Var, com.tencent.mm.modelbase.f fVar, x0 x0Var) {
        super(0);
        this.f364030d = r3Var;
        this.f364031e = l0Var;
        this.f364032f = fVar;
        this.f364033g = x0Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException, NumberFormatException {
        androidx.lifecycle.j0 j0Var;
        this.f364030d.dismiss();
        int i16 = this.f364031e.f343994d;
        int i17 = i16 > 0 ? i16 / 60 : 0;
        com.tencent.mm.modelbase.f fVar = this.f364032f;
        int i18 = fVar.f66520a;
        x0 x0Var = this.f364033g;
        if (i18 == 0 && fVar.f66521b == 0) {
            tb2.e eVar = tb2.e.f363001m;
            if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).Q) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).cb(3);
            } else {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433886n, x0Var.f364110h + '@' + x0Var.f364112m + ';' + i17 + ';' + x0Var.f364113n + ';' + x0Var.f364114o);
            }
            tb2.e eVar2 = tb2.e.f363001m;
            if (eVar2 != null) {
                ah0.v.V(new qe2.m2((qe2.z2) eVar2.a(qe2.z2.class)));
            }
            tr1 tr1Var = (tr1) ((zh1) fVar.f66523d).getCustom(1);
            if (tr1Var != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(tr1Var);
                tb2.e eVar3 = tb2.e.f363001m;
                if (eVar3 != null) {
                    ((qe2.z2) eVar3.a(qe2.z2.class)).P3(linkedList, false);
                }
                tb2.e eVar4 = tb2.e.f363001m;
                if (eVar4 != null && (j0Var = ((qe2.z2) eVar4.a(qe2.z2.class)).f336342p) != null) {
                    j0Var.postValue(Boolean.TRUE);
                }
            }
            g gVar = x0Var.f364109g;
            if (gVar != null) {
                ((o2) gVar).destroy();
            }
            AppCompatActivity appCompatActivity = x0Var.f364106d;
            appCompatActivity.setResult(-1, appCompatActivity.getIntent());
            appCompatActivity.finish();
        } else {
            g gVar2 = x0Var.f364109g;
            if (gVar2 != null) {
                ((o2) gVar2).o(i18, fVar.f66521b, fVar.f66522c, (zh1) fVar.f66523d);
            }
        }
        return oh5.f0.f319900a;
    }
}
