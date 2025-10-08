package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class pc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yc f110222d;

    public pc(yc ycVar) {
        this.f110222d = ycVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yc ycVar = this.f110222d;
        ycVar.f110426b.W3(4);
        ycVar.b("attendClick");
        if (((zd2.v0) ycVar.f110426b.business(zd2.v0.class)).C) {
            d72.b.M3(ycVar.f110426b, aj0.b.f3782m3, null, 2, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            tw4.u7.m(ycVar.f110428d.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dly));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/LiveProductGiftCardWidget$bindAttendButton$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
