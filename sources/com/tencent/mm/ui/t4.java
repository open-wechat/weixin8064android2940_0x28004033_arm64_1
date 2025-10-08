package com.tencent.mm.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.ui.base.preference.IconPreference;

/* loaded from: classes9.dex */
public class t4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f196666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f196667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u4 f196668f;

    public t4(u4 u4Var, String str, Bitmap bitmap) {
        this.f196668f = u4Var;
        this.f196666d = str;
        this.f196667e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("download url ");
        String str = this.f196666d;
        sb6.append(str);
        sb6.append(" , result ");
        Bitmap bitmap = this.f196667e;
        sb6.append(bitmap == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", sb6.toString(), null);
        u4 u4Var = this.f196668f;
        IconPreference iconPreference = (IconPreference) u4Var.f197703a.f185066w.h("jd_market_entrance");
        if (iconPreference != null) {
            if (str.equals(u4Var.f197703a.C)) {
                iconPreference.Y(bitmap);
                u4Var.f197703a.C = null;
            }
            u4Var.f197703a.f185066w.notifyDataSetChanged();
        }
        if (str.equals(u4Var.f197703a.f185074z)) {
            ((IconPreference) u4Var.f197703a.f185066w.h("find_friends_by_look")).T = new BitmapDrawable(u4Var.f197703a.getContext().getResources(), bitmap);
            FindMoreFriendsUI findMoreFriendsUI = u4Var.f197703a;
            findMoreFriendsUI.f185074z = null;
            findMoreFriendsUI.f185066w.notifyDataSetChanged();
        }
        if (str.equals(u4Var.f197703a.A)) {
            ((IconPreference) u4Var.f197703a.f185066w.h("find_friends_by_search")).T = new BitmapDrawable(u4Var.f197703a.getContext().getResources(), bitmap);
            FindMoreFriendsUI findMoreFriendsUI2 = u4Var.f197703a;
            findMoreFriendsUI2.A = null;
            findMoreFriendsUI2.f185066w.notifyDataSetChanged();
        }
        if (str.equals(u4Var.f197703a.f185062u.f185616b)) {
            ((IconPreference) u4Var.f197703a.f185066w.h("find_friends_by_look")).Y(bitmap);
            FindMoreFriendsUI findMoreFriendsUI3 = u4Var.f197703a;
            findMoreFriendsUI3.f185062u.f185616b = null;
            findMoreFriendsUI3.f185066w.notifyDataSetChanged();
        }
        if (str.equals(u4Var.f197703a.B)) {
            ((IconPreference) u4Var.f197703a.f185066w.h("find_friends_by_search")).Y(bitmap);
            FindMoreFriendsUI findMoreFriendsUI4 = u4Var.f197703a;
            findMoreFriendsUI4.B = null;
            findMoreFriendsUI4.f185066w.notifyDataSetChanged();
        }
        if (str.equals(u4Var.f197703a.f185055p1)) {
            ((IconPreference) u4Var.f197703a.f185066w.h("my_life_around")).Y(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, bitmap.getWidth() * 0.1f));
            FindMoreFriendsUI findMoreFriendsUI5 = u4Var.f197703a;
            findMoreFriendsUI5.f185055p1 = null;
            findMoreFriendsUI5.f185066w.notifyDataSetChanged();
        }
    }
}
