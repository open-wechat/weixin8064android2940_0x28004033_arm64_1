package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.database.Cursor;

/* loaded from: classes7.dex */
public class x7 extends com.tencent.mm.ui.r9 {

    /* renamed from: o, reason: collision with root package name */
    public int[] f69946o;

    /* renamed from: p, reason: collision with root package name */
    public String f69947p;

    /* renamed from: q, reason: collision with root package name */
    public v7 f69948q;

    public x7(Context context, com.tencent.mm.ui.q9 q9Var) {
        super(context, new rz0.d0());
        this.f196428h = q9Var;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        rz0.d0 d0Var = (rz0.d0) obj;
        if (d0Var == null) {
            d0Var = new rz0.d0();
        }
        d0Var.a(cursor);
        return d0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f2  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.x7.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        rz0.e0 e0VarFa = nz0.k.fa();
        String str = this.f69947p;
        e0VarFa.getClass();
        StringBuilder sb6 = new StringBuilder();
        if (str != null && str.length() > 0) {
            sb6.append(" where ( ");
            sb6.append("facebookfriend.fbname like '%" + str + "%' or ");
            sb6.append("facebookfriend.nickname like '%" + str + "%' or ");
            sb6.append("facebookfriend.username like '%" + str + "%' ) ");
        }
        s(e0VarFa.f350921d.a("select facebookfriend.fbid,facebookfriend.fbname,facebookfriend.fbimgkey,facebookfriend.status,facebookfriend.username,facebookfriend.nickname,facebookfriend.nicknamepyinitial,facebookfriend.nicknamequanpin,facebookfriend.sex,facebookfriend.personalcard,facebookfriend.province,facebookfriend.city,facebookfriend.signature,facebookfriend.alias,facebookfriend.type,facebookfriend.email from facebookfriend  " + sb6.toString() + " order by  case when status = 100 then 0  when status = 102 then 3  when status = 101 then 1 else 2 end  , nicknamepyinitial", null, 0));
        this.f69946o = new int[getCount()];
        v7 v7Var = this.f69948q;
        if (v7Var != null && this.f69947p != null) {
            int count = j().getCount();
            MMFBFriendUI mMFBFriendUI = ((d8) v7Var).f69475a;
            if (count > 0) {
                mMFBFriendUI.f69155i.setVisibility(8);
            } else {
                mMFBFriendUI.f69155i.setVisibility(0);
            }
        }
        notifyDataSetChanged();
    }
}
