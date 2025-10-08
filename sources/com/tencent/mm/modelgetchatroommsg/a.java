package com.tencent.mm.modelgetchatroommsg;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.g2;
import com.tencent.mm.storage.h2;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import qp4.m1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f66796e;

    public a(b bVar, String str) {
        this.f66796e = bVar;
        this.f66795d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        this.f66796e.getClass();
        String str2 = this.f66795d;
        String str3 = "MicroMsg.GetChatroomMsgChecker";
        if (x8.K0(str2)) {
            m2.s("MicroMsg.GetChatroomMsgChecker", "[checkDirtyBlock] username is null!", null);
            return;
        }
        long jA = kc.a();
        long j16 = jA - 259200000;
        m2.j("MicroMsg.GetChatroomMsgChecker", "[checkDirtyBlock] serverTime:" + jA + " beforeTime:" + j16 + " beforeTime format:" + m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, j16 / 1000) + "username:" + str2, null);
        h2 h2Var = (h2) ((u1) ((i3) j1.s(i3.class))).aa();
        g2 g2VarI = h2Var.i(str2);
        if (g2VarI.field_seqBlockInfo != null) {
            LinkedList linkedList = new LinkedList();
            mn.d dVar = g2VarI.field_seqBlockInfo;
            if (dVar != null) {
                Iterator it = dVar.f305937d.iterator();
                while (it.hasNext()) {
                    mn.c cVar = (mn.c) it.next();
                    if (cVar.f305936g <= j16) {
                        linkedList.add(cVar);
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder("clear:");
            Iterator it5 = linkedList.iterator();
            while (true) {
                str = "[";
                if (!it5.hasNext()) {
                    break;
                }
                mn.c cVar2 = (mn.c) it5.next();
                sb6.append("[" + cVar2.f305933d);
                sb6.append(":");
                StringBuilder sb7 = new StringBuilder();
                str2 = str2;
                sb7.append(cVar2.f305934e);
                sb7.append("] time:");
                sb6.append(sb7.toString());
                sb6.append(m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, cVar2.f305936g / 1000));
                sb6.append(APLogFileUtil.SEPARATOR_LOG);
                g2VarI.field_seqBlockInfo.f305937d.remove(cVar2);
            }
            sb6.append("\nafter:");
            for (Iterator it6 = g2VarI.field_seqBlockInfo.f305937d.iterator(); it6.hasNext(); it6 = it6) {
                mn.c cVar3 = (mn.c) it6.next();
                StringBuilder sb8 = new StringBuilder(str);
                sb8.append(cVar3.f305933d);
                sb6.append(sb8.toString());
                sb6.append(":");
                sb6.append(cVar3.f305934e + "] time:");
                sb6.append(m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, cVar3.f305936g / 1000));
                sb6.append(APLogFileUtil.SEPARATOR_LOG);
                str3 = str3;
                str = str;
                str2 = str2;
            }
            String str4 = str2;
            String str5 = str3;
            if (linkedList.size() > 0) {
                m2.j(str5, "[checkDirtyBlock] ret:" + h2Var.o(g2VarI) + " result:" + sb6.toString(), null);
            }
            int size = linkedList.size();
            int size2 = g2VarI.field_seqBlockInfo.f305937d.size();
            m2.j("MicroMsg.GetChatroomReporter", "[report] chatroomId:%s cleanCount:%s count:%s ", str4, Integer.valueOf(size), Integer.valueOf(size2));
            if (size > 0) {
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.idkeyStat(403L, 67L, 1L, true);
                fVar.idkeyStat(403L, 68L, size, true);
            }
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.idkeyStat(403L, 70L, size2, true);
            if (size2 <= 5) {
                fVar2.idkeyStat(403L, 71L, 1L, true);
                return;
            }
            if (size2 <= 10) {
                fVar2.idkeyStat(403L, 72L, 1L, true);
                return;
            }
            if (size2 <= 20) {
                fVar2.idkeyStat(403L, 73L, 1L, true);
                return;
            }
            if (size2 <= 30) {
                fVar2.idkeyStat(403L, 74L, 1L, true);
            } else if (size2 <= 50) {
                fVar2.idkeyStat(403L, 75L, 1L, true);
            } else {
                fVar2.idkeyStat(403L, 76L, 1L, true);
            }
        }
    }
}
