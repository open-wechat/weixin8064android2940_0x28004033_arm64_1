package jx4;

import android.app.Activity;
import android.view.View;
import bs.x;
import bv4.n0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qx4.c f284580d;

    /* renamed from: e */
    public final /* synthetic */ Activity f284581e;

    public a(qx4.c cVar, Activity activity) {
        this.f284580d = cVar;
        this.f284581e = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/sheet/ForwardBottomSheetHelper$shareToYuanBao$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((x60.g) ((x) n0.c(x.class))).fa(this.f284581e, this.f284580d.e(), 8);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/sheet/ForwardBottomSheetHelper$shareToYuanBao$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
