package com.tencent.mm.ui.chatting;

import android.net.Uri;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class nb {

    /* renamed from: a */
    public static final nb f189799a = new nb();

    public final boolean a(String url, NetworkDeviceInfo networkDeviceInfo) throws JSONException {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(networkDeviceInfo, "networkDeviceInfo");
        String str = networkDeviceInfo.f62747h;
        String str2 = networkDeviceInfo.f62748i;
        String host = Uri.parse(url).getHost();
        if (str2 == null) {
            return false;
        }
        if (!(str2.length() > 0) || str == null || !wk5.n0.y(str, "wxmsg_url", false)) {
            return false;
        }
        try {
            JSONArray jSONArray = new JSONObject(str2).getJSONArray("wxmsg_url");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String string = jSONArray.getString(i16);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                if (kotlin.jvm.internal.o.b(string, host)) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SendDataToDeviceLogic", e16, str2, new Object[0]);
            return false;
        }
    }

    public final boolean b(int i16, com.tencent.mm.storage.i8 i8Var, String str, NetworkDeviceInfo networkDeviceInfo) {
        String strJ;
        int type;
        boolean zN2;
        kotlin.jvm.internal.o.g(networkDeviceInfo, "networkDeviceInfo");
        String str2 = networkDeviceInfo.f62747h;
        if (i8Var != null && i8Var.getMsgId() != 0) {
            zN2 = i8Var.n2();
            type = i8Var.getType();
            strJ = i8Var.j();
        } else {
            if (str == null) {
                return false;
            }
            strJ = str;
            type = i16;
            zN2 = false;
        }
        if (zN2) {
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendDataToDeviceLogic", "get content is null", null);
                return false;
            }
            int i17 = qVarU.f347435i;
            if (i17 == 3 || i17 == 76 || i17 == 92) {
                if (!networkDeviceInfo.f62751o) {
                    kotlin.jvm.internal.o.d(str2);
                    if (!wk5.n0.y(str2, "wxmsg_music", false)) {
                        return false;
                    }
                } else if (!networkDeviceInfo.a(1)) {
                    return false;
                }
            } else {
                if (i17 == 4) {
                    boolean z16 = networkDeviceInfo.f62751o;
                    return false;
                }
                if (i17 == 6) {
                    if (!networkDeviceInfo.f62751o) {
                        kotlin.jvm.internal.o.d(str2);
                        if (!wk5.n0.y(str2, "wxmsg_file", false)) {
                            return false;
                        }
                    } else if (!networkDeviceInfo.a(4)) {
                        return false;
                    }
                } else if (i17 == 5) {
                    if (!networkDeviceInfo.f62751o) {
                        String url = qVarU.f347439j;
                        kotlin.jvm.internal.o.f(url, "url");
                        return a(url, networkDeviceInfo);
                    }
                    if (!networkDeviceInfo.a(5)) {
                        return false;
                    }
                } else {
                    if (i17 != 2 || networkDeviceInfo.f62751o) {
                        return false;
                    }
                    kotlin.jvm.internal.o.d(str2);
                    if (!wk5.n0.y(str2, "wxmsg_image", false)) {
                        return false;
                    }
                }
            }
        } else if (type == 3) {
            if (!networkDeviceInfo.f62751o) {
                kotlin.jvm.internal.o.d(str2);
                if (!wk5.n0.y(str2, "wxmsg_image", false)) {
                    return false;
                }
            } else if (!networkDeviceInfo.a(3)) {
                return false;
            }
        } else if (type == 48) {
            if (!networkDeviceInfo.f62751o) {
                kotlin.jvm.internal.o.d(str2);
                if (!wk5.n0.y(str2, "wxmsg_poi", false)) {
                    return false;
                }
            } else if (!networkDeviceInfo.a(2)) {
                return false;
            }
        } else if (type == 43) {
            if (!networkDeviceInfo.f62751o || !networkDeviceInfo.a(6)) {
                return false;
            }
        } else {
            if (type != 62 || networkDeviceInfo.f62751o) {
                return false;
            }
            kotlin.jvm.internal.o.d(str2);
            if (!wk5.n0.y(str2, "wxmsg_video", false)) {
                return false;
            }
        }
        return true;
    }
}
