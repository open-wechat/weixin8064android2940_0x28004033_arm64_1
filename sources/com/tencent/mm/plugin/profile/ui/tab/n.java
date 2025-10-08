package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.R;
import tw4.u7;
import wq4.dj;
import wq4.rv1;

/* loaded from: classes13.dex */
public final class n implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ u f145290a;

    /* renamed from: b */
    public final /* synthetic */ boolean f145291b;

    /* renamed from: c */
    public final /* synthetic */ String f145292c;

    public n(u uVar, boolean z16, String str) {
        this.f145290a = uVar;
        this.f145291b = z16;
        this.f145292c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        u uVar = this.f145290a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = uVar.f145358o;
        if (r3Var != null && r3Var.isShowing()) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = uVar.f145358o;
            kotlin.jvm.internal.o.d(r3Var2);
            r3Var2.dismiss();
        }
        if (uVar.f145344a.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "activity.isFinishing", null);
            return Boolean.TRUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "reserve: cgi result: type = %s, code = %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        Context context = uVar.f145356m;
        boolean z16 = this.f145291b;
        if (i16 != 0 || fVar.f66521b != 0) {
            String string = z16 ? context.getString(R.string.e1o) : context.getString(R.string.e07);
            kotlin.jvm.internal.o.d(string);
            Toast toastMakeText = u7.makeText(context, string, 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            return Boolean.TRUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ContactBizHeaderLiveNoticeLogic", "cgi ok,  " + z16, null);
        String finderUserName = this.f145292c;
        if (z16) {
            com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
            kotlin.jvm.internal.o.f(finderUserName, "$finderUserName");
            dj djVar = uVar.f145357n;
            kotlin.jvm.internal.o.d(djVar);
            String notice_id = djVar.f397382g;
            kotlin.jvm.internal.o.f(notice_id, "notice_id");
            rv1 rv1VarE = j1Var.e(finderUserName, notice_id);
            if (rv1VarE != null) {
                rv1VarE.set(1, 0);
            }
            Toast toastMakeText2 = u7.makeText(context, context.getString(R.string.e0j), 0);
            toastMakeText2.setGravity(17, 0, 0);
            toastMakeText2.show();
        } else {
            com.tencent.mm.plugin.finder.feed.model.j1 j1Var2 = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
            kotlin.jvm.internal.o.f(finderUserName, "$finderUserName");
            dj djVar2 = uVar.f145357n;
            kotlin.jvm.internal.o.d(djVar2);
            String notice_id2 = djVar2.f397382g;
            kotlin.jvm.internal.o.f(notice_id2, "notice_id");
            rv1 rv1VarE2 = j1Var2.e(finderUserName, notice_id2);
            if (rv1VarE2 != null) {
                rv1VarE2.set(1, 1);
            }
            u7.i(context, context.getResources().getString(R.string.cn8), R.raw.icons_filled_done);
        }
        uVar.c(z16);
        return Boolean.TRUE;
    }
}
