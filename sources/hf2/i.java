package hf2;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.widget.b4;
import com.tencent.mm.plugin.finder.profile.widget.s1;
import java.util.Iterator;
import java.util.List;
import pp2.ya;
import wq4.jn0;
import wq4.nv1;
import wq4.rv1;
import wq4.sv1;

/* loaded from: classes2.dex */
public final class i implements ya {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f261126a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f261127b;

    public i(b4 b4Var, x xVar) {
        this.f261126a = b4Var;
        this.f261127b = xVar;
    }

    @Override // pp2.ya
    public void a(List noticeList, int i16, nv1 nv1Var, boolean z16) throws Resources.NotFoundException {
        String string;
        sv1 sv1Var;
        rv1 rv1Var;
        j2 j2Var;
        kotlin.jvm.internal.o.g(noticeList, "noticeList");
        b4 b4Var = this.f261126a;
        rj.l lVar = b4Var.f117635h;
        x xVar = this.f261127b;
        j2 j2Var2 = (j2) lVar.get(xVar.D);
        rj.l lVar2 = b4Var.f117635h;
        if (j2Var2 != null && (rv1Var = j2Var2.f116962e) != null) {
            Iterator it = noticeList.iterator();
            while (it.hasNext()) {
                rv1 rv1Var2 = (rv1) it.next();
                if (kotlin.jvm.internal.o.b(rv1Var.getString(4), rv1Var2.getString(4)) && (j2Var = (j2) lVar2.get(xVar.D)) != null) {
                    j2Var.f116962e = rv1Var2;
                }
            }
        }
        jn0 jn0Var = (jn0) xVar.f11289d;
        boolean z17 = jn0Var != null && jn0Var.f402549g == 2;
        s1 s1Var = xVar.B;
        if (s1Var == null) {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
        String str = xVar.D;
        b32.s1 s1VarB = b32.h.f11556a.b(str);
        j2 j2Var3 = (j2) lVar2.get(xVar.D);
        if (j2Var3 == null || (sv1Var = j2Var3.f116969l) == null || (string = sv1Var.getString(5)) == null) {
            AppCompatActivity activity = xVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            string = ((a0) d05.z.f207384a.a(activity).a(a0.class)).f261097z;
        }
        String str2 = string;
        kotlin.jvm.internal.o.d(str2);
        s1Var.e("moreLiveListWidget-onDismiss", str, false, z17, z17, s1VarB, (128 & 64) != 0 ? "" : str2, (128 & 128) != 0 ? "" : null);
        View view = xVar.f261237v;
        if (view == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        if (view.getVisibility() == 0) {
            s1 s1Var2 = xVar.B;
            if (s1Var2 != null) {
                s1Var2.j(xVar.D);
            } else {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
        }
    }
}
