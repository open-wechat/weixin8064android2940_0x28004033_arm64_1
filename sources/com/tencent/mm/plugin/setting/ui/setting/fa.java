package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.database.Cursor;

/* loaded from: classes7.dex */
public class fa implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsChattingBackgroundUI f151560d;

    public fa(SettingsChattingBackgroundUI settingsChattingBackgroundUI) {
        this.f151560d = settingsChattingBackgroundUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = SettingsChattingBackgroundUI.f150968i;
        this.f151560d.getClass();
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.b bVarAa = mv0.r0.aa();
        bVarAa.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBgInfoStorage", "getAll() called", null);
        xu4.a0 a0Var = bVarAa.f307171d;
        Cursor cursorA = a0Var.a("select chattingbginfo.username,chattingbginfo.bgflag,chattingbginfo.path,chattingbginfo.reserved1,chattingbginfo.reserved2,chattingbginfo.reserved3,chattingbginfo.reserved4 from chattingbginfo  ", null, 0);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsChattingBackgroundUI", "applyToAll : cursor is null", null);
            return;
        }
        ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
        mv0.j0 j0VarFa = mv0.r0.fa();
        if (cursorA.moveToFirst()) {
            while (!cursorA.isAfterLast()) {
                String string = cursorA.getString(0);
                cursorA.getInt(1);
                cursorA.getString(2);
                cursorA.getString(3);
                cursorA.getString(4);
                cursorA.getInt(5);
                cursorA.getInt(6);
                com.tencent.mm.vfs.w6.h(j0VarFa.s0(string == null ? "" : string, true));
                if (string == null) {
                    string = "";
                }
                com.tencent.mm.vfs.w6.h(j0VarFa.s0(string, false));
                cursorA.moveToNext();
            }
        }
        cursorA.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBgInfoStorage", "deleteAll() called", null);
        if (a0Var.delete("chattingbginfo", null, null) > 0) {
            bVarAa.doNotify();
        }
    }
}
