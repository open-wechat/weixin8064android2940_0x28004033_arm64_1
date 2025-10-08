package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class g3 implements fm1.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final View f89633d;

    /* renamed from: e, reason: collision with root package name */
    public final MMActivity f89634e;

    /* renamed from: f, reason: collision with root package name */
    public View f89635f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f89636g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f89637h;

    /* renamed from: i, reason: collision with root package name */
    public View f89638i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f89639m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f89640n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f89641o = false;

    public g3(MMActivity mMActivity, View view) {
        this.f89634e = mMActivity;
        this.f89633d = view;
    }

    @Override // fm1.e0
    public void S4(gm1.k kVar) {
        a();
    }

    public final void a() {
        int i16 = gm1.t0.ya().f231664c;
        if (i16 <= 0 || !this.f89641o) {
            View view = this.f89635f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f89638i;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_MSG_TIPS_TITLE_STRING_SYNC, "");
        String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_MSG_TIPS_ICON_URL_STRING_SYNC, "");
        MMActivity mMActivity = this.f89634e;
        int dimensionPixelOffset = mMActivity.getResources().getDimensionPixelOffset(R.dimen.f36990qi);
        if (TextUtils.isEmpty(str2)) {
            this.f89637h.setImageResource(R.drawable.byw);
        } else {
            um1.g0.b(this.f89637h, str2, dimensionPixelOffset, R.drawable.byw, true);
        }
        if (TextUtils.isEmpty(str)) {
            this.f89636g.setText(mMActivity.getString(R.string.at9, Integer.valueOf(i16)));
        } else {
            this.f89636g.setText(str);
        }
        View view3 = this.f89635f;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f89638i != null) {
            if (TextUtils.isEmpty(str2)) {
                this.f89640n.setImageResource(R.drawable.byw);
            } else {
                um1.g0.b(this.f89640n, str2, dimensionPixelOffset, R.drawable.byw, true);
            }
            if (TextUtils.isEmpty(str)) {
                this.f89639m.setText(mMActivity.getString(R.string.at9, Integer.valueOf(i16)));
            } else {
                this.f89639m.setText(str);
            }
            View view4 = this.f89638i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/CardMsgEntranceController", "updateMsgLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // fm1.e0
    public void onChange() {
    }
}
