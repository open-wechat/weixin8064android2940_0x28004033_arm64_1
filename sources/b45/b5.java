package b45;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.pluginsdk.model.q2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b5 implements g6 {

    /* renamed from: a */
    public final /* synthetic */ WXMediaMessage f11987a;

    /* renamed from: b */
    public final /* synthetic */ String f11988b;

    /* renamed from: c */
    public final /* synthetic */ int f11989c;

    /* renamed from: d */
    public final /* synthetic */ LinkedList f11990d;

    /* renamed from: e */
    public final /* synthetic */ SendAppMessageWrapperUI f11991e;

    public b5(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXMediaMessage wXMediaMessage, String str, int i16, LinkedList linkedList) {
        this.f11991e = sendAppMessageWrapperUI;
        this.f11987a = wXMediaMessage;
        this.f11988b = str;
        this.f11989c = i16;
        this.f11990d = linkedList;
    }

    public void b(int i16, Object obj) {
        h21.b5 b5Var;
        Iterator it;
        com.tencent.mm.pluginsdk.model.app.m mVar;
        WXMiniProgramObject wXMiniProgramObject;
        String str;
        WXMediaMessage wXMediaMessage;
        char c16;
        char c17;
        String strB;
        String strB2;
        String str2;
        com.tencent.mm.plugin.report.service.g0 g0Var;
        Object[] objArr;
        Integer numValueOf;
        LinkedList linkedList;
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        String str3 = this.f11988b;
        int i17 = this.f11989c;
        int i18 = SendAppMessageWrapperUI.C;
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f11991e;
        sendAppMessageWrapperUI.getClass();
        WXMediaMessage wXMediaMessage2 = this.f11987a;
        if (wXMediaMessage2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "dealSendWXMediaMessageCallBack error, WXMediaMessage == null", null);
            sendAppMessageWrapperUI.finish();
            return;
        }
        LinkedList linkedList2 = this.f11990d;
        if (linkedList2 == null || linkedList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "dealSendWXMediaMessageCallBack error, toUserList is isEmpty, status:%d, text:%s", Integer.valueOf(i16), str3);
            sendAppMessageWrapperUI.finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "dealSendWXMediaMessageCallBack  status:%d, type:%d", Integer.valueOf(i16), Integer.valueOf(wXMediaMessage2.getType()));
        int type = wXMediaMessage2.getType();
        int i19 = 1;
        if (type == 2) {
            if (i16 == 1) {
                com.tencent.mm.pluginsdk.ui.tools.c7.c(sendAppMessageWrapperUI.f197668u, sendAppMessageWrapperUI.f197656f, wXMediaMessage2, linkedList2);
                return;
            }
            if (i16 == 2) {
                sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                sendAppMessageWrapperUI.setResult(0);
                sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                return;
            }
        }
        if (type == 5) {
            if (i16 == 1) {
                com.tencent.mm.pluginsdk.ui.tools.c7.c(sendAppMessageWrapperUI.f197668u, sendAppMessageWrapperUI.f197656f, wXMediaMessage2, linkedList2);
                return;
            }
            if (i16 == 2) {
                sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                if (!x8.C0(obj, "cb_msg_is_null") && !x8.C0(obj, "cb_key_user_list_is_empty")) {
                    sendAppMessageWrapperUI.finish();
                }
                sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                return;
            }
        }
        if (type == 8) {
            if (i16 != 1) {
                if (i16 == 2) {
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    sendAppMessageWrapperUI.finish();
                    return;
                }
            }
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue > x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("InputLimitSendThirdPartyAppMsgEmotionBufSize"), 524288)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "third party shared emoji can't bigger 512 KB", null);
                }
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                com.tencent.mm.pluginsdk.model.app.m mVar2 = sendAppMessageWrapperUI.f197656f;
                g0Var2.c(13461, mVar2.field_appId, mVar2.field_appName, Integer.valueOf(iIntValue));
                return;
            }
            return;
        }
        if (type != 36) {
            if (type == 38) {
                if (i16 == 1) {
                    com.tencent.mm.pluginsdk.ui.tools.c7.c(sendAppMessageWrapperUI.f197668u, sendAppMessageWrapperUI.f197656f, wXMediaMessage2, linkedList2);
                    return;
                }
                if (i16 == 2) {
                    if (obj instanceof q2) {
                        linkedList = linkedList2;
                        sendAppMessageWrapperUI.f197661n = tw4.e1.P(sendAppMessageWrapperUI, sendAppMessageWrapperUI.getString(R.string.yv), sendAppMessageWrapperUI.getString(R.string.zq), true, true, new f5(sendAppMessageWrapperUI, obj));
                    } else {
                        linkedList = linkedList2;
                    }
                    sendAppMessageWrapperUI.S6(str3, linkedList, i17);
                    return;
                }
                if (i16 == 3) {
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                } else {
                    if (i16 == 6 && (r3Var = sendAppMessageWrapperUI.f197661n) != null) {
                        r3Var.dismiss();
                        sendAppMessageWrapperUI.f197661n = null;
                        return;
                    }
                    return;
                }
            }
            if (type == 76) {
                if (i16 == 1) {
                    sendAppMessageWrapperUI.f197661n = com.tencent.mm.ui.widget.dialog.r3.g(sendAppMessageWrapperUI, sendAppMessageWrapperUI.getString(R.string.ggc), true, 0, null);
                    return;
                }
                if (i16 != 2) {
                    if (i16 == 3) {
                        if (x8.C0(obj, "cb_msg_is_null") || x8.C0(obj, "cb_key_user_list_is_empty")) {
                            return;
                        }
                        sendAppMessageWrapperUI.finish();
                        return;
                    }
                    if (i16 == 5) {
                        com.tencent.mm.pluginsdk.model.app.d5.c(sendAppMessageWrapperUI, com.tencent.mm.pluginsdk.model.app.d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -1), true, false);
                        sendAppMessageWrapperUI.finish();
                        return;
                    } else if (i16 != 6) {
                        return;
                    }
                }
                sendAppMessageWrapperUI.runOnUiThread(new g5(sendAppMessageWrapperUI, str3, linkedList2, i17));
                return;
            }
            if (type == 45) {
                if (i16 == 1) {
                    com.tencent.mm.pluginsdk.ui.tools.c7.c(sendAppMessageWrapperUI.f197668u, sendAppMessageWrapperUI.f197656f, wXMediaMessage2, linkedList2);
                    return;
                }
                if (i16 == 2) {
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    sendAppMessageWrapperUI.setResult(0);
                    sendAppMessageWrapperUI.finish();
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                }
            }
            if (type != 46 && type != 48) {
                if (type == 49) {
                    sendAppMessageWrapperUI.Q6(i16, obj, wXMediaMessage2, str3, i17, linkedList2);
                    return;
                }
                if (i16 == 1) {
                    com.tencent.mm.pluginsdk.ui.tools.c7.c(sendAppMessageWrapperUI.f197668u, sendAppMessageWrapperUI.f197656f, wXMediaMessage2, linkedList2);
                    return;
                }
                if (i16 == 2) {
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                } else {
                    if (i16 != 3) {
                        return;
                    }
                    if (!x8.C0(obj, "cb_msg_is_null") && !x8.C0(obj, "cb_key_user_list_is_empty")) {
                        sendAppMessageWrapperUI.finish();
                    }
                    sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
                    return;
                }
            }
        }
        if (i16 == 2 || i16 == 3) {
            sendAppMessageWrapperUI.S6(str3, linkedList2, i17);
            return;
        }
        if (i16 != 4) {
            if (i16 == 5) {
                sendAppMessageWrapperUI.setResult(-1);
                sendAppMessageWrapperUI.finish();
                com.tencent.mm.pluginsdk.model.app.d5.c(sendAppMessageWrapperUI, com.tencent.mm.pluginsdk.model.app.d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -1), true, false);
                return;
            }
            if (i16 == 6 && obj != null && (obj instanceof String) && (wXMediaMessage2.mediaObject instanceof WXMiniProgramObject)) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    String str4 = (String) it5.next();
                    boolean zEndsWith = str4.endsWith("chatroom");
                    WXMiniProgramObject wXMiniProgramObject2 = (WXMiniProgramObject) wXMediaMessage2.mediaObject;
                    String str5 = wXMiniProgramObject2.webpageUrl;
                    boolean z16 = x8.f182599a;
                    if (str5 == null) {
                        str5 = "";
                    }
                    String strA = eo.r0.a(str5);
                    String str6 = wXMediaMessage2.title;
                    if (str6 == null) {
                        str6 = "";
                    }
                    String strA2 = eo.r0.a(str6);
                    String str7 = wXMediaMessage2.description;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String strA3 = eo.r0.a(str7);
                    String str8 = wXMiniProgramObject2.path;
                    if (str8 == null) {
                        str8 = "";
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14127, sendAppMessageWrapperUI.f197656f.field_appId, wXMiniProgramObject2.userName, eo.r0.a(str8), strA2, strA3, "", strA, 0, Integer.valueOf(i19), 0, Integer.valueOf(zEndsWith ? 1 : 0), str4, Integer.valueOf(i19), obj, "");
                    wXMediaMessage2 = wXMediaMessage2;
                    sendAppMessageWrapperUI = sendAppMessageWrapperUI;
                    i19 = 1;
                }
                return;
            }
            return;
        }
        if (obj instanceof h21.b5) {
            int i26 = sendAppMessageWrapperUI.f197668u;
            com.tencent.mm.pluginsdk.model.app.m mVar3 = sendAppMessageWrapperUI.f197656f;
            h21.b5 b5Var2 = (h21.b5) obj;
            WXMediaMessage wXMediaMessage3 = wXMediaMessage2;
            WXMiniProgramObject wXMiniProgramObject3 = (WXMiniProgramObject) wXMediaMessage3.mediaObject;
            String str9 = rv.f32703b;
            Iterator it6 = linkedList2.iterator();
            while (it6.hasNext()) {
                String str10 = (String) it6.next();
                String str11 = mVar3.field_appId;
                String str12 = mVar3.field_appName;
                boolean zK = mVar3.k();
                int type2 = wXMediaMessage3.getType();
                boolean zE4 = com.tencent.mm.storage.d3.E4(str10);
                try {
                    String str13 = wXMiniProgramObject3.webpageUrl;
                    if (str13 == null) {
                        str13 = "";
                    }
                    strB = eo.r0.b(str13, str9);
                    it = it6;
                    try {
                        String str14 = wXMediaMessage3.title;
                        if (str14 == null) {
                            str14 = "";
                        }
                        strB2 = eo.r0.b(str14, str9);
                        mVar = mVar3;
                    } catch (UnsupportedEncodingException unused) {
                        b5Var = b5Var2;
                        mVar = mVar3;
                        wXMiniProgramObject = wXMiniProgramObject3;
                        str = str9;
                        wXMediaMessage = wXMediaMessage3;
                        c16 = 6;
                        c17 = 4;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                        it6 = it;
                        b5Var2 = b5Var;
                        mVar3 = mVar;
                        wXMediaMessage3 = wXMediaMessage;
                        str9 = str;
                        wXMiniProgramObject3 = wXMiniProgramObject;
                    }
                } catch (UnsupportedEncodingException unused2) {
                    b5Var = b5Var2;
                    it = it6;
                }
                try {
                    String str15 = wXMediaMessage3.description;
                    if (str15 == null) {
                        str15 = "";
                    }
                    String strB3 = eo.r0.b(str15, str9);
                    wXMediaMessage = wXMediaMessage3;
                    try {
                        str2 = b5Var2.field_appId;
                        b5Var = b5Var2;
                    } catch (UnsupportedEncodingException unused3) {
                        b5Var = b5Var2;
                    }
                    try {
                        String str16 = wXMiniProgramObject3.path;
                        if (str16 == null) {
                            str16 = "";
                        }
                        String strB4 = eo.r0.b(str16, str9);
                        str = str9;
                        try {
                            int i27 = wXMiniProgramObject3.miniprogramType;
                            wXMiniProgramObject = wXMiniProgramObject3;
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareReport", i26 + "," + str11 + "," + str12 + "," + (zK ? 1 : 0) + "," + type2 + "," + (zE4 ? 1 : 0) + ",1," + str10 + "," + strB2 + "," + strB3 + "," + strB + "," + str2 + "," + strB4 + "," + i27, null);
                                g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                objArr = new Object[15];
                                objArr[0] = Integer.valueOf(i26);
                                objArr[1] = str11;
                                objArr[2] = str12;
                                objArr[3] = Integer.valueOf(zK ? 1 : 0);
                                numValueOf = Integer.valueOf(type2);
                                c17 = 4;
                            } catch (UnsupportedEncodingException unused4) {
                                c16 = 6;
                                c17 = 4;
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                                it6 = it;
                                b5Var2 = b5Var;
                                mVar3 = mVar;
                                wXMediaMessage3 = wXMediaMessage;
                                str9 = str;
                                wXMiniProgramObject3 = wXMiniProgramObject;
                            }
                            try {
                                objArr[4] = numValueOf;
                                try {
                                    objArr[5] = Integer.valueOf(zE4 ? 1 : 0);
                                    c16 = 6;
                                    try {
                                        objArr[6] = 1;
                                        objArr[7] = str10;
                                    } catch (UnsupportedEncodingException unused5) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                                        it6 = it;
                                        b5Var2 = b5Var;
                                        mVar3 = mVar;
                                        wXMediaMessage3 = wXMediaMessage;
                                        str9 = str;
                                        wXMiniProgramObject3 = wXMiniProgramObject;
                                    }
                                    try {
                                        objArr[8] = strB2;
                                        objArr[9] = strB3;
                                        objArr[10] = strB;
                                        objArr[11] = str2;
                                        objArr[12] = strB4;
                                        objArr[13] = Integer.valueOf(i27);
                                        objArr[14] = "";
                                        g0Var.c(16492, objArr);
                                    } catch (UnsupportedEncodingException unused6) {
                                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                                        it6 = it;
                                        b5Var2 = b5Var;
                                        mVar3 = mVar;
                                        wXMediaMessage3 = wXMediaMessage;
                                        str9 = str;
                                        wXMiniProgramObject3 = wXMiniProgramObject;
                                    }
                                } catch (UnsupportedEncodingException unused7) {
                                    c16 = 6;
                                }
                            } catch (UnsupportedEncodingException unused8) {
                                c16 = 6;
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                                it6 = it;
                                b5Var2 = b5Var;
                                mVar3 = mVar;
                                wXMediaMessage3 = wXMediaMessage;
                                str9 = str;
                                wXMiniProgramObject3 = wXMiniProgramObject;
                            }
                        } catch (UnsupportedEncodingException unused9) {
                            wXMiniProgramObject = wXMiniProgramObject3;
                        }
                    } catch (UnsupportedEncodingException unused10) {
                        wXMiniProgramObject = wXMiniProgramObject3;
                        str = str9;
                        c16 = 6;
                        c17 = 4;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                        it6 = it;
                        b5Var2 = b5Var;
                        mVar3 = mVar;
                        wXMediaMessage3 = wXMediaMessage;
                        str9 = str;
                        wXMiniProgramObject3 = wXMiniProgramObject;
                    }
                } catch (UnsupportedEncodingException unused11) {
                    b5Var = b5Var2;
                    wXMiniProgramObject = wXMiniProgramObject3;
                    str = str9;
                    wXMediaMessage = wXMediaMessage3;
                    c16 = 6;
                    c17 = 4;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareReport", "URLEncoder.encode Error", null);
                    it6 = it;
                    b5Var2 = b5Var;
                    mVar3 = mVar;
                    wXMediaMessage3 = wXMediaMessage;
                    str9 = str;
                    wXMiniProgramObject3 = wXMiniProgramObject;
                }
                it6 = it;
                b5Var2 = b5Var;
                mVar3 = mVar;
                wXMediaMessage3 = wXMediaMessage;
                str9 = str;
                wXMiniProgramObject3 = wXMiniProgramObject;
            }
        }
    }
}
