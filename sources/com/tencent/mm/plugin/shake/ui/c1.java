package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import tw4.t4;

/* loaded from: classes9.dex */
public class c1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeTvHistoryListUI f152495d;

    public c1(ShakeTvHistoryListUI shakeTvHistoryListUI) {
        this.f152495d = shakeTvHistoryListUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int iDelete;
        if (menuItem.getItemId() != 0) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = 1;
        ShakeTvHistoryListUI shakeTvHistoryListUI = this.f152495d;
        String str = shakeTvHistoryListUI.f152469g;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        g0Var.c(12662, objArr);
        jq3.i0 i0VarYa = eq3.h0.ya();
        String str2 = shakeTvHistoryListUI.f152469g;
        i0VarYa.getClass();
        if (x8.K0(str2)) {
            iDelete = -1;
        } else {
            iDelete = i0VarYa.f282264d.delete(i0VarYa.getTableName(), "username = '" + str2 + "'", null);
        }
        if (iDelete < 0) {
            m2.j("MicroMsg.ShakeTvHistoryListUI", "delete tv history fail, ret[%d]", Integer.valueOf(iDelete));
        } else {
            n8.e().g(new jq3.h(1, shakeTvHistoryListUI.f152469g));
        }
        shakeTvHistoryListUI.f152467e.f();
    }
}
