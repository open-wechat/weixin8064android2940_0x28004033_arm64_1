package com.tencent.mm.ui.chatting.component.biz;

import bu0.x2;
import bv4.n0;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cu0.h f187113e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f187114f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f187115g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f187116h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f187117i;

    public l(a aVar, boolean z16, cu0.h hVar, d3 d3Var, String str, boolean z17) {
        this.f187117i = aVar;
        this.f187112d = z16;
        this.f187113e = hVar;
        this.f187114f = d3Var;
        this.f187115g = str;
        this.f187116h = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        boolean z16 = this.f187112d;
        d3 d3Var = this.f187114f;
        cu0.h hVar = this.f187113e;
        if (!z16 || hVar == null || d3Var == null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "bizChatInfo:%s  talker:%s", hVar, d3Var);
        } else {
            a aVar = this.f187117i;
            String str = this.f187115g;
            aVar.i0(true, str);
            x2.sa().getClass();
            String str2 = String.format("%s;%s;%d", hVar.field_brandUserName, hVar.field_bizChatServId, Long.valueOf(System.currentTimeMillis() / 1000));
            p90.j jVar = (p90.j) n0.c(p90.j.class);
            String str3 = hVar.field_brandUserName;
            ((o90.e) jVar).getClass();
            h1.N(str3, 7, "EnterpriseChatStatus", str2);
            if (this.f187116h) {
                if (hVar.I0()) {
                    cu0.y yVarMa = x2.ma();
                    String str4 = hVar.field_bizChatServId;
                    yVarMa.getClass();
                    j1.n().f345592b.g(new cu0.h0(str4, str, true));
                } else {
                    String str5 = cu0.r.f206087a;
                    List<String> listF0 = hVar.F0();
                    if (listF0 == null) {
                        m2.s("MicroMsg.BizChatInfoStorageLogic", "updateBizChatMember: list == null", null);
                    } else {
                        LinkedList linkedList = new LinkedList();
                        for (String str6 : listF0) {
                            cu0.a0 a0VarX0 = x2.Ba().x0(str6);
                            if (a0VarX0 != null && a0VarX0.D0()) {
                                linkedList.add(str6);
                            }
                        }
                        if (linkedList.size() > 0) {
                            x2.ma().b(linkedList, hVar.field_brandUserName);
                        } else {
                            m2.s("MicroMsg.BizChatInfoStorageLogic", "updateBizChatMember: no need to update", null);
                        }
                    }
                }
            }
            if (!x8.K0(hVar.field_brandUserName)) {
                String strG0 = x2.Ba().G0(hVar.field_brandUserName);
                cu0.a0 a0VarX02 = x2.Ba().x0(strG0);
                Object[] objArr = new Object[3];
                objArr[0] = hVar.field_brandUserName;
                objArr[1] = strG0;
                objArr[2] = Boolean.valueOf(a0VarX02 == null);
                m2.j("MicroMsg.ChattingUI.BizComponent", "updateBizChatMyUserInfo: %s:%s,myBizChatUserInfo is null:%s", objArr);
                if (x8.K0(strG0) || a0VarX02 == null || a0VarX02.D0() || x8.K0(a0VarX02.field_addMemberUrl)) {
                    x2.ma().h(hVar.field_brandUserName, aVar);
                }
            }
        }
        System.currentTimeMillis();
    }
}
