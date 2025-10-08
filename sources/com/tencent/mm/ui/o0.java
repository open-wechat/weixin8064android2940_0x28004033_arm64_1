package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f196266d;

    public o0(p0 p0Var, AllRemindMsgUI allRemindMsgUI) {
        this.f196266d = p0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/AllRemindMsgUI$RemindHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f196266d.f196337i.getContext());
        int[] iArr = new int[2];
        if (view.getTag(R.id.ohu) instanceof int[]) {
            iArr = (int[]) view.getTag(R.id.ohu);
        }
        rVar.h(view, new m0(this), new n0(this, view), iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/ui/AllRemindMsgUI$RemindHolder$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
