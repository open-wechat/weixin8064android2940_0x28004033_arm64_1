package com.tencent.mm.contact;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.Set;
import nt0.b2;
import r53.i3;
import rg0.j1;
import xu4.a0;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f61765d;

    public c(d dVar) {
        this.f61765d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = b2.f314095a;
        LinkedList<d3> linkedList = new LinkedList();
        Cursor cursorA = ((a0) ((u1) ((i3) j1.s(i3.class))).fa().f183662d).a("select  username, alias, conRemark, domainList, nickname, pyInitial, quanPin, showHead, type, uiType, weiboFlag, weiboNickname, conRemarkPYFull, conRemarkPYShort, lvbuff, verifyFlag, encryptUsername, chatroomFlag, deleteFlag, contactLabelIds, descWordingId, openImAppid, sourceExtInfo, rowid, contactExtra from rcontact ", null, 0);
        if (cursorA.getCount() == 0) {
            cursorA.close();
        } else {
            cursorA.moveToFirst();
            do {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorA);
                linkedList.add(d3Var);
            } while (cursorA.moveToNext());
            cursorA.close();
            linkedList.size();
        }
        for (d3 d3Var2 : linkedList) {
            d3Var2.n3(d3Var2.i2());
            j1.i();
            ((u1) ((i3) j1.s(i3.class))).fa().o0(d3Var2.h1(), d3Var2);
        }
        j1.u().d().x(y2.USERINFO_CONTACT_UPDATE_USERNAME_BOOLEAN_SYNC, Boolean.TRUE);
        this.f61765d.f61768e = true;
        m2.j("MicroMsg.ContactUpgradeHelper", "refreshUserName, updateUserNameFlag done!", null);
    }
}
