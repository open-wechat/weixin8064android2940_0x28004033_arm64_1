package ko1;

import android.content.Intent;
import android.database.Cursor;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final /* synthetic */ class i2$$a implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = new Object();
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj, array);
        Object obj2 = new Object();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array2 = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", obj2, array2);
        c cVar = (c) view.getTag();
        Intent intent = new Intent();
        k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
        String str = cVar.f291856a;
        long j16 = cVar.f291858c;
        k8VarKa.getClass();
        i8 i8Var = null;
        if (!x8.K0(str)) {
            i8 i8Var2 = new i8();
            Cursor cursorA = k8VarKa.f183579r.a("select * from " + k8VarKa.ya(str) + " where" + k8VarKa.Ba(str) + "and createTime > " + j16 + "  order by createTime ASC limit 1", null, 2);
            if (cursorA.moveToFirst()) {
                i8Var2.convertFrom(cursorA);
            }
            cursorA.close();
            i8Var = i8Var2;
        }
        if (i8Var != null && i8Var.getMsgId() > 0) {
            intent.putExtra("msg_local_id", i8Var.getMsgId());
        }
        intent.putExtra("KHalfScreenUIC", ((gx4.m) ((wm.o) bv4.n0.c(wm.o.class))).aa(3));
        ((kw.o) ((lw.e0) bv4.n0.c(lw.e0.class))).da(cVar.f291856a, intent);
        ie0.a.h(new Object(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        ie0.a.h(new Object(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
