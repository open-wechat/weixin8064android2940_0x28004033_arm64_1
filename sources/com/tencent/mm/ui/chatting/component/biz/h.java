package com.tencent.mm.ui.chatting.component.biz;

import android.content.DialogInterface;
import android.content.res.Resources;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import cu0.q0;
import java.util.LinkedList;
import rg0.j1;
import wq4.mi;
import wq4.ni;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f187100e;

    public h(a aVar, LinkedList linkedList) {
        this.f187100e = aVar;
        this.f187099d = linkedList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        ni niVar = new ni();
        int i17 = 0;
        while (true) {
            LinkedList linkedList = this.f187099d;
            if (i17 >= linkedList.size()) {
                a aVar = this.f187100e;
                aVar.getClass();
                m2.j("MicroMsg.ChattingUI.BizComponent", "updateBizChatMemberList()", null);
                String string = aVar.f186947d.q().getString(R.string.i4_);
                cu0.y yVarMa = x2.ma();
                cu0.h hVar = aVar.f187066f;
                String str = hVar.field_brandUserName;
                String str2 = hVar.field_bizChatServId;
                yVarMa.getClass();
                q0 q0Var = new q0(str, str2, null, niVar, aVar);
                j1.n().f345592b.g(q0Var);
                nx4.c cVar = aVar.f186947d;
                cVar.S(cVar.g(), aVar.f186947d.q().getString(R.string.f46545yv), string, true, true, new j(aVar, q0Var));
                return;
            }
            mi miVar = new mi();
            miVar.f404916d = (String) linkedList.get(i17);
            niVar.f405662d.add(miVar);
            i17++;
        }
    }
}
