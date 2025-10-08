package ki0;

import android.graphics.Point;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ri0.o1;
import ri0.u1;

/* loaded from: classes3.dex */
public class c0 {

    /* renamed from: a */
    public final a0 f289582a;

    /* renamed from: b */
    public final TRTCCloud f289583b;

    /* renamed from: c */
    public final boolean f289584c;

    /* renamed from: e */
    public String f289586e;

    /* renamed from: f */
    public String f289587f;

    /* renamed from: g */
    public String f289588g;

    /* renamed from: h */
    public String f289589h;

    /* renamed from: i */
    public String f289590i;

    /* renamed from: m */
    public final int f289594m;

    /* renamed from: n */
    public final i f289595n;

    /* renamed from: o */
    public final vh0.p f289596o;

    /* renamed from: k */
    public int f289592k = 1258344707;

    /* renamed from: l */
    public int f289593l = 58415;

    /* renamed from: p */
    public vh0.i f289597p = null;

    /* renamed from: q */
    public String f289598q = null;

    /* renamed from: r */
    public int f289599r = 1;

    /* renamed from: s */
    public final HashMap f289600s = new HashMap();

    /* renamed from: t */
    public JSONObject f289601t = null;

    /* renamed from: u */
    public JSONArray f289602u = null;

    /* renamed from: v */
    public TRTCCloudListener f289603v = null;

    /* renamed from: w */
    public q f289604w = null;

    /* renamed from: x */
    public int f289605x = 0;

    /* renamed from: y */
    public int f289606y = 0;

    /* renamed from: z */
    public int f289607z = 0;

    /* renamed from: d */
    public final ArrayList f289585d = new ArrayList();

    /* renamed from: j */
    public final HashMap f289591j = new HashMap();

    public c0(TRTCCloud tRTCCloud, a0 a0Var, boolean z16, int i16, vh0.p pVar) {
        this.f289594m = 0;
        this.f289595n = null;
        this.f289596o = null;
        this.f289583b = tRTCCloud;
        this.f289582a = a0Var;
        this.f289584c = z16;
        this.f289594m = i16;
        this.f289596o = pVar;
        this.f289595n = new i(i16, this);
    }

    public int a(boolean z16, TRTCCloudDef.TRTCMixUser tRTCMixUser, int i16) {
        if (tRTCMixUser == null) {
            return i16;
        }
        qh0.g gVar = qh0.g.f336979a;
        boolean zE = gVar.e();
        boolean zD = gVar.d(tRTCMixUser.userId);
        m2.j("TRTCRemoteUserManager", "appendUserAudioMode isAnchor = " + z16 + " isAudioMode = " + zD + " userId= " + tRTCMixUser.userId + " isEnableSwitchVideoAudio = " + zE + " mixUser.pureAudio= " + tRTCMixUser.pureAudio, null);
        if (zE && !z16) {
            zD = tRTCMixUser.pureAudio;
        }
        if (zD) {
            Pattern pattern = ah0.v.f3296a;
            return i16 | 2;
        }
        Pattern pattern2 = ah0.v.f3296a;
        return i16 & (-3);
    }

    public final String b(int i16, int i17) {
        return String.valueOf(i16 / i17);
    }

    public void c(List list, TRTCCloudDef.TRTCMixUser tRTCMixUser, TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig, String str, Point point, int i16, int i17) {
        c0 c0Var = this;
        int size = list.size();
        int i18 = point.x;
        int i19 = point.y;
        tRTCMixUser.f202310x = i18;
        tRTCMixUser.f202311y = i19;
        m2.j("TRTCRemoteUserManager", "configRoomPkParams: userConfigList.size:%d, roomId:%s, originX:%d, originY:%d, videoWidth:%d, videoHeight:%d", Integer.valueOf(size), str, Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i16), Integer.valueOf(i17));
        if (size != 0) {
            String str2 = ", userStream: ";
            if (size == 1) {
                String str3 = ", userStream: ";
                int i26 = i16 / 2;
                tRTCMixUser.width = i26;
                int i27 = i17 / 4;
                tRTCMixUser.height = i27;
                Iterator it = list.iterator();
                int i28 = 0;
                while (it.hasNext()) {
                    t tVar = (t) it.next();
                    TRTCCloudDef.TRTCMixUser tRTCMixUser2 = new TRTCCloudDef.TRTCMixUser();
                    tRTCMixUser2.roomId = str;
                    Iterator it5 = it;
                    String str4 = tVar.f289670d;
                    tRTCMixUser2.userId = str4;
                    tRTCMixUser2.streamType = tVar.f289671e;
                    i28++;
                    tRTCMixUser2.zOrder = i28;
                    tRTCMixUser2.pureAudio = true;
                    tRTCMixUser2.width = i26;
                    tRTCMixUser2.height = i27;
                    tRTCMixUser2.f202310x = i18;
                    tRTCMixUser2.f202311y = tRTCMixUser.height + i19;
                    b0 b0VarF = c0Var.f(str4, 0);
                    if (b0VarF != null) {
                        tRTCMixUser2.pureAudio = b0VarF.f289581c;
                    }
                    StringBuilder sb6 = new StringBuilder("updateCloudMixtureParams userId ");
                    sb6.append(tRTCMixUser2.userId);
                    sb6.append(", pureAudioMode: ");
                    sb6.append(tRTCMixUser2.pureAudio);
                    String str5 = str3;
                    sb6.append(str5);
                    sb6.append(b0VarF);
                    m2.j("TRTCRemoteUserManager", sb6.toString(), null);
                    str3 = str5;
                    m2.j("TRTCRemoteUserManager", "configRoomPkParams: add mixUser, userId:%s, x:%d, y:%d, width:%d, height:%d", tRTCMixUser2.userId, Integer.valueOf(tRTCMixUser2.f202310x), Integer.valueOf(tRTCMixUser2.f202311y), Integer.valueOf(tRTCMixUser2.width), Integer.valueOf(tRTCMixUser2.height));
                    tRTCTranscodingConfig.mixUsers.add(tRTCMixUser2);
                    c0Var = this;
                    it = it5;
                    i26 = i26;
                    i27 = i27;
                }
            } else if (size == 2) {
                tRTCMixUser.width = i16 / 2;
                int i29 = i17 / 4;
                tRTCMixUser.height = i29;
                Iterator it6 = list.iterator();
                int i36 = 0;
                while (it6.hasNext()) {
                    t tVar2 = (t) it6.next();
                    TRTCCloudDef.TRTCMixUser tRTCMixUser3 = new TRTCCloudDef.TRTCMixUser();
                    tRTCMixUser3.roomId = str;
                    String str6 = tVar2.f289670d;
                    tRTCMixUser3.userId = str6;
                    tRTCMixUser3.streamType = tVar2.f289671e;
                    int i37 = i36 + 1;
                    tRTCMixUser3.zOrder = i37;
                    tRTCMixUser3.pureAudio = true;
                    int i38 = i16 / 4;
                    tRTCMixUser3.width = i38;
                    tRTCMixUser3.height = i29;
                    tRTCMixUser3.f202310x = i18 + (i36 * i38);
                    tRTCMixUser3.f202311y = tRTCMixUser.height + i19;
                    b0 b0VarF2 = c0Var.f(str6, 0);
                    if (b0VarF2 != null) {
                        tRTCMixUser3.pureAudio = b0VarF2.f289581c;
                    }
                    m2.j("TRTCRemoteUserManager", "updateCloudMixtureParams userId " + tRTCMixUser3.userId + ", pureAudioMode: " + tRTCMixUser3.pureAudio + str2 + b0VarF2, null);
                    m2.j("TRTCRemoteUserManager", "configRoomPkParams: add mixUser, userId:%s, x:%d, y:%d, width:%d, height:%d", tRTCMixUser3.userId, Integer.valueOf(tRTCMixUser3.f202310x), Integer.valueOf(tRTCMixUser3.f202311y), Integer.valueOf(tRTCMixUser3.width), Integer.valueOf(tRTCMixUser3.height));
                    tRTCTranscodingConfig.mixUsers.add(tRTCMixUser3);
                    i29 = i29;
                    it6 = it6;
                    str2 = str2;
                    i36 = i37;
                }
            }
        } else {
            tRTCMixUser.width = i16 / 2;
            tRTCMixUser.height = i17 / 2;
        }
        m2.j("TRTCRemoteUserManager", "configRoomPkParams: anchor userId " + tRTCMixUser.userId + ", pureAudioMode: " + tRTCMixUser.pureAudio + ", width: " + tRTCMixUser.width + ", height: " + tRTCMixUser.height, null);
    }

    public t d(List list, String str) {
        for (int i16 = 0; i16 < list.size(); i16++) {
            t tVar = (t) list.get(i16);
            if (str != null && str.equals(tVar.f289670d)) {
                return tVar;
            }
        }
        return null;
    }

    public u1 e(String str) {
        HashMap map = this.f289591j;
        if (map == null || x8.K0(str) || !map.containsKey(str)) {
            return null;
        }
        return (u1) map.get(str);
    }

    public b0 f(String str, int i16) {
        String str2;
        Iterator it = this.f289585d.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (b0Var != null && (str2 = b0Var.f289579a) != null && str2.equals(str) && b0Var.f289580b == i16) {
                return b0Var;
            }
        }
        return null;
    }

    public final boolean g(String str, int i16) {
        String str2;
        Iterator it = this.f289585d.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (b0Var != null && (str2 = b0Var.f289579a) != null && str2.equals(str) && b0Var.f289580b == i16) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        qh0.g gVar = qh0.g.f336979a;
        return gVar.i() || gVar.f() || gVar.m();
    }

    public JSONObject i(TRTCCloudDef.TRTCTranscodingConfig tRTCTranscodingConfig, boolean z16) throws JSONException {
        JSONObject jSONObject;
        int iA;
        int i16;
        int i17;
        String str = "TRTCRemoteUserManager";
        JSONObject jSONObject2 = null;
        if (tRTCTranscodingConfig == null) {
            m2.j("TRTCRemoteUserManager", "prepareAnchorInfoLinkMicJson return nil, config == null", null);
            return null;
        }
        ArrayList<TRTCCloudDef.TRTCMixUser> arrayList = tRTCTranscodingConfig.mixUsers;
        if (arrayList == null) {
            m2.j("TRTCRemoteUserManager", "prepareAnchorInfoLinkMicJson return nil, mixUserList == null", null);
            return null;
        }
        if (arrayList.size() <= 1) {
            m2.j("TRTCRemoteUserManager", "prepareAnchorInfoLinkMicJson return nil, mixUserList.size: " + arrayList.size(), null);
            return null;
        }
        m2.j("TRTCRemoteUserManager", "prepareAnchorInfoLinkMicJson isFromMicForce: + " + z16 + " mixUserList.size: " + arrayList.size(), null);
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<TRTCCloudDef.TRTCMixUser> it = arrayList.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                TRTCCloudDef.TRTCMixUser next = it.next();
                Iterator<TRTCCloudDef.TRTCMixUser> it5 = it;
                if (i18 == 0) {
                    JSONArray jSONArray2 = jSONArray;
                    try {
                        jSONObject3.putOpt("x", b(next.f202310x, tRTCTranscodingConfig.videoWidth));
                        jSONObject3.putOpt("y", b(next.f202311y, tRTCTranscodingConfig.videoHeight));
                        jSONObject3.putOpt("w", b(next.width, tRTCTranscodingConfig.videoWidth));
                        jSONObject3.putOpt("h", b(next.height, tRTCTranscodingConfig.videoHeight));
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                    try {
                        m2.j(str, "prepareAnchorInfoLinkMicJson: add userInfo, index: " + i18 + ", info:" + jSONObject3, null);
                        jSONObject3.putOpt("m", Integer.valueOf(z16 ? 1 : 0));
                        if (z16) {
                            String str2 = this.f289598q;
                            jSONObject3.putOpt("f", Integer.valueOf((str2 == null || !str2.equals(next.userId)) ? 2 : 1));
                            jSONObject3.putOpt("z", Integer.valueOf(next.zOrder));
                        }
                        jSONObject3.putOpt("a", b(tRTCTranscodingConfig.videoWidth, tRTCTranscodingConfig.videoHeight));
                        jSONObject3.putOpt("i", Integer.valueOf(next.zOrder + 1));
                        i18++;
                        it = it5;
                        jSONArray = jSONArray2;
                        jSONObject2 = null;
                    } catch (JSONException unused2) {
                        jSONObject = null;
                        return jSONObject;
                    }
                } else {
                    JSONArray jSONArray3 = jSONArray;
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONObject3;
                    String str3 = str;
                    jSONObject4.putOpt(DownloadInfo.UID, next.userId);
                    jSONObject4.putOpt("x", b(next.f202310x, tRTCTranscodingConfig.videoWidth));
                    jSONObject4.putOpt("y", b(next.f202311y, tRTCTranscodingConfig.videoHeight));
                    jSONObject4.putOpt("w", b(next.width, tRTCTranscodingConfig.videoWidth));
                    jSONObject4.putOpt("h", b(next.height, tRTCTranscodingConfig.videoHeight));
                    if (z16) {
                        String str4 = this.f289598q;
                        jSONObject4.putOpt("f", Integer.valueOf((str4 == null || !str4.equals(next.userId)) ? 2 : 1));
                        jSONObject4.putOpt("z", Integer.valueOf(next.zOrder));
                    }
                    qh0.g gVar = qh0.g.f336979a;
                    if (gVar.k()) {
                        jSONObject4.putOpt("mt", Long.valueOf(gVar.c(next.userId)));
                    }
                    jSONObject4.putOpt("i", Integer.valueOf(next.zOrder + 1));
                    t tVarD = v.f289678a.d(next.userId);
                    if (tVarD != null) {
                        if (tVarD.f289674h <= this.f289594m) {
                            Pattern pattern = ah0.v.f3296a;
                            i17 = 1;
                        } else {
                            Pattern pattern2 = ah0.v.f3296a;
                            i17 = 0;
                        }
                        iA = tVarD.f289676m ? i17 | 4 : i17 & (-5);
                    } else {
                        iA = 0;
                    }
                    if (tVarD != null) {
                        iA = a(tVarD.f289676m, next, iA);
                    }
                    String str5 = next.userId;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (gVar.o(str5)) {
                        Pattern pattern3 = ah0.v.f3296a;
                        i16 = iA | 16;
                    } else {
                        Pattern pattern4 = ah0.v.f3296a;
                        i16 = iA & (-17);
                    }
                    int i19 = next.roomId != null ? i16 | 8 : i16 & (-9);
                    jSONObject4.putOpt("us", Integer.valueOf(gVar.o(next.userId) ? i19 | 16 : i19 & (-17)));
                    jSONArray3.put(jSONObject4);
                    jSONObject = null;
                    try {
                        m2.j(str3, "prepareAnchorInfoLinkMicJson: add userInfo, index: " + i18 + ", userInfo:" + jSONObject4, null);
                        i18++;
                        jSONArray = jSONArray3;
                        str = str3;
                        jSONObject2 = null;
                        jSONObject3 = jSONObject5;
                        it = it5;
                    } catch (JSONException unused3) {
                        return jSONObject;
                    }
                }
            }
            jSONObject = jSONObject2;
            JSONObject jSONObject6 = jSONObject3;
            jSONObject6.putOpt("list", jSONArray);
            return jSONObject6;
        } catch (JSONException unused4) {
            jSONObject = jSONObject2;
        }
    }

    public void j(String str, int i16, TXCloudVideoView tXCloudVideoView) {
        qh0.g gVar = qh0.g.f336979a;
        if (gVar.a(str)) {
            k(str);
            return;
        }
        b0 b0Var = new b0();
        b0Var.f289579a = str;
        b0Var.f289580b = i16;
        b0Var.f289581c = false;
        w wVar = v.f289678a;
        t tVarD = wVar.d(str);
        if (tVarD == null) {
            t tVar = new t(str, i16);
            tVar.f289672f = true;
            wVar.a(tVar);
        } else {
            tVarD.f289672f = true;
        }
        TRTCCloud tRTCCloud = this.f289583b;
        if (i16 == 2 || !this.f289584c) {
            if (tXCloudVideoView != null) {
                tRTCCloud.setDebugViewMargin(str, new TRTCCloud.TRTCViewMargin(0.0f, 0.0f, 0.1f, 0.0f));
                if (i16 == 0) {
                    tRTCCloud.setRemoteViewFillMode(str, 1);
                    tRTCCloud.startRemoteView(str, tXCloudVideoView);
                } else if (i16 == 2) {
                    tRTCCloud.setRemoteSubStreamViewFillMode(str, 1);
                    tRTCCloud.startRemoteSubStreamView(str, tXCloudVideoView);
                }
            }
        } else if (tXCloudVideoView == null) {
            m2.e("TRTCRemoteUserManager", "startCustomRender renderView = null", null);
        } else {
            m2.j("TRTCRemoteUserManager", "startCustomRender userId: " + str, null);
            if (!h() || !gVar.q()) {
                u1 u1VarE = e(str);
                if (u1VarE == null) {
                    u1VarE = new u1(str, 0);
                }
                vh0.p pVar = this.f289596o;
                if ((pVar != null && pVar.f381735i) && !x8.K0(str) && str.equals(this.f289589h)) {
                    u1VarE.e(5);
                } else {
                    u1VarE.e(2);
                }
                TextureView textureView = new TextureView(tXCloudVideoView.getContext());
                textureView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                tXCloudVideoView.addVideoView(textureView);
                textureView.setSurfaceTextureListener(new y(this, u1VarE));
                if (gVar.n()) {
                    tRTCCloud.setRemoteVideoRenderListener(str, 2, 3, u1VarE);
                } else {
                    tRTCCloud.setRemoteVideoRenderListener(str, 1, 2, u1VarE);
                }
                this.f289591j.put(str, u1VarE);
                textureView.invalidate();
            }
            tRTCCloud.startRemoteView(str, null);
        }
        if (g(str, 0)) {
            return;
        }
        ArrayList arrayList = this.f289585d;
        arrayList.add(b0Var);
        m2.j("TRTCRemoteUserManager", "remoteUserVideoAvailable " + b0Var.f289579a + ", stream 0, size " + arrayList.size(), null);
    }

    public boolean k(String str) {
        v.f289678a.h(str);
        m(str);
        boolean zEquals = str.equals(this.f289587f);
        TRTCCloud tRTCCloud = this.f289583b;
        if (!zEquals) {
            tRTCCloud.stopRemoteView(str);
        }
        if (!qh0.g.f336979a.n()) {
            tRTCCloud.stopRemoteSubStreamView(str);
        }
        gi0.c cVar = gi0.b.f247236a;
        if (cVar.f247240d == null) {
            cVar.f247240d = new ii0.k();
        }
        ii0.k kVar = cVar.f247240d;
        if (!str.equals(kVar.f270167d)) {
            return false;
        }
        kVar.f270167d = "";
        return true;
    }

    public final void l(String str, int i16) {
        ArrayList arrayList = this.f289585d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            String str2 = b0Var.f289579a;
            if (str2 != null && str2.equals(str) && b0Var.f289580b == i16) {
                it.remove();
                m2.j("TRTCRemoteUserManager", "removeVideoStream " + str + ", stream " + i16 + ", size " + arrayList.size(), null);
                return;
            }
        }
    }

    public final void m(String str) {
        m2.j("TRTCRemoteUserManager", "stopCustomRender userId: " + str, null);
        u1 u1Var = (u1) this.f289591j.remove(str);
        if (u1Var != null) {
            u1Var.c(new o1(u1Var));
        }
        boolean zQ = qh0.g.f336979a.q();
        TRTCCloud tRTCCloud = this.f289583b;
        if (!zQ) {
            tRTCCloud.stopRemoteSubStreamView(str);
        } else {
            if (str.equals(this.f289587f)) {
                return;
            }
            tRTCCloud.stopRemoteView(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x0124 A[PHI: r3 r20
  0x0124: PHI (r3v34 int) = (r3v33 int), (r3v40 int) binds: [B:221:0x0122, B:207:0x00e2] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r20v4 int) = (r20v2 int), (r20v7 int) binds: [B:221:0x0122, B:207:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x012b A[PHI: r3 r20
  0x012b: PHI (r3v35 int) = (r3v33 int), (r3v40 int) binds: [B:221:0x0122, B:207:0x00e2] A[DONT_GENERATE, DONT_INLINE]
  0x012b: PHI (r20v6 int) = (r20v2 int), (r20v7 int) binds: [B:221:0x0122, B:207:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() {
        /*
            Method dump skipped, instructions count: 769
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.c0.n():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:556:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0241 A[PHI: r20
  0x0241: PHI (r20v3 int) = (r20v2 int), (r20v5 int) binds: [B:675:0x023f, B:669:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x0246 A[PHI: r20
  0x0246: PHI (r20v4 int) = (r20v2 int), (r20v5 int) binds: [B:675:0x023f, B:669:0x0229] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0259 A[PHI: r8 r12
  0x0259: PHI (r8v56 int) = (r8v55 int), (r8v58 int) binds: [B:680:0x0257, B:672:0x0236] A[DONT_GENERATE, DONT_INLINE]
  0x0259: PHI (r12v16 int) = (r12v15 int), (r12v20 int) binds: [B:680:0x0257, B:672:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:682:0x025c A[PHI: r8 r12
  0x025c: PHI (r8v57 int) = (r8v55 int), (r8v58 int) binds: [B:680:0x0257, B:672:0x0236] A[DONT_GENERATE, DONT_INLINE]
  0x025c: PHI (r12v17 int) = (r12v15 int), (r12v20 int) binds: [B:680:0x0257, B:672:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:688:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x09d3  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:907:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x0a3c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:913:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:916:0x0a53 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x0a9f  */
    /* JADX WARN: Removed duplicated region for block: B:936:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:939:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x0afe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(boolean r35) {
        /*
            Method dump skipped, instructions count: 2831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.c0.o(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:385:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x08ae A[PHI: r2
  0x08ae: PHI (r2v11 int) = (r2v10 int), (r2v18 int) binds: [B:534:0x08a2, B:536:0x08ab] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject p(int r29, int r30, com.tencent.trtc.TRTCCloudDef.TRTCTranscodingConfig r31, com.tencent.trtc.TRTCCloudDef.TRTCMixUser r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.c0.p(int, int, com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig, com.tencent.trtc.TRTCCloudDef$TRTCMixUser):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0025  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.tencent.trtc.TRTCCloudListener, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(com.tencent.trtc.TRTCCloudDef.TRTCTranscodingConfig r17) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ki0.c0.q(com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig):void");
    }
}
