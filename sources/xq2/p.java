package xq2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedContactChangeEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelavatar.r0;
import com.tencent.mm.plugin.finder.assist.a6;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.assist.v4;
import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.plugin.flutter.plugin.LVFinderPlugin$contactChangedListener$1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.pigeon.mega_video.MegaVideoContact;
import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import com.tencent.pigeon.mega_video.MegaVideoFinderApi;
import com.tencent.pigeon.mega_video.MegaVideoFinderCallback;
import com.tencent.pigeon.mega_video.MegaVideoShareScene;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import fk2.f3;
import fk2.n3;
import fk2.p5;
import fk2.s5;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.PluginRegistry;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jm2.g1;
import jm2.m1;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.y0;
import md2.j4;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;
import pp2.f5;
import q90.t4;
import r90.p4;
import rd5.t0;
import rg0.j1;
import sf2.c2;
import sf2.f1;
import sf2.r1;
import sf2.v0;
import tw4.g4;
import tw4.u7;
import wq4.al2;
import wq4.cd2;
import wq4.cy0;
import wq4.f14;
import wq4.jp1;
import wq4.mj;
import xq2.d;
import y42.t2;

/* loaded from: classes2.dex */
public final class p implements FlutterPlugin, MegaVideoFinderApi, PluginRegistry.ActivityResultListener, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public FinderObject f427034d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f427035e;

    /* renamed from: f, reason: collision with root package name */
    public Activity f427036f;

    /* renamed from: g, reason: collision with root package name */
    public MegaVideoFinderCallback f427037g;

    /* renamed from: h, reason: collision with root package name */
    public final LVFinderPlugin$contactChangedListener$1 f427038h;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.flutter.plugin.LVFinderPlugin$contactChangedListener$1] */
    public p() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f427038h = new IListener<FeedContactChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.flutter.plugin.LVFinderPlugin$contactChangedListener$1
            {
                this.__eventId = 797560056;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedContactChangeEvent event = (FeedContactChangeEvent) iEvent;
                o.g(event, "event");
                v.V(new d(this.f129098d, event));
                return false;
            }
        };
    }

    public static final void a(p pVar, r1 r1Var, int i16) {
        h42.p pVarS3;
        h42.p pVarS32;
        h42.p pVarS33;
        Activity activity = pVar.f427036f;
        if (activity == null) {
            m2.j("MicroMsg.LVFinderPlugin", "markReportStart context is null", null);
            pVar.f427034d = r1Var.getFeedObject().getFeedObject();
            pVar.f427035e = Integer.valueOf(i16);
            return;
        }
        m2.j("MicroMsg.LVFinderPlugin", "markReportStart", null);
        pVar.b(r1Var.getFeedObject(), i16);
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(activity);
        if (jzVarF != null && (pVarS33 = jzVarF.S3()) != null) {
            h42.r rVar = new h42.r(2);
            rVar.f258962e = r1Var;
            pVarS33.f258957d = r1Var;
            rVar.f258964g = pVarS33.f258955b;
            rVar.f258963f = r1Var.getItemId();
            pVarS33.f258955b = r1Var.getItemId();
            pVarS33.a(rVar);
        }
        g42.f fVar = new g42.f(4);
        fVar.f236022j = r1Var.getItemId();
        jz jzVarF2 = fzVar.f(activity);
        if (jzVarF2 != null && (pVarS32 = jzVarF2.S3()) != null) {
            pVarS32.a(fVar);
        }
        g42.f fVar2 = new g42.f(1);
        fVar2.f236022j = r1Var.getItemId();
        jz jzVarF3 = fzVar.f(activity);
        if (jzVarF3 == null || (pVarS3 = jzVarF3.S3()) == null) {
            return;
        }
        pVarS3.a(fVar2);
    }

    public final void b(FinderItem finderItem, int i16) {
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        cl2.k.f24702a.n(finderItem, new cl2.i(7017, 0L));
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((f3) mVarC).se(finderItem.getFeedObject(), i16, null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public long bulletCommentFontSize() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119034g4).getValue()).p()).intValue();
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public long bulletCommentPortraitNumberOfLines() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119049h4).getValue()).p()).intValue();
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public double bulletCommentShowDuration() {
        return 7.5d;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public double bulletCommentStrokeColorAlpha() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119019f4).getValue()).p()).intValue() == 1 ? 0.3d : 0.6d;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public double bulletCommentStrokeWidth() {
        return 9.0d;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean enableAirPlayVideo() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119106l2).getValue()).p()).intValue() != 0;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean enableShowBulletComment(MegaVideoFeedInfo feed, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        FinderItem finderItemA = sq2.i.a(feed);
        if (finderItemA != null) {
            return new r1(finderItemA).L1();
        }
        m2.s("MicroMsg.LVFinderPlugin", "enableShowBulletComment finderItem is null", null);
        return false;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean feedSetToSNSCoverSwitch() {
        return ((t4) ((p4) bv4.n0.c(p4.class))).aa();
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void followFinderAccout(MegaVideoFeedInfo feed, boolean z16, long j16) throws JSONException {
        int i16;
        int i17;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String string;
        String string2;
        cd2 cd2Var;
        String str;
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity activity = this.f427036f;
        if (activity != null) {
            r1 r1VarD = sq2.i.d(feed);
            if (r1VarD == null) {
                m2.s("MicroMsg.LVFinderPlugin", "shareFeed feed to finderItem is null", null);
                return;
            }
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).J3();
            s1 contact = r1VarD.getContact();
            if (contact != null) {
                String strO0 = contact.O0();
                if (z16) {
                    String strGe = ((f3) bv4.n0.c(f3.class)).ge(activity, r1VarD.getItemId());
                    if (strGe == null || strGe.length() == 0) {
                        jSONObject2 = new JSONObject();
                    } else {
                        try {
                            jSONObject = new JSONObject(strGe);
                        } catch (JSONException unused) {
                            jSONObject = new JSONObject();
                        }
                        jSONObject2 = jSONObject;
                    }
                    mj bizInfo = r1VarD.getFeedObject().getBizInfo();
                    if (bizInfo == null || (string = bizInfo.getString(0)) == null) {
                        string = "";
                    }
                    jSONObject2.put("biz_username", string);
                    jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
                    if (jzVar != null && (str = jzVar.f126848w) != null) {
                        String strR = wk5.i0.r(str, ";", ",", false);
                        if (strR.length() > 0) {
                            JSONObject jSONObject3 = new JSONObject(strR);
                            if (jSONObject3.has("tag_name")) {
                                jSONObject2.put("tag_name", jSONObject3.get("tag_name"));
                            }
                            if (jSONObject3.has("tips_uuid")) {
                                jSONObject2.put("tips_uuid", jSONObject3.get("tips_uuid"));
                            }
                        }
                    }
                    s5 s5VarCa = ((d2) ((pa) bv4.n0.c(pa.class))).Ca(r1VarD.getItemId(), (int) j16);
                    if (s5VarCa == null || (cd2Var = s5VarCa.f230623a) == null || (string2 = cd2Var.getString(1)) == null) {
                        string2 = "";
                    }
                    i16 = 0;
                    i17 = 1;
                    p5.f230556a.c(al2VarJ3, "follow", false, r1VarD.getItemId(), jSONObject2, string2);
                } else {
                    i16 = 0;
                    i17 = 1;
                }
                jm2.d0 d0Var = jm2.d0.f281076e;
                jm2.d0.f281076e.a(strO0, z16 ? i17 : 2, r1VarD.getItemId(), al2VarJ3, false, (7904 & 32) != 0 ? 0 : 0, (7904 & 64) != 0 ? "" : null, (7904 & 128) != 0 ? null : null, (7904 & 256) != 0 ? 0 : 24, (7904 & 512) != 0 ? null : null, (7904 & 1024) != 0 ? null : null, (7904 & 2048) != 0 ? 0 : 0, (7904 & 4096) != 0 ? new cy0() : null);
                b32.g gVar = b32.h.f11556a;
                ht4.e0 e0Var = s1.E2;
                gVar.i(strO0, z16 ? s1.G2 : i16);
                MegaVideoFinderCallback megaVideoFinderCallback = this.f427037g;
                if (megaVideoFinderCallback != null) {
                    megaVideoFinderCallback.onFollowStatusChanged(strO0, z16, e.f426978d);
                }
            }
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void getFinderContactInfo(String username, di5.l callback) {
        String headUrl;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderContact finderContactRd = ((w6) ((f5) bv4.n0.c(f5.class))).rd(username);
        if (finderContactRd == null || (headUrl = finderContactRd.getHeadUrl()) == null) {
            headUrl = "";
        }
        String str = headUrl;
        String nickname = finderContactRd != null ? finderContactRd.getNickname() : null;
        boolean z16 = false;
        if (finderContactRd != null) {
            int followFlag = finderContactRd.getFollowFlag();
            ht4.e0 e0Var = s1.E2;
            if (followFlag == s1.G2) {
                z16 = true;
            }
        }
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new MegaVideoContact(username, str, nickname, Boolean.valueOf(z16), finderContactRd != null ? Long.valueOf(finderContactRd.getFollowFlag()) : null))));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public long getFinderIdentityType() {
        return a20.f118939a.W0();
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public List getGlobalPlayProgressesOfTids(List tids) {
        kotlin.jvm.internal.o.g(tids, "tids");
        ArrayList arrayList = new ArrayList(ph5.d0.q(tids, 10));
        Iterator it = tids.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(dl2.w.f214876a.e("", "", ah0.v.Y((String) it.next()))));
        }
        return arrayList;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void getSelfFinderContact(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Context context = this.f427036f;
        if (context == null) {
            context = a3.f181960a;
        }
        String strE = context != null ? np2.c.e(context) : null;
        s1 s1VarB = strE == null || wk5.n0.K(strE) ? null : b32.h.f11556a.b(strE);
        if (s1VarB == null) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        String strO0 = s1VarB.O0();
        String avatarUrl = s1VarB.getAvatarUrl();
        String strG0 = s1VarB.G0();
        int i16 = s1VarB.field_follow_Flag;
        ht4.e0 e0Var = s1.E2;
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new MegaVideoContact(strO0, avatarUrl, strG0, Boolean.valueOf(i16 == s1.G2), Long.valueOf(s1VarB.field_follow_Flag)))));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void getSelfWeChatContact(di5.l callback) {
        r0 r0VarMa;
        q0 q0VarQ0;
        kotlin.jvm.internal.o.g(callback, "callback");
        String strS = w1.s();
        if (strS == null || strS.length() == 0) {
            return;
        }
        String strD = (((rt.a0) bv4.n0.c(rt.a0.class)) == null || (r0VarMa = b1.ma()) == null || (q0VarQ0 = r0VarMa.q0(strS)) == null) ? null : q0VarQ0.d();
        if (strD == null) {
            strD = "";
        }
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new MegaVideoContact(strS, strD, w1.m(), null, null, 24, null))));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public List getSharePanelItemsConfig(MegaVideoFeedInfo feed, long j16, String options) throws JSONException, Resources.NotFoundException {
        r1 r1VarD;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(options, "options");
        List listK = ph5.c0.k("0", "0");
        Activity activity = this.f427036f;
        if (activity == null || (r1VarD = sq2.i.d(feed)) == null) {
            return listK;
        }
        int i16 = 0;
        i1 i1Var = new i1((Context) activity, 1, false);
        g4 g4Var = new g4(activity);
        if (oj.y()) {
            if (oj.z(activity.getTaskId())) {
                g4Var.g(117, activity.getString(R.string.b9c), R.raw.icons_outlined_merge);
            } else {
                g4Var.g(117, activity.getString(R.string.jjg), R.raw.icons_outlined_sperated);
            }
        }
        v4 v4Var = v4.f97129a;
        v4Var.j(activity, g4Var, r1VarD);
        v4Var.r(activity, g4Var, r1VarD);
        v4Var.o(activity, g4Var, r1VarD);
        if (r1VarD.L1()) {
            if (j1.u().d().o(y2.USERINFO_FINDER_FINDER_BULLET_SWITCH_BOOLEAN, true)) {
                g4Var.g(301, activity.getString(R.string.gyu), R.raw.bullet_screen_on_regular);
            } else {
                g4Var.g(302, activity.getString(R.string.gyy), R.raw.bullet_screen_off_regular);
            }
        }
        v4Var.x(activity, r1VarD, g4Var, i1Var, 200);
        v4Var.w(activity, r1VarD, g4Var);
        if (!j42.w.i(r1VarD)) {
            g4Var.g(99, activity.getString(R.string.gyz), R.raw.finder_feed_dislike_new);
            g4Var.g(101, activity.getString(R.string.gys), R.raw.icons_outlined_report_problem);
        }
        v4Var.l(activity, g4Var, r1VarD);
        if (j42.w.i(r1VarD)) {
            v4Var.s(activity, g4Var, r1VarD);
            v4Var.g(activity, g4Var, r1VarD);
        }
        v4Var.G(activity, r1VarD, g4Var);
        n3.f230498a.b(g4Var);
        List list = g4Var.f367632d;
        kotlin.jvm.internal.o.f(list, "getItemList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((MenuItem) it.next()).getItemId()));
        }
        Set setV0 = ph5.n0.V0(arrayList);
        int i17 = ((b) ph5.n0.g0(b.f426968f)).f426969d + 1;
        char[] cArr = new char[i17];
        Arrays.fill(cArr, '0');
        if (setV0.contains(117)) {
            if (oj.z(activity.getTaskId())) {
                cArr[17] = '1';
            } else {
                cArr[23] = '1';
            }
        }
        if (setV0.contains(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL))) {
            cArr[43] = '1';
        }
        if (setV0.contains(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE))) {
            cArr[31] = '1';
        }
        if (setV0.contains(Integer.valueOf(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR))) {
            cArr[39] = '1';
        }
        if (setV0.contains(301) || setV0.contains(301)) {
            cArr[28] = '1';
        }
        if (setV0.contains(200)) {
            cArr[20] = '1';
        }
        if (setV0.contains(118)) {
            cArr[25] = '1';
        }
        if (setV0.contains(99)) {
            cArr[4] = '1';
        }
        if (setV0.contains(101)) {
            cArr[5] = '1';
        }
        if (setV0.contains(109)) {
            cArr[14] = '1';
        }
        if (setV0.contains(119)) {
            cArr[34] = '1';
        }
        if (setV0.contains(121)) {
            cArr[40] = '1';
        }
        if (setV0.contains(202)) {
            cArr[26] = '1';
        }
        if (!(i17 == 0)) {
            char[] cArr2 = new char[i17];
            int i18 = i17 - 1;
            if (i18 >= 0) {
                while (true) {
                    cArr2[i18 - i16] = cArr[i16];
                    if (i16 == i18) {
                        break;
                    }
                    i16++;
                }
            }
            cArr = cArr2;
        }
        String string = new BigInteger(new String(cArr), 2).toString(10);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return ph5.c0.k("0", string);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void heartLikeFeed(MegaVideoFeedInfo feed, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity activity = this.f427036f;
        if (activity != null) {
            r1 r1VarD = sq2.i.d(feed);
            if (r1VarD == null) {
                m2.j("MicroMsg.LVFinderPlugin", "heartLikeFeed toVideoFeed is null", null);
                return;
            }
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).J3();
            g1 g1Var = m1.f281150g;
            boolean zBooleanValue = ((Boolean) m1.f281151h.k(r1VarD.getFeedObject().getFeedObject()).f319908e).booleanValue();
            if (z16) {
                zBooleanValue = false;
            }
            c2.f355287a.b(al2VarJ3, 1, r1VarD.getFeedObject(), z16, false, 2, r1VarD.getShowLikeTips(), zBooleanValue, j42.r.f(r1VarD.getContact()));
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean isSelfUsername(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        Context context = this.f427036f;
        if (context == null) {
            context = a3.f181960a;
        }
        return kotlin.jvm.internal.o.b(username, context != null ? np2.c.e(context) : null);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 2 || intent == null) {
            return true;
        }
        Context context = this.f427036f;
        if (context == null) {
            context = a3.f181960a;
        }
        v4.f97129a.X(intent);
        u7.i(context, context.getResources().getString(R.string.f46528yf), R.raw.toast_ok);
        return true;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.LVFinderPlugin", "onAttachedToActivity", null);
        this.f427036f = binding.getActivity();
        binding.addActivityResultListener(this);
        ((t0) t0.f344539d).b(new o(this), "MicroMsg.LVFinderPlugin");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MegaVideoFinderApi.Companion companion = MegaVideoFinderApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MegaVideoFinderApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        this.f427037g = new MegaVideoFinderCallback(binaryMessenger2, null, 2, null);
        alive();
        m2.j("MicroMsg.LVFinderPlugin", "InteractionUtil onAttachedToEngine", null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        m2.j("MicroMsg.LVFinderPlugin", "onDetachedFromActivity", null);
        this.f427036f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        MegaVideoFinderApi.Companion companion = MegaVideoFinderApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        MegaVideoFinderApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f427037g = null;
        dead();
        m2.j("MicroMsg.LVFinderPlugin", "InteractionUtil onDetachedFromEngine", null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void onTapMoreButtonInFriendsLikeList(MegaVideoFeedInfo feed, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void openFinderDetail(String feedId, long j16) {
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlinx.coroutines.l.d(y0.b(), null, null, new f(this.f427036f, feedId, null), 3, null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void openFinderProfile(String username, long j16, boolean z16, MegaVideoFeedInfo megaVideoFeedInfo) {
        kotlin.jvm.internal.o.g(username, "username");
        ah0.v.V(new g(this, megaVideoFeedInfo, j16, username, z16));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void openHalfScreenWebPage(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Activity activity = this.f427036f;
        if (!(activity instanceof Context)) {
            activity = null;
        }
        Activity activity2 = activity;
        if (activity2 == null) {
            return;
        }
        f14 f14Var = new f14();
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(2);
        Html5Info html5Info = new Html5Info();
        html5Info.setUrl("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/Lfe1Jj8m4vhEGHxK");
        html5Info.setStyle(1);
        finderJumpInfo.setHtml5_info(html5Info);
        f14Var.set(1, finderJumpInfo);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa.Mf((pa) mVarC, activity2, f14Var, null, null, 8, null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void openWebPage(String url, long j16) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlinx.coroutines.l.d(y0.b(), null, null, new h(this.f427036f, url, null), 3, null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void report18054AvatarClick(MegaVideoFeedInfo feed, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity activity = this.f427036f;
        if (activity != null) {
            jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            if (al2VarJ3 == null) {
                m2.j("MicroMsg.LVFinderPlugin", "reportObj is null", null);
            } else {
                fk2.l0.b(fk2.o0.f230513q, al2VarJ3, ah0.v.Y(feed.getFeedId()), 7, "1", 0L, null, new g42.c((int) j17, false, z16, 0, 0L, 0, 56, null), null, 176, null);
            }
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void reportBulletComment(MegaVideoFeedInfo feed, long j16, String commentInfoId) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(commentInfoId, "commentInfoId");
        ah0.v.V(new i(feed, commentInfoId, this));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public long ringToneVideoDurationLimit() {
        return x8.U(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingToneVideoDurationLimit"), 300L);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void setFinderIdentity(long j16) {
        ah0.v.V(new j(j16));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void shareFeed(MegaVideoFeedInfo feed, long j16, long j17) throws JSONException {
        kotlin.jvm.internal.o.g(feed, "feed");
        int i16 = (int) j17;
        FinderItem finderItemA = sq2.i.a(feed);
        if (finderItemA == null) {
            m2.s("MicroMsg.LVFinderPlugin", "shareFeed feed to finderItem is null", null);
            return;
        }
        Activity activity = this.f427036f;
        if (activity == null) {
            return;
        }
        r1 r1Var = new r1(finderItemA);
        int i17 = (int) j16;
        int iOrdinal = MegaVideoShareScene.FRIEND.ordinal();
        r7 r7Var = r7.f97042a;
        if (i17 == iOrdinal) {
            Activity activity2 = this.f427036f;
            AppCompatActivity appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
            if (appCompatActivity != null) {
                r7.D(r7Var, appCompatActivity, finderItemA, null, 0, null, 28, null);
                return;
            }
            return;
        }
        if (i17 == MegaVideoShareScene.MOMENT.ordinal()) {
            Activity activity3 = this.f427036f;
            AppCompatActivity appCompatActivity2 = activity3 instanceof AppCompatActivity ? (AppCompatActivity) activity3 : null;
            if (appCompatActivity2 != null) {
                r7.G(r7Var, appCompatActivity2, r1Var, null, 0, 0, 28, null);
                return;
            }
            return;
        }
        if (i17 == MegaVideoShareScene.FAV.ordinal()) {
            v0.b(v0.f355628a, r1Var, activity, null, null, 12, null);
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3.og((f3) mVarC, activity, true, r1Var.getItemId(), false, 8, null);
            return;
        }
        int iOrdinal2 = MegaVideoShareScene.TEXT_STATE.ordinal();
        n3 n3Var = n3.f230498a;
        if (i17 == iOrdinal2) {
            Activity activity4 = this.f427036f;
            AppCompatActivity appCompatActivity3 = activity4 instanceof AppCompatActivity ? (AppCompatActivity) activity4 : null;
            if (appCompatActivity3 != null) {
                r7.I(r7Var, appCompatActivity3, r1Var, null, 0, 12, null);
                n3Var.c(activity, "textstatus_in_menu", r1Var.getItemId(), i16);
                if (r1Var.getFeedObject().isLiveFeed()) {
                    cc5.a aVar = cc5.a.f22923a;
                    jp1 liveInfo = r1Var.getFeedObject().getLiveInfo();
                    aVar.a(String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null), String.valueOf(r1Var.getFeedObject().getFeedObject().getId()), r1Var.getFeedObject().getFeedObject().getUsername(), "1", "3", "0", (128 & 64) != 0 ? null : null, (128 & 128) != 0 ? "" : null);
                    return;
                }
                return;
            }
            return;
        }
        if (i17 == MegaVideoShareScene.MOMENT_COVER.ordinal()) {
            Activity activity5 = this.f427036f;
            MMActivity mMActivity = activity5 instanceof MMActivity ? (MMActivity) activity5 : null;
            if (mMActivity != null) {
                p4 p4Var = (p4) bv4.n0.c(p4.class);
                byte[] byteArray = r1Var.getFeedObject().getFeedObject().toByteArray();
                ((t4) p4Var).getClass();
                SnsMethodCalculate.markStartTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                if (byteArray == null) {
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    return;
                } else {
                    z04.a.f440986a.a(mMActivity, 2, byteArray, 0, 9);
                    SnsMethodCalculate.markEndTimeMs("enterSnsCoverFinderPreviewUI", "com.tencent.mm.feature.sns.SnsFeatureService");
                    return;
                }
            }
            return;
        }
        if (i17 == MegaVideoShareScene.RING.ordinal()) {
            Activity activity6 = this.f427036f;
            AppCompatActivity appCompatActivity4 = activity6 instanceof AppCompatActivity ? (AppCompatActivity) activity6 : null;
            if (appCompatActivity4 != null) {
                a6.f96519a.d(appCompatActivity4, r1Var, 2L, (24 & 8) != 0, (24 & 16) != 0 ? "" : null, (24 & 32) != 0 ? "" : null, (24 & 64) != 0 ? 0 : 0, (24 & 128) != 0 ? null : null, k.f427004d);
                n3Var.c(activity, "button_set_bell", r1Var.getItemId(), i16);
                return;
            }
            return;
        }
        if (i17 == MegaVideoShareScene.SCREEN_CAST.ordinal()) {
            jz jzVar = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("view_id", "projection");
            d05.z zVar = d05.z.f207384a;
            boolean z16 = activity instanceof AppCompatActivity;
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity5 = (AppCompatActivity) activity;
            qy qyVar = (qy) zVar.a(appCompatActivity5).a(qy.class);
            long itemId = r1Var.getItemId();
            long j18 = qyVar.f127556x;
            lVarArr[1] = new oh5.l("if_projection", Integer.valueOf((j18 == 0 || j18 != itemId) ? 0 : 1));
            lVarArr[2] = new oh5.l("feed_id", ah0.v.t(r1Var.getItemId()));
            lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            lVarArr[4] = new oh5.l("projection_front_time", 0L);
            ((kq1.a) vVar).lc("view_clk", c1.j(lVarArr), 25496);
            if (!z16) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a(appCompatActivity5).a(qy.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((qy) c1VarA).O3(r1Var.getItemId(), null);
            return;
        }
        int iOrdinal3 = MegaVideoShareScene.LISTEN_LATER.ordinal();
        v4 v4Var = v4.f97129a;
        if (i17 == iOrdinal3) {
            v4Var.H(activity, r1Var);
            return;
        }
        if (i17 != MegaVideoShareScene.COMPLAINT.ordinal()) {
            if (i17 == MegaVideoShareScene.BACKGROUND_SOUND.ordinal()) {
                v4Var.R(activity, r1Var, null, i16, 23);
                return;
            } else if (i17 == MegaVideoShareScene.PROMOTE.ordinal()) {
                t2.f429717a.Q(activity, r1Var, i16, false);
                return;
            } else {
                MegaVideoShareScene.INTERNAL_FEEDBACK.ordinal();
                return;
            }
        }
        boolean zC = j4.f304079a.C(r1Var);
        c52.b bVar = c52.b.f19625a;
        if (!zC) {
            c52.b.b(bVar, activity, finderItemA.field_id, 0L, 0, 12, null);
            return;
        }
        jp1 liveInfo2 = finderItemA.getLiveInfo();
        if (liveInfo2 != null) {
            long j19 = liveInfo2.getLong(0);
            d05.z zVar2 = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            bVar.g(activity, ((jz) zVar2.a((AppCompatActivity) activity).a(jz.class)).J3(), j19, finderItemA.getUserName(), (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? 62 : 0, (112 & 64) != 0 ? null : new f1(finderItemA));
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void shareFeedToUser(MegaVideoFeedInfo feed, String username, long j16, long j17) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(username, "username");
        ah0.v.V(new l(feed, username, this));
        m2.j("MicroMsg.LVFinderPlugin", "shareFeedToUser", null);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean shouldShowTextState() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f118944a4).getValue()).p()).intValue() == 1;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void showFansProfile(String username, long j16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(username, "username");
        Intent intent = new Intent();
        s1 s1Var = new s1();
        s1Var.field_username = username;
        ((f5) bv4.n0.c(f5.class)).getClass();
        xl xlVar = xl.f125343a;
        xlVar.b(s1Var, intent);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        String strC = m4.f118706a.c(username, 3);
        intent.putExtra("IsPoster", true);
        intent.putExtra("Action", 1);
        intent.putExtra("hideSendMsg", true);
        Activity activity = this.f427036f;
        if (activity != null) {
            intent.putExtra("SessionId", strC);
            ((f5) bv4.n0.c(f5.class)).getClass();
            xlVar.g(activity, intent, (int) j16);
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean showFavEntryOnActionSheet() {
        return ((Number) a20.f118939a.O().p()).intValue() == 1;
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean showRingToneEntrance() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_finder_ring_tone_entrance_switch, true);
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void statReportExposeEnd(MegaVideoFeedInfo feed, long j16, byte[] bArr) {
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity activity = this.f427036f;
        if (activity == null) {
            return;
        }
        ((t0) t0.f344539d).a(new m(feed, this, j16, bArr, activity));
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void statReportExposeStart(MegaVideoFeedInfo feed, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        ((t0) t0.f344539d).b(new n(feed, this, j16), "MicroMsg.LVFinderPlugin");
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void statReportFlush() {
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public void thumbFavFeed(MegaVideoFeedInfo feed, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        Activity activity = this.f427036f;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            FinderItem finderItemA = sq2.i.a(feed);
            if (finderItemA == null) {
                m2.j("MicroMsg.LVFinderPlugin", "thumbFavFeed toFinderItem is null", null);
            } else {
                v0.d(v0.f355628a, appCompatActivity, finderItemA, z16, 2, 0, null, 32, null);
            }
        }
    }

    @Override // com.tencent.pigeon.mega_video.MegaVideoFinderApi
    public boolean videoCoverEnabled() {
        return ((t4) ((p4) bv4.n0.c(p4.class))).aa();
    }
}
