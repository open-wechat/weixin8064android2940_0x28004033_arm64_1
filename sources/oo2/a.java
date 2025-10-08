package oo2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.a1;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;
import wq4.mj;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f321173d;

    public a(f fVar) {
        this.f321173d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        FinderContact contact;
        mj mjVarB;
        FinderContact contact2;
        FinderContact contact3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/snscover/FinderDetailLoader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f321173d;
        Context context = fVar.f321193f;
        kotlin.jvm.internal.o.f(context, "access$getContext$p(...)");
        if (fVar.f321194g != null) {
            Intent intent = new Intent();
            FinderObject finderObject = fVar.f321194g;
            boolean zB = kotlin.jvm.internal.o.b((finderObject == null || (contact3 = finderObject.getContact()) == null) ? null : contact3.getUsername(), np2.c.e(context));
            FinderObject finderObject2 = fVar.f321194g;
            intent.putExtra("finder_username", (finderObject2 == null || (contact2 = finderObject2.getContact()) == null) ? null : contact2.getUsername());
            FinderObject finderObject3 = fVar.f321194g;
            if (finderObject3 == null || (contact = finderObject3.getContact()) == null || (mjVarB = b32.d.b(contact, false)) == null || (string = mjVarB.getString(0)) == null) {
                string = "";
            }
            intent.putExtra("key_biz_username", string);
            a1 a1Var = a1.f11528a;
            if (zB) {
                ((f5) n0.c(f5.class)).getClass();
                a1Var.u(context, intent, 20, 2);
            } else {
                FinderObject finderObject4 = fVar.f321194g;
                FinderJumpInfo finderJumpInfoS = finderObject4 != null ? j42.i0.s(finderObject4) : null;
                if (finderJumpInfoS == null || !j42.b0.e(finderJumpInfoS, context, 0)) {
                    ((w6) ((f5) n0.c(f5.class))).Rb(20, 2, 32, intent);
                    ((f5) n0.c(f5.class)).getClass();
                    a1Var.t(context, intent);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/snscover/FinderDetailLoader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
