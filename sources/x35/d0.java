package x35;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.storage.aa;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import rg0.j1;
import tw4.u7;

/* loaded from: classes7.dex */
public final class d0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f419921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f419922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ aa f419923f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f419924g;

    public d0(f0 f0Var, int i16, aa aaVar, Context context) {
        this.f419921d = f0Var;
        this.f419922e = i16;
        this.f419923f = aaVar;
        this.f419924g = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        int i18;
        Object next;
        ProgressDialog progressDialog;
        kotlin.jvm.internal.o.g(scene, "scene");
        j1.d().r(scene.getType(), this);
        j1.d().s(scene.getType(), this);
        f0 f0Var = this.f419921d;
        WeakReference weakReference = f0Var.f419929e;
        if (weakReference != null && (progressDialog = (ProgressDialog) weakReference.get()) != null) {
            progressDialog.dismiss();
        }
        Context context = this.f419924g;
        if (i16 != 0 || i17 != 0) {
            u7.i(context, context.getString(R.string.hbv), R.raw.icons_outlined_info);
            return;
        }
        if (this.f419922e == 2) {
            aa aaVar = this.f419923f;
            if (aaVar != null) {
                String strY0 = aaVar.y0();
                kotlin.jvm.internal.o.f(strY0, "getChatRoomName(...)");
                int iD0 = aaVar.D0();
                f0Var.getClass();
                u uVarFa = f0Var.fa(strY0);
                if (uVarFa != null) {
                    Iterator it = uVarFa.b().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((aa) next).D0() == iD0) {
                                break;
                            }
                        }
                    }
                    aa aaVar2 = (aa) next;
                    if (aaVar2 != null) {
                        aaVar2.deleteFromDB(u.f419946d.a().L2(), true);
                        uVarFa.b().remove(aaVar2);
                    }
                }
            }
            i18 = R.string.f49153k32;
        } else {
            i18 = R.string.f48769ij1;
        }
        u7.i(context, context.getString(i18), R.raw.icons_outlined_done);
    }
}
