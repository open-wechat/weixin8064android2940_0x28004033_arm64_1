package com.tencent.mm.modelsimple;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.HashSet;
import java.util.LinkedList;
import nt0.b2;
import nt0.kc;
import nt0.w1;
import org.json.JSONObject;
import r53.i3;
import wq4.w06;
import wq4.x06;
import wq4.y06;

/* loaded from: classes7.dex */
public class h1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: g */
    public static final HashSet f67197g = new HashSet();

    /* renamed from: d */
    public final String f67198d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67199e;

    /* renamed from: f */
    public com.tencent.mm.modelbase.u0 f67200f;

    public h1(String str, int i16, int i17, LinkedList linkedList) {
        this.f67198d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x06();
        lVar.f66575b = new y06();
        lVar.f66576c = "/cgi-bin/micromsg-bin/statusnotify";
        lVar.f66577d = 251;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67199e = oVarA;
        x06 x06Var = (x06) oVarA.f66620a.f66594a;
        x06Var.f413891e = w1.s();
        x06Var.f413890d = i16;
        x06Var.f413892f = str;
        x06Var.f413893g = "" + System.currentTimeMillis();
        LinkedList linkedList2 = x06Var.f413895i;
        if (linkedList != null && linkedList.size() == i17) {
            x06Var.f413894h = i17;
            linkedList2.addAll(linkedList);
        }
        linkedList2.size();
    }

    public static boolean K() {
        ((br.x) ((jz.o) bv4.n0.c(jz.o.class))).getClass();
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_AUTH_EX_DEVICE_TIMESTAMP_LONG;
        long jT = r2VarD.t(y2Var, 0L);
        if (jT == 0 || rg0.j1.b().u()) {
            jT = kc.c();
            rg0.j1.u().d().x(y2Var, Long.valueOf(jT));
        }
        if (kc.c() - jT < 259200000) {
            return true;
        }
        m2.j("MicroMsg.NetSceneStatusNotify", "lastLoginTime:%s", qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, jT / 1000));
        return false;
    }

    public static void L(String str, int i16) {
        i8 i8VarB6 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().b6(str);
        if (i8VarB6 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("messageSvrId", Long.toString(i8VarB6.P0()));
                jSONObject.put("MsgCreateTime", Long.toString(i8VarB6.getCreateTime()));
                N(str, i16, "lastMessage", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }

    public static void M(String str, int i16) {
        m2.j("MicroMsg.NetSceneStatusNotify", "enterSession %s %s", str, Integer.valueOf(i16));
        if (!x8.K0(str) && rg0.j1.b().m()) {
            if (!b2.B(str) || d3.R3(str)) {
                L(str, i16);
            }
        }
    }

    public static void N(String str, int i16, String str2, String str3) {
        m2.j("MicroMsg.NetSceneStatusNotify", "enterSession %s %s %s %s", str, Integer.valueOf(i16), str2, str3);
        if (x8.K0(str)) {
            return;
        }
        if ((!b2.B(str) || d3.R3(str)) && rg0.j1.b().m()) {
            boolean z16 = true;
            if ((i16 == 2 || i16 == 5) && ho.m.a().b("StatusNotifyForbidEnterSession", 0) == 1) {
                z16 = false;
            }
            if (z16) {
                if (i16 == 16 || i16 == 15 || (i16 == 9 && ("deleteMessages".equals(str2) || "clearAllMsg".equals(str2)))) {
                    rg0.j1.n().f345592b.g(new h1(str, i16, str2, str3));
                } else if (K()) {
                    rg0.j1.n().f345592b.g(new h1(str, i16, str2, str3));
                }
            }
        }
    }

    public static void O(i8 i8Var, int i16, int i17) {
        if (i8Var != null) {
            m2.j("MicroMsg.NetSceneStatusNotify", "enterShareCardMessageStatusSession %s %s %s", i8Var.V0(), Integer.valueOf(i16), Integer.valueOf(i17));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("messageSvrId", Long.toString(i8Var.P0()));
                jSONObject.put("shareCardMessageStatus", Long.toString(i17));
                N(i8Var.V0(), i16, "shareCardMessageStatus", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }

    public static void P(i8 i8Var) {
        rg0.j1.i();
        if (!((Boolean) rg0.j1.u().d().m(y2.USERINFO_WEIXIN_MUL_TERMINAL_AUTOSYNC_BOOLEAN, Boolean.TRUE)).booleanValue()) {
            m2.j("MicroMsg.NetSceneStatusNotify", "[MicroMsg.MultiTerminalSyncMgr]autoSyncState close", null);
            return;
        }
        HashSet hashSet = f67197g;
        if (hashSet.contains(Long.valueOf(i8Var.getMsgId()))) {
            m2.j("MicroMsg.NetSceneStatusNotify", "[MicroMsg.MultiTerminalSyncMgr]sendSyncMultiTerminalCmd: has send cmd: msgSvrId:%d, msgLocalId:%d", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.getMsgId()));
            return;
        }
        hashSet.add(Long.valueOf(i8Var.getMsgId()));
        if (rg0.j1.b().m()) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append("<![CDATA[<downloadList><downloadItem><username>");
            sb6.append(i8Var.V0());
            sb6.append("</username><msgsvrid>");
            sb6.append(i8Var.P0());
            sb6.append("</msgsvrid></downloadItem></downloadList>]]>");
            String string = sb6.toString();
            m2.j("MicroMsg.NetSceneStatusNotify", "[MicroMsg.MultiTerminalSyncMgr]sendSyncMultiTerminalCmd:msgID:%d,  %s", Long.valueOf(i8Var.getMsgId()), sb6);
            if (K()) {
                rg0.j1.n().f345592b.g(new h1(w1.s(), 11, "DownloadFile", string));
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67200f = u0Var;
        return dispatch(sVar, this.f67199e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 251;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneStatusNotify", "onGYNetEnd. userName=" + this.f67198d + ", errType=" + i17 + ", errCode=" + i18 + ",errMsg=" + str, null);
        this.f67200f.onSceneEnd(i17, i18, str, this);
    }

    public h1(String str, int i16, String str2, String str3) {
        this.f67198d = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x06();
        lVar.f66575b = new y06();
        lVar.f66576c = "/cgi-bin/micromsg-bin/statusnotify";
        lVar.f66577d = 251;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67199e = oVarA;
        x06 x06Var = (x06) oVarA.f66620a.f66594a;
        x06Var.f413891e = w1.s();
        x06Var.f413890d = i16;
        x06Var.f413892f = str;
        x06Var.f413893g = "" + System.currentTimeMillis();
        w06 w06Var = new w06();
        x06Var.f413896m = w06Var;
        w06Var.f413041d = str2;
        w06Var.f413042e = str3;
        m2.j("MicroMsg.NetSceneStatusNotify", "real do status notify toUsername:%s code:%s funcName:%s args:%s", str, Integer.valueOf(i16), str2, str3);
    }
}
