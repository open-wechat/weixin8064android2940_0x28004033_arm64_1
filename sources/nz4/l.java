package nz4;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f315701d;

    public l(v vVar) {
        this.f315701d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        String str;
        i8 i8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC$firstTimeOpenListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        v vVar = this.f315701d;
        jy4.e eVarK3 = vVar.K3();
        boolean z16 = false;
        if (eVarK3 != null && eVarK3.f284740o) {
            jy4.e eVarK32 = vVar.K3();
            if (eVarK32 == null || (str = eVarK32.f284748w) == null) {
                str = "";
            }
            jy4.e eVarK33 = vVar.K3();
            String str2 = eVarK33 != null ? eVarK33.E : null;
            ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).getClass();
            if (g3.l(str)) {
                vVar.S3(true);
            } else {
                jy4.e eVarK34 = vVar.K3();
                if (eVarK34 != null) {
                    eVarK34.I = true;
                }
                jy4.e eVarK35 = vVar.K3();
                int i16 = eVarK35 != null ? eVarK35.f284734f : 1;
                ft4.f fVarD3 = vVar.D3();
                if (fVarD3 != null) {
                    fVarD3.v(new jy4.l(str2 != null ? str2 : "", str, i16));
                }
                z16 = true;
            }
            ft4.f fVarD32 = vVar.D3();
            if (fVarD32 != null) {
                jy4.n nVar = new jy4.n(com.tencent.mm.ui.report.l.f196545o);
                nVar.f284760d = z16;
                nVar.f284761e = true;
                fVarD32.v(nVar);
            }
        } else {
            jy4.e eVarK36 = vVar.K3();
            if (eVarK36 != null && (i8Var = eVarK36.f284733e) != null) {
                dy4.a.f(dy4.a.f217018a, vVar.getContext(), i8Var, false, false, 12, null);
                BaseMvvmActivity baseMvvmActivityC3 = vVar.C3();
                if (baseMvvmActivityC3 != null) {
                    baseMvvmActivityC3.finish();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FileDownLoadBasicUIC$firstTimeOpenListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
