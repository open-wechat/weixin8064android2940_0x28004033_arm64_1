package com.tencent.mm.modelsimple;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import wq4.e53;
import wq4.f53;

/* loaded from: classes4.dex */
public class n0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: h */
    public static final Map f67233h = new HashMap();

    /* renamed from: i */
    public static Map f67234i;

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f67235d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f67236e;

    /* renamed from: f */
    public final boolean f67237f;

    /* renamed from: g */
    public IListener f67238g;

    public n0(int i16, boolean z16) {
        String[] strArrSplit;
        this.f67237f = false;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new e53();
        lVar.f66575b = new f53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getdisasterinfo";
        lVar.f66577d = 775;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67235d = oVarA;
        oVarA.f66624e = 1;
        ((e53) oVarA.f66620a.f66594a).f397932d = i16;
        this.f67237f = z16;
        synchronized (this) {
            if (f67234i == null) {
                m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz loadNoticeContentMap noticeContentMap", null);
                f67234i = new HashMap();
                SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("disaster_pref", 4);
                String string = sharedPreferences.getString("disaster_new_noticeid_list_key", "");
                if (!x8.K0(string) && (strArrSplit = string.split(";")) != null && strArrSplit.length > 0) {
                    String str = "";
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(",");
                        try {
                            if (x8.U(strArrSplit2[0], 0L) > 0) {
                                if (x8.H1(x8.U(strArrSplit2[1], 0L)) < 86400) {
                                    String string2 = sharedPreferences.getString(strArrSplit2[0], "");
                                    if (!x8.K0(string2)) {
                                        str = str + strArrSplit2[0] + "," + strArrSplit2[1] + ";";
                                        ((HashMap) f67234i).put(strArrSplit2[0], string2);
                                    }
                                } else {
                                    editorEdit.remove(strArrSplit2[0]).commit();
                                }
                            }
                        } catch (Exception e16) {
                            m2.e("MicroMsg.NetSceneGetDisasterInfo", "summerdiz loadNoticeContentMap noticeContentMap error:%s", e16.getMessage());
                        }
                    }
                    editorEdit.putString("disaster_new_noticeid_list_key", str).commit();
                    m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz loadNoticeContentMap noticeContentMap newNoticeIdList[%s], noticeidTickMap[%s]", str, f67233h);
                }
                m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz loadNoticeContentMap noticeContentMap done noticeContentMap[%s]", f67234i);
            }
        }
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo noticeid[%d], manualauthSucc[%b], stack[%s]", Integer.valueOf(i16), Boolean.valueOf(this.f67237f), new c4());
    }

    public static void K(n0 n0Var, String str, String str2) {
        n0Var.getClass();
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("disaster_pref", 4);
        String string = sharedPreferences.getString("disaster_new_noticeid_list_key", "");
        if (!x8.K0(string)) {
            string = string + ";";
        }
        String str3 = string + str + "," + x8.i1();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.putString("disaster_new_noticeid_list_key", str3);
        editorEdit.commit();
        ((HashMap) f67234i).put(str, str2);
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz saveDisasterNotice newNoticeIdList[%s], noticeId[%s], content[%s]", sharedPreferences.getString("disaster_new_noticeid_list_key", ""), str, sharedPreferences.getString(str, ""));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f67235d;
        e53 e53Var = (e53) oVar.f66620a.f66594a;
        Map map = f67233h;
        long jK1 = x8.k1((Long) ((HashMap) map).get("" + e53Var.f397932d), 0L);
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo doScene noticeid[%d], tick[%d], noticeidTickMap[%s]", Integer.valueOf(e53Var.f397932d), Long.valueOf(jK1), map);
        if (jK1 != 0 && SystemClock.elapsedRealtime() - jK1 < 1800000) {
            m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo doScene disasterTick within half an hour, drop it [%s]", Integer.valueOf(e53Var.f397932d));
            return -1;
        }
        String str = (String) ((HashMap) f67234i).get("" + e53Var.f397932d);
        String str2 = str != null ? str : "";
        if (x8.K0(str2)) {
            this.f67236e = u0Var;
            return dispatch(sVar, oVar, this);
        }
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo doScene found cache[%d, %s]", Integer.valueOf(e53Var.f397932d), str2);
        rg0.j1.e().j(new m0(this, str2, false));
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 775;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetDisasterInfo", "summerdiz NetSceneGetDisasterInfo onGYNetEnd netId[%d], errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            rg0.j1.e().j(new m0(this, ((f53) this.f67235d.f66621b.f66604a).f398784d, true));
        }
        this.f67236e.onSceneEnd(i17, i18, str, this);
    }
}
