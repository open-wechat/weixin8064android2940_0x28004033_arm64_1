package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class v5 extends u5 {
    public v5(int i16, long j16, long j17, int i17, String str, String str2, String str3, String str4, String str5, String str6, int i18, String str7, String str8, int i19, int i26, String str9, String str10, int i27) {
        this.f136939n = i16;
        HashMap map = new HashMap();
        map.put("totalNum", i16 + "");
        map.put("totalAmount", j16 + "");
        map.put("perValue", j17 + "");
        map.put("hbType", i17 + "");
        boolean z16 = x8.f182599a;
        map.put("wishing", URLEncoder.encode(str == null ? "" : str));
        map.put("sendUserName", str5);
        if (!x8.K0(str8)) {
            map.put("unique_id", str8);
        }
        map.put("user_confirm_jump", String.valueOf(i19));
        map.put("unpay_type", String.valueOf(i26));
        map.put("cancel_sendid", str9);
        map.put("expression_md5", str10);
        map.put("expression_type", "" + i27);
        if (!x8.K0(str3)) {
            map.put(gl.d4.COL_USERNAME, str3);
            if (com.tencent.mm.storage.d3.E4(str3)) {
                map.put("chatroomUserCnt", ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(str3) + "");
            }
        }
        if (!x8.K0(str2)) {
            map.put("headImg", URLEncoder.encode(str2));
            map.put("nickName", URLEncoder.encode(str6 == null ? "" : str6));
            if (!x8.K0(str4)) {
                map.put("receiveNickName", URLEncoder.encode(str4));
            }
        }
        map.put("inWay", i18 + "");
        if (i18 == 0 || i18 == 1 || i18 == 7) {
            map.put("needSendToMySelf", "0");
        }
        if (!x8.K0(str7)) {
            map.put("showSourceMac", URLEncoder.encode(str7));
        }
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "20");
        map.put("union_source", "0");
        Object[] objArr = new Object[4];
        objArr[0] = str8;
        objArr[1] = Integer.valueOf(i19);
        objArr[2] = Integer.valueOf(i26);
        objArr[3] = str9 != null ? str9 : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePrepareLuckyMoneyUnion", "NetScenePrepareLuckyMoneyUnion request :uniqueId:%s, userConfiremJump:%s, unpayType:%s, cancelSendId:%s", objArr);
        setRequestData(map);
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.u5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/unionhb/requestunionhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.u5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4915;
    }
}
