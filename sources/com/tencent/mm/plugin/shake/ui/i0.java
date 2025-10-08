package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes9.dex */
public class i0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152529d;

    public i0(ShakeMsgListUI shakeMsgListUI) {
        this.f152529d = shakeMsgListUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ShakeMsgListUI shakeMsgListUI = this.f152529d;
        eq3.u uVar = shakeMsgListUI.f152350e;
        String strValueOf = String.valueOf(shakeMsgListUI.f152358p);
        uVar.getClass();
        m2.j("MicroMsg.ShakeMessageStorage", "delBySvrId = " + uVar.f223181d.delete(uVar.getTableName(), "svrid = '" + strValueOf + "'", null), null);
        shakeMsgListUI.f152351f.f();
    }
}
