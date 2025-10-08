package cz4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.ua;
import java.util.ArrayList;
import java.util.Collections;
import vj.a8;

/* loaded from: classes4.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o3 f207105d;

    /* renamed from: e */
    public final /* synthetic */ j f207106e;

    public g(o3 o3Var, j jVar) {
        this.f207105d = o3Var;
        this.f207106e = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bz4.a.f18829a.e(102);
        ((ua) ((a8) bv4.n0.c(a8.class))).Ca(true);
        this.f207105d.z();
        j jVar = this.f207106e;
        AppCompatActivity activity = jVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        v2 v2Var = (v2) d05.z.f207384a.a(activity).a(v2.class);
        v2Var.f207266r = true;
        v2Var.E3();
        View view2 = jVar.f207152d;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        AppCompatActivity activity2 = jVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        z zVar = (z) d05.z.f207384a.a(activity2).a(z.class);
        View view3 = jVar.f207154f;
        kotlin.jvm.internal.o.d(view3);
        zVar.getClass();
        zVar.f207297n = true;
        zVar.f207301r = true;
        zVar.f207294h = r3.g(zVar.getActivity(), a3.j(R.string.fzr), false, 0, null);
        kotlinx.coroutines.l.d(androidx.lifecycle.d1.a(zVar), kotlinx.coroutines.p1.f293216c, null, new l(zVar, view3, null), 2, null);
        zVar.K3();
        zVar.f207299p = kotlinx.coroutines.l.d(androidx.lifecycle.d1.a(zVar), null, null, new m(zVar, view3, null), 3, null);
        AppCompatActivity activity3 = jVar.getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        h0 h0Var = (h0) d05.z.f207384a.a(activity3).a(h0.class);
        h0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "setIsFromOpen", null);
        h0Var.C = true;
        h0Var.f207130t = false;
        ie0.a.h(this, "com/tencent/mm/ui/chatting/search/multi/uic/FTSMultiImageQueryOpenUIC$showSettingPermissionDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
