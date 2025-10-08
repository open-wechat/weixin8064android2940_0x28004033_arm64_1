package ki0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.trtc.TRTCCloudDef;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.g0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f289623a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f289624b;

    /* renamed from: c, reason: collision with root package name */
    public String f289625c;

    /* renamed from: d, reason: collision with root package name */
    public String f289626d;

    public i(int i16, c0 trtcManager) {
        kotlin.jvm.internal.o.g(trtcManager, "trtcManager");
        this.f289623a = i16;
        this.f289624b = trtcManager;
    }

    public final void a(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            int i16 = tVar.f289677n;
            if (i16 <= 0 || i16 > 5 || i16 == 1 || i16 == 2) {
                arrayList.add(tVar);
            } else if (map.containsKey(Integer.valueOf(i16))) {
                arrayList.add(tVar);
            } else {
                map.put(Integer.valueOf(tVar.f289677n), tVar);
            }
        }
        Iterator it5 = list2.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            int iIntValue = ((Number) it5.next()).intValue();
            if (!map.containsKey(Integer.valueOf(iIntValue))) {
                int i18 = i17 + 1;
                t tVar2 = (t) n0.Y(arrayList, i17);
                if (tVar2 != null) {
                    tVar2.f289677n = iIntValue;
                }
                i17 = i18;
            }
        }
        if (list.size() > 1) {
            g0.t(list, new b());
        }
        m2.j("FinderLiveMicCloudMixture", "adjustCrossRoomPkUserListPos after: " + list, null);
    }

    public final void b() {
        w wVar = v.f289678a;
        ArrayList<t> arrayList = wVar.f289679a;
        if (arrayList == null) {
            m2.j("FinderLiveMicCloudMixture", "micFocusGrabModeFillConfig remoteUserConfigList = null", null);
            return;
        }
        if (arrayList.size() > 1) {
            g0.t(arrayList, new c());
        }
        m2.j("FinderLiveMicCloudMixture", "adjustRemoteUserListPosValid before: " + arrayList, null);
        int i16 = wVar.f289680b;
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        for (t tVar : arrayList) {
            int i17 = tVar.f289677n;
            if (i17 <= 0 || i17 > 9 || i17 == i16) {
                arrayList2.add(tVar);
            } else if (map.containsKey(Integer.valueOf(i17))) {
                arrayList2.add(tVar);
            } else {
                map.put(Integer.valueOf(tVar.f289677n), tVar);
            }
        }
        int i18 = 0;
        for (int i19 = 1; i19 < 10; i19++) {
            if (!map.containsKey(Integer.valueOf(i19)) && i19 != i16) {
                int i26 = i18 + 1;
                t tVar2 = (t) n0.Y(arrayList2, i18);
                if (tVar2 != null) {
                    tVar2.f289677n = i19;
                }
                i18 = i26;
            }
        }
        if (arrayList.size() > 1) {
            g0.t(arrayList, new d());
        }
        m2.j("FinderLiveMicCloudMixture", "adjustRemoteUserListPosValid after: " + arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONObject c(java.lang.String r20, int r21, int r22, com.tencent.trtc.TRTCCloudDef.TRTCTranscodingConfig r23, com.tencent.trtc.TRTCCloudDef.TRTCMixUser r24) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.i.c(java.lang.String, int, int, com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig, com.tencent.trtc.TRTCCloudDef$TRTCMixUser):org.json.JSONObject");
    }

    public final String d(int i16, int i17) {
        return String.valueOf(i16 / i17);
    }

    public final void e(TRTCCloudDef.TRTCTranscodingConfig config, List otherRoomAnchorUserList) {
        Object next;
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(otherRoomAnchorUserList, "otherRoomAnchorUserList");
        ArrayList<TRTCCloudDef.TRTCMixUser> mixUsers = config.mixUsers;
        kotlin.jvm.internal.o.f(mixUsers, "mixUsers");
        for (TRTCCloudDef.TRTCMixUser tRTCMixUser : mixUsers) {
            Iterator it = otherRoomAnchorUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((t) next).f289670d, tRTCMixUser.userId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null) {
                qh0.g gVar = qh0.g.f336979a;
                String userId = tRTCMixUser.userId;
                kotlin.jvm.internal.o.f(userId, "userId");
                if (gVar.d(userId)) {
                    tRTCMixUser.f202310x = 0;
                    tRTCMixUser.f202311y = 0;
                    tRTCMixUser.width = 0;
                    tRTCMixUser.height = 0;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(com.tencent.trtc.TRTCCloudDef.TRTCTranscodingConfig r9, java.util.List r10) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.i.f(com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig, java.util.List):void");
    }

    public final TRTCCloudDef.TRTCMixUser g(String selfRoomId, t userConfig) {
        kotlin.jvm.internal.o.g(selfRoomId, "selfRoomId");
        kotlin.jvm.internal.o.g(userConfig, "userConfig");
        TRTCCloudDef.TRTCMixUser tRTCMixUser = new TRTCCloudDef.TRTCMixUser();
        userConfig.f289675i = selfRoomId;
        tRTCMixUser.roomId = selfRoomId;
        String str = userConfig.f289670d;
        tRTCMixUser.userId = str;
        tRTCMixUser.streamType = userConfig.f289671e;
        tRTCMixUser.pureAudio = true;
        b0 b0VarF = this.f289624b.f(str, 0);
        if (b0VarF != null) {
            tRTCMixUser.pureAudio = b0VarF.f289581c;
        }
        return tRTCMixUser;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o h(java.util.List r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.i.h(java.util.List, java.lang.String):oh5.o");
    }

    public final int i() {
        switch (this.f289624b.f289599r) {
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            default:
                return 0;
        }
    }

    public final int j(String selfRoomId, TRTCCloudDef.TRTCMixUser mixUser) {
        int i16;
        kotlin.jvm.internal.o.g(selfRoomId, "selfRoomId");
        kotlin.jvm.internal.o.g(mixUser, "mixUser");
        t tVarD = v.f289678a.d(mixUser.userId);
        int i17 = 0;
        if (tVarD != null) {
            if (tVarD.f289674h <= this.f289623a) {
                Pattern pattern = ah0.v.f3296a;
                i17 = 1;
            } else {
                Pattern pattern2 = ah0.v.f3296a;
            }
            i17 = tVarD.f289676m ? i17 | 4 : i17 & (-5);
        }
        int iA = this.f289624b.a(tVarD.f289676m, mixUser, i17);
        String str = mixUser.roomId;
        if (str == null || kotlin.jvm.internal.o.b(str, selfRoomId)) {
            Pattern pattern3 = ah0.v.f3296a;
            i16 = iA & (-9);
        } else {
            Pattern pattern4 = ah0.v.f3296a;
            i16 = iA | 8;
        }
        qh0.g gVar = qh0.g.f336979a;
        String userId = mixUser.userId;
        kotlin.jvm.internal.o.f(userId, "userId");
        return gVar.o(userId) ? i16 | 16 : i16 & (-17);
    }

    public final JSONObject k(String selfRoomId, int i16, int i17, TRTCCloudDef.TRTCTranscodingConfig config, TRTCCloudDef.TRTCMixUser mixUser) {
        kotlin.jvm.internal.o.g(selfRoomId, "selfRoomId");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(mixUser, "mixUser");
        ArrayList arrayList = v.f289678a.f289679a;
        if (arrayList == null) {
            m2.j("FinderLiveMicCloudMixture", "micFocusGrabModeFillConfig remoteUserConfigList = null", null);
            return null;
        }
        int size = arrayList.size();
        b();
        m2.j("FinderLiveMicCloudMixture", "micGrabModeFillConfig videoHeight: " + i17 + " videoWidth: " + i16 + " size: " + size + " remoteUserConfigList: " + arrayList, null);
        config.videoWidth = i16;
        float f16 = (float) i16;
        int iB = fi5.d.b(f16 / 1.0866141f);
        config.videoHeight = iB;
        config.backgroundImage = "111318";
        LinkedList linkedList = new LinkedList();
        int i18 = 0;
        while (i18 < 9) {
            TRTCCloudDef.TRTCMixUser tRTCMixUser = new TRTCCloudDef.TRTCMixUser();
            int i19 = i18 + 1;
            tRTCMixUser.zOrder = i19;
            tRTCMixUser.f202310x = fi5.d.b((i18 % 3) * 0.33333334f * f16);
            float f17 = iB;
            tRTCMixUser.f202311y = fi5.d.b((i18 / 3) * 0.33333334f * f17);
            tRTCMixUser.width = fi5.d.b(f16 * 0.33333334f);
            tRTCMixUser.height = fi5.d.b(f17 * 0.33333334f);
            linkedList.add(tRTCMixUser);
            i18 = i19;
        }
        mixUser.f202310x = ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).f202310x;
        mixUser.f202311y = ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).f202311y;
        mixUser.width = ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).width;
        mixUser.height = ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).height;
        ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).userId = this.f289626d;
        ((TRTCCloudDef.TRTCMixUser) linkedList.get(0)).zOrder = 1;
        int i26 = 0;
        for (Object obj : arrayList) {
            int i27 = i26 + 1;
            if (i26 < 0) {
                ph5.c0.p();
                throw null;
            }
            t tVar = (t) obj;
            tVar.f289675i = selfRoomId;
            TRTCCloudDef.TRTCMixUser tRTCMixUser2 = (TRTCCloudDef.TRTCMixUser) n0.Y(linkedList, tVar.f289677n - 1);
            if (tRTCMixUser2 != null) {
                String str = tVar.f289670d;
                tRTCMixUser2.userId = str;
                tRTCMixUser2.streamType = tVar.f289671e;
                tRTCMixUser2.pureAudio = true;
                b0 b0VarF = this.f289624b.f(str, 0);
                if (b0VarF != null) {
                    tRTCMixUser2.pureAudio = b0VarF.f289581c;
                }
                config.mixUsers.add(tRTCMixUser2);
            }
            i26 = i27;
        }
        w wVar = v.f289678a;
        wVar.f289680b = 1;
        wVar.f289681c = size;
        return l(selfRoomId, config, linkedList);
    }

    public final JSONObject l(String selfRoomId, TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig, List micUsers) {
        int i16;
        kotlin.jvm.internal.o.g(selfRoomId, "selfRoomId");
        kotlin.jvm.internal.o.g(micUsers, "micUsers");
        if (tRTCTranscodingConfig == null) {
            m2.j("FinderLiveMicCloudMixture", "prepareAnchorInfoLinkMicJson return nil, config == null", null);
            return null;
        }
        if (micUsers.size() <= 1) {
            m2.j("FinderLiveMicCloudMixture", "prepareAnchorInfoLinkMicJson return nil, mixUserList.size: " + micUsers.size(), null);
            return null;
        }
        m2.j("FinderLiveMicCloudMixture", "prepareAnchorInfoLinkMicJson mixUserList.size: " + micUsers.size(), null);
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        try {
            Iterator it = micUsers.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                TRTCCloudDef.TRTCMixUser tRTCMixUser = (TRTCCloudDef.TRTCMixUser) it.next();
                if (kotlin.jvm.internal.o.b(tRTCMixUser.userId, this.f289626d)) {
                    jSONObject.putOpt("x", d(tRTCMixUser.f202310x, tRTCTranscodingConfig.videoWidth));
                    jSONObject.putOpt("y", d(tRTCMixUser.f202311y, tRTCTranscodingConfig.videoHeight));
                    jSONObject.putOpt("w", d(tRTCMixUser.width, tRTCTranscodingConfig.videoWidth));
                    jSONObject.putOpt("h", d(tRTCMixUser.height, tRTCTranscodingConfig.videoHeight));
                    jSONObject.putOpt("i", Integer.valueOf(tRTCMixUser.zOrder));
                    m2.j("FinderLiveMicCloudMixture", "prepareAnchorInfoLinkMicJson: add userInfo, zOrder: " + tRTCMixUser.zOrder + " index: " + i17 + ", info:" + jSONObject, null);
                    jSONObject.putOpt("m", Integer.valueOf(i()));
                    jSONObject.putOpt("a", d(tRTCTranscodingConfig.videoWidth, tRTCTranscodingConfig.videoHeight));
                    i17++;
                    it = it;
                } else {
                    Iterator it5 = it;
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = jSONObject;
                    try {
                        jSONObject2.putOpt("x", d(tRTCMixUser.f202310x, tRTCTranscodingConfig.videoWidth));
                        jSONObject2.putOpt("y", d(tRTCMixUser.f202311y, tRTCTranscodingConfig.videoHeight));
                        jSONObject2.putOpt("w", d(tRTCMixUser.width, tRTCTranscodingConfig.videoWidth));
                        jSONObject2.putOpt("h", d(tRTCMixUser.height, tRTCTranscodingConfig.videoHeight));
                        jSONObject2.putOpt("i", Integer.valueOf(tRTCMixUser.zOrder));
                        qh0.g gVar = qh0.g.f336979a;
                        if (gVar.k()) {
                            String userId = tRTCMixUser.userId;
                            kotlin.jvm.internal.o.f(userId, "userId");
                            jSONObject2.putOpt("mt", Long.valueOf(gVar.c(userId)));
                        }
                        String str = tRTCMixUser.userId;
                        if (str == null || str.length() == 0) {
                            String str2 = tRTCMixUser.roomId;
                            if (str2 == null || kotlin.jvm.internal.o.b(str2, selfRoomId)) {
                                Pattern pattern = ah0.v.f3296a;
                                i16 = 0;
                            } else {
                                Pattern pattern2 = ah0.v.f3296a;
                                i16 = 1;
                            }
                            jSONObject2.putOpt("st", Integer.valueOf(i16));
                            jSONArray2.put(jSONObject2);
                        } else {
                            jSONObject2.putOpt(DownloadInfo.UID, tRTCMixUser.userId);
                            jSONObject2.putOpt("us", Integer.valueOf(j(selfRoomId, tRTCMixUser)));
                            jSONArray.put(jSONObject2);
                        }
                        m2.j("FinderLiveMicCloudMixture", "prepareAnchorInfoLinkMicJson: add userInfo, index: " + i17 + ", userInfo:" + jSONObject2, null);
                        i17++;
                        it = it5;
                        jSONObject = jSONObject3;
                    } catch (JSONException unused) {
                        return jSONObject3;
                    }
                }
            }
            JSONObject jSONObject4 = jSONObject;
            try {
                jSONObject4.putOpt("gl", jSONArray2);
                jSONObject4.putOpt("list", jSONArray);
                return jSONObject4;
            } catch (JSONException unused2) {
                return jSONObject4;
            }
        } catch (JSONException unused3) {
            return jSONObject;
        }
    }
}
