package com.tencent.mm.ui;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class af {

    /* renamed from: a */
    public final LinearLayout f185548a;

    /* renamed from: b */
    public final View f185549b;

    /* renamed from: c */
    public final TextView f185550c;

    /* renamed from: d */
    public final /* synthetic */ MultiTalkRoomPopupNav f185551d;

    public af(MultiTalkRoomPopupNav multiTalkRoomPopupNav, boolean z16, ve veVar) {
        this.f185551d = multiTalkRoomPopupNav;
        this.f185549b = multiTalkRoomPopupNav.findViewById(R.id.bzg);
        this.f185550c = (TextView) multiTalkRoomPopupNav.findViewById(R.id.jx9);
        this.f185548a = (LinearLayout) multiTalkRoomPopupNav.findViewById(R.id.czs);
    }

    public static void a(af afVar) {
        afVar.getClass();
        int i16 = MultiTalkRoomPopupNav.B;
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = afVar.f185551d;
        multiTalkRoomPopupNav.i(false);
        LinearLayout linearLayout = afVar.f185548a;
        if (linearLayout.getVisibility() == 0) {
            multiTalkRoomPopupNav.k(linearLayout, 300L);
        }
    }
}
