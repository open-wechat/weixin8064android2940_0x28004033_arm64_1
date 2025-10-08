package p62;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import wq4.rv1;
import wq4.uv1;

/* loaded from: classes.dex */
public final class m5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324967d;

    public m5(l8 l8Var) {
        this.f324967d = l8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b32.g gVar = b32.h.f11556a;
        l8 l8Var = this.f324967d;
        b32.s1 s1VarB = gVar.b(np2.c.e(l8Var.getContext()));
        if (s1VarB != null) {
            FinderContact finderContactI = b32.d.i(s1VarB);
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na naVar = (dz0.na) mVarC;
            Activity context = l8Var.getContext();
            uv1 uv1Var = l8Var.Y;
            dz0.na.g4(naVar, context, null, finderContactI, 1012, false, null, null, uv1Var != null ? (rv1) uv1Var.getCustom(1) : null, false, null, j61.w0.CTRL_INDEX, null);
            l8Var.getActivity().finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$initBottomArea$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
