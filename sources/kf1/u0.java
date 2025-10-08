package kf1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.OrientationEventListener;
import androidx.fragment.app.FragmentActivity;
import b32.s1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.pigeon.ting.OpenWebPageInfo;
import com.tencent.pigeon.ting.PlayerAction;
import com.tencent.pigeon.ting.SelectLocalPhotoResult;
import com.tencent.pigeon.ting.ThirdAppInfo;
import com.tencent.pigeon.ting.TingBrandContactInfo;
import com.tencent.pigeon.ting.TingFinderContactInfo;
import com.tencent.pigeon.ting.TingLaterListenChannel;
import com.tencent.pigeon.ting.TingMusicBottomSheetUtils;
import com.tencent.pigeon.ting.TingNativeController;
import com.tencent.pigeon.ting.TingPoiInfo;
import com.tencent.pigeon.ting.TingStarSnapInfo;
import com.tencent.pigeon.ting.TingUserContactInfo;
import dz0.w6;
import f74.k8;
import f74.u4;
import f74.u7;
import gf5.bb0;
import gf5.db0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.y0;
import nt0.w1;
import nt0.x1;
import pa0.a4;
import pa0.m4;
import pa0.z2;
import pp2.f5;
import pp2.i5;
import qo4.m1;
import r53.i3;
import rg0.j1;
import v52.f1;
import vj.f9;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.q8;
import vz1.g4;
import wq4.a96;
import wq4.zg0;
import wq4.zx3;
import xb0.h3;
import yb0.q2;
import yb0.x2;
import yt.i2;
import yt.v2;

/* loaded from: classes9.dex */
public final class u0 implements TingNativeController, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {

    /* renamed from: d, reason: collision with root package name */
    public Context f289081d;

    /* renamed from: e, reason: collision with root package name */
    public Activity f289082e;

    /* renamed from: g, reason: collision with root package name */
    public EventChannel.EventSink f289084g;

    /* renamed from: h, reason: collision with root package name */
    public OrientationEventListener f289085h;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f289087m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f289088n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f289089o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f289090p;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f289083f = oh5.h.a(m0.f289053d);

    /* renamed from: i, reason: collision with root package name */
    public final int f289086i = 3004;

    public final Context a() {
        Activity activity = this.f289082e;
        if (activity != null) {
            return activity;
        }
        Context context = this.f289081d;
        if (context != null) {
            return context;
        }
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return context2;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void addOrRevertBlackList(byte[] tingBypassBuffer, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(tingBypassBuffer, "tingBypassBuffer");
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.protobuf.g gVarH = ah0.b0.h(tingBypassBuffer);
        if (gVarH != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            k32.w.f286066e.v(gVarH, z16, new q(callback));
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void addToStar(byte[] listenItemData, long j16, boolean z16, boolean z17, TingStarSnapInfo tingStarSnapInfo, boolean z18) {
        kotlin.jvm.internal.o.g(listenItemData, "listenItemData");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void allowRotate(boolean z16) {
        BizAudioFlutterActivity bizAudioFlutterActivity;
        if (z16) {
            m2.j("FlutterBizAudioInteractPlugin", "allow rotate", null);
            Activity activity = this.f289082e;
            bizAudioFlutterActivity = activity instanceof BizAudioFlutterActivity ? (BizAudioFlutterActivity) activity : null;
            if (bizAudioFlutterActivity != null) {
                bizAudioFlutterActivity.setRequestedOrientation(4);
            }
            int i16 = BizAudioFlutterActivity.f86947y;
            BizAudioFlutterActivity.f86947y = 4;
            this.f289090p = true;
            return;
        }
        m2.j("FlutterBizAudioInteractPlugin", "disallow rotate", null);
        Activity activity2 = this.f289082e;
        bizAudioFlutterActivity = activity2 instanceof BizAudioFlutterActivity ? (BizAudioFlutterActivity) activity2 : null;
        if (bizAudioFlutterActivity != null) {
            bizAudioFlutterActivity.setRequestedOrientation(1);
        }
        int i17 = BizAudioFlutterActivity.f86947y;
        BizAudioFlutterActivity.f86947y = 1;
        this.f289090p = false;
    }

    public final lf1.h b() {
        return (lf1.h) ((oh5.n) this.f289083f).getValue();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void buyWCCoin(byte[] param, di5.l callback) {
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(callback, "callback");
        bb0 from = new bb0().parseFrom(param);
        af4.n nVar = new af4.n();
        nVar.f2917b = from.f238567d;
        nVar.f2916a = from.f238568e;
        nVar.f2922g = af4.m.COMMON_CHARGE;
        nVar.f2928m = true;
        nVar.f2919d = new r(callback);
        ((df4.y) ((af4.i) j1.s(af4.i.class))).d((FragmentActivity) a(), nVar);
    }

    public final void c(String str, String str2, Intent intent) {
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new t0(contextA, str, str2, intent, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean canShowHandOffOpenCommandItem(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        fz fzVarD = new kb0().parseFrom(tingItemData).d();
        if (!x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            m2.e("FlutterBizAudioInteractPlugin", "canShowHandOffOpenCommandItem not file type", null);
        }
        return false;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void consumeWCCoin(byte[] param, di5.l callback) {
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(callback, "callback");
        db0 from = new db0().parseFrom(param);
        ge4.l lVar = new ge4.l(from.f239278d, (FragmentActivity) a(), new s(callback), new t(callback), new u(callback));
        lVar.f237859g = (from.f239280f[2] ? from.f239279e : com.tencent.mm.protobuf.g.f181695b).g();
        ((df4.y) ((af4.i) j1.s(af4.i.class))).getClass();
        new cf4.u(lVar).f();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void containsInStar(List listenId, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean deleteFavBySourceId(String sourceId) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).aa(sourceId);
        return true;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void destroyAndReopenTingMiniProgram(long j16) {
        m2.j("FlutterBizAudioInteractPlugin", "destroyAndReopenTingMiniProgram scene: " + j16, null);
        BizAudioFlutterActivity bizAudioFlutterActivity = ((ht.f) ((i2) bv4.n0.c(i2.class))).f264722d;
        Boolean boolValueOf = bizAudioFlutterActivity != null ? Boolean.valueOf(bizAudioFlutterActivity.isPaused()) : null;
        ht.f fVar = (ht.f) ((i2) bv4.n0.c(i2.class));
        BizAudioFlutterActivity bizAudioFlutterActivity2 = fVar.f264722d;
        if (bizAudioFlutterActivity2 != null) {
            bizAudioFlutterActivity2.finish();
        }
        fVar.aa(null);
        ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).u(new w(boolValueOf, j16));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void followBrandAccount(String username, boolean z16, long j16, String str, String str2, String str3, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("FlutterBizAudioInteractPlugin", "followBrandAccount, username:" + username + "\uff0c scene:" + j16 + ", sceneNote:" + str2 + ", isCancel:" + z16, null);
        if (z16) {
            ((xt.q) ((v2) bv4.n0.c(v2.class))).getClass();
            ((xt.e) ((yt.m2) bv4.n0.c(yt.m2.class))).aa(bu0.z.b(username), this.f289082e, ((u1) ((i3) j1.s(i3.class))).fa().n(username, true), false);
            return;
        }
        qo4.a aVar = new qo4.a();
        aVar.f338453a = str;
        aVar.f338455c = str2;
        aVar.f338456d = str3;
        aVar.f338459g = false;
        x3.h(new x(((xp4.p) ((m1) bv4.n0.c(m1.class))).aa(a(), username, (int) j16, new y(callback), aVar)));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void followFinderAccount(String username, boolean z16, byte[] bArr, long j16, String str, di5.l callback) {
        int i16;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (bArr != null) {
            try {
                new kb0().parseFrom(bArr);
                i16 = 15;
            } catch (Exception e16) {
                m2.e("FlutterBizAudioInteractPlugin", "doFollowFinder exp=" + e16, null);
                Result.Companion companion = Result.INSTANCE;
                callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
                return;
            }
        } else {
            i16 = 0;
        }
        int i17 = i16;
        i5 i5Var = (i5) bv4.n0.c(i5.class);
        int i18 = z16 ? 2 : 1;
        Long l16 = 0L;
        int i19 = (int) j16;
        t1 t1Var = (t1) i5Var;
        t1Var.getClass();
        t1Var.ga(username, i18, l16.longValue(), false, i19, i17, i19, str);
        Result.Companion companion2 = Result.INSTANCE;
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public ThirdAppInfo get3rdAppInfo(String appId) throws IOException {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (appId.length() == 0) {
            return null;
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(appId);
        if (mVarG == null) {
            return null;
        }
        String str = mVarG.field_appName;
        ThirdAppInfo thirdAppInfo = new ThirdAppInfo(appId, str == null ? "" : str, null, null, null, 28, null);
        Bitmap bitmapGa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(appId, 1, is4.a.g(a()));
        if (bitmapGa == null) {
            String str2 = mVarG.field_appIconUrl;
            return ThirdAppInfo.copy$default(thirdAppInfo, null, null, str2 == null ? "" : str2, null, null, 27, null);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapGa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        m2.j("FlutterBizAudioInteractPlugin", "recycle bitmap:%s", bitmapGa);
        bitmapGa.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            m2.n("FlutterBizAudioInteractPlugin", e16, "", new Object[0]);
        }
        return ThirdAppInfo.copy$default(thirdAppInfo, null, null, null, byteArray, byteArray, 7, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingBrandContactInfo getBrandContactInfo(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        return new TingBrandContactInfo(username, Boolean.valueOf(d3VarN != null && d3VarN.u2()));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingUserContactInfo getContactInfo(String username) {
        com.tencent.mm.modelavatar.r0 r0VarMa;
        com.tencent.mm.modelavatar.q0 q0VarQ0;
        kotlin.jvm.internal.o.g(username, "username");
        String strD = null;
        if (x8.K0(username)) {
            return null;
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = x1.c(username);
        if (((rt.a0) bv4.n0.c(rt.a0.class)) != null && (r0VarMa = b1.ma()) != null && (q0VarQ0 = r0VarMa.q0(username)) != null) {
            strD = q0VarQ0.d();
        }
        return new TingUserContactInfo(username, strC, strD, null, 8, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public List getContactInfoFromHash(List hashusernames) {
        kotlin.jvm.internal.o.g(hashusernames, "hashusernames");
        ArrayList arrayList = new ArrayList();
        Iterator it = hashusernames.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            wx2.e eVar = (wx2.e) bv4.n0.c(wx2.e.class);
            d3 d3VarAa = eVar != null ? ((vx2.q) eVar).aa(str, 2) : null;
            if (d3VarAa != null) {
                arrayList.add(new TingUserContactInfo(d3VarAa.h1(), d3VarAa.S0(), null, str, 4, null));
            }
        }
        return arrayList;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingFinderContactInfo getFinderAccountInfo() {
        String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(a());
        ((f5) bv4.n0.c(f5.class)).getClass();
        s1 s1VarB = b32.h.f11556a.b(strSa);
        String strG0 = s1VarB != null ? s1VarB.G0() : null;
        String str = strG0 == null ? "" : strG0;
        String avatarUrl = s1VarB != null ? s1VarB.getAvatarUrl() : null;
        if (avatarUrl == null) {
            avatarUrl = "";
        }
        TingFinderContactInfo tingFinderContactInfo = new TingFinderContactInfo(strSa, str, avatarUrl, null, 8, null);
        String username = tingFinderContactInfo.getUsername();
        if (username == null || wk5.n0.K(username)) {
            return null;
        }
        return tingFinderContactInfo;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void getFinderContactInfo(String userName, di5.l callback) {
        String nickname;
        String headUrl;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderContact finderContactRd = ((w6) ((f5) bv4.n0.c(f5.class))).rd(userName);
        boolean z16 = false;
        if (finderContactRd != null) {
            int followFlag = finderContactRd.getFollowFlag();
            ht4.e0 e0Var = s1.E2;
            if (followFlag == s1.G2) {
                z16 = true;
            }
        }
        String str = "";
        if (finderContactRd == null || (nickname = finderContactRd.getNickname()) == null) {
            nickname = "";
        }
        if (finderContactRd != null && (headUrl = finderContactRd.getHeadUrl()) != null) {
            str = headUrl;
        }
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new TingFinderContactInfo(userName, nickname, str, Boolean.valueOf(z16)))));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public long getIdentityType() {
        return 2L;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingPoiInfo getPoiInfo() {
        return new TingPoiInfo(null, null, null, null, 15, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void getWCCoinBalance(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((df4.y) ((af4.i) j1.s(af4.i.class))).b(new z(callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public String getWxUsername() {
        String strS = w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        return strS;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToCreateFinderAccount(String str, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f289087m = callback;
        f5 f5Var = (f5) bv4.n0.c(f5.class);
        Context contextA = a();
        if (str == null) {
            str = "";
        }
        ((w6) f5Var).Ca(contextA, str, this.f289086i);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToLiteApp(String appId, String path, String query) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToMusicChatroom(String categoryId) {
        kotlin.jvm.internal.o.g(categoryId, "categoryId");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToProfile(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new a0(userName, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToQQMusicPayment(String appId, String mid) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mid, "mid");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToShakeViewController() {
        ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(a(), new Intent(), true);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToWebPage(String url, long j16) {
        kotlin.jvm.internal.o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("convertActivityFromTranslucent", true);
        c("webview", ".ui.tools.WebViewUI", intent);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoAppInstallPage(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoBusinessAccountProfile(String userName, long j16, String str) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (userName.length() == 0) {
            return;
        }
        m2.j("FlutterBizAudioInteractPlugin", "gotoBusinessAccountProfile, userName:" + userName + ", scene:" + j16 + ", sceneNote:" + str, null);
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new b0(userName, j16, str, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoBusinessArticle(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("forceHideShare", true);
        Intent intentPutExtra = intent.putExtra("convertActivityFromTranslucent", true);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        c("webview", ".ui.tools.WebViewUI", intentPutExtra);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderAccountProfile(String userName, long j16, long j17, String str, long j18) {
        kotlin.jvm.internal.o.g(userName, "userName");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderAccountProfileHalfPage(String username, long j16, long j17, String str, long j18) {
        kotlin.jvm.internal.o.g(username, "username");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderDetail(String tid, String nonceId, boolean z16, String sessionId) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        gotoFinderDetailWithStartTime(tid, nonceId, z16, sessionId, 0L);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderDetailWithStartTime(String tid, String nonceId, boolean z16, String sessionId, long j16) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new c0(contextA, tid, nonceId, z16, sessionId, j16, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderFeed(String tid, String nonceId, String sessionId) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        m2.j("FlutterBizAudioInteractPlugin", "gotoFinderFeed tid: " + tid + ", nonceId: " + nonceId + ", sessionId: " + sessionId, null);
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new d0(tid, nonceId, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderLive(String tid, String nonceId) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        Context context = contextA;
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        zx3 zx3Var = new zx3();
        zx3Var.set(0, Long.valueOf(x8.p0(tid, 0L)));
        zx3Var.set(2, nonceId);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, "");
        zg0Var.set(1, "");
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        ((f1) e0Var).sa(context, null, zx3Var, true, zg0Var, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderMyProfileAudioTab(TingFinderContactInfo tingFinderContactInfo) {
        if (tingFinderContactInfo == null) {
            m2.j("FlutterBizAudioInteractPlugin", "gotoFinderMyProfileAudioTab contactInfo is null", null);
            return;
        }
        m2.j("FlutterBizAudioInteractPlugin", "gotoFinderMyProfileAudioTab userName:" + tingFinderContactInfo.getUsername(), null);
        Context contextA = this.f289082e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new e0(contextA, tingFinderContactInfo, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoTingSettingPage() {
        c("setting", ".ui.setting.SettingsMusicUI", new Intent());
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean hasAddedInFavDB(String sourceId) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).getClass();
        return ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().w6(sourceId) != null;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void hybridOpenAudioMine() {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void inPlayer(boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @Override // com.tencent.pigeon.ting.TingNativeController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isAppInstalled(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isAppInstalled appId: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = ", scheme: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FlutterBizAudioInteractPlugin"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            int r0 = r8.length()
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L31
            r0 = r3
            goto L32
        L31:
            r0 = r4
        L32:
            if (r0 == 0) goto L36
        L34:
            r8 = r4
            goto L60
        L36:
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L57
            java.lang.String r5 = "android.intent.action.VIEW"
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L57
            r0.<init>(r5, r8)     // Catch: java.lang.Throwable -> L57
            android.content.Context r8 = r6.a()     // Catch: java.lang.Throwable -> L57
            java.util.List r8 = com.tencent.mm.sdk.platformtools.x8.w1(r8, r0)     // Catch: java.lang.Throwable -> L57
            if (r8 == 0) goto L54
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r8 == 0) goto L52
            goto L54
        L52:
            r8 = r4
            goto L55
        L54:
            r8 = r3
        L55:
            r8 = r8 ^ r3
            goto L60
        L57:
            r8 = move-exception
            java.lang.String r0 = "isAppInstalled exception"
            java.lang.Object[] r5 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r5)
            goto L34
        L60:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "isAppInstalled ret: "
            r0.<init>(r5)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r8 == 0) goto L74
            return r8
        L74:
            java.lang.Class<ds.i0> r8 = ds.i0.class
            bv4.m r8 = bv4.n0.c(r8)
            ds.i0 r8 = (ds.i0) r8
            cs.c r8 = (cs.c) r8
            r8.getClass()
            com.tencent.mm.pluginsdk.model.app.m r8 = com.tencent.mm.pluginsdk.model.app.w.g(r7)
            if (r8 == 0) goto L8a
            java.lang.String r8 = r8.field_packageName
            goto L8b
        L8a:
            r8 = r2
        L8b:
            if (r8 != 0) goto L8f
            java.lang.String r8 = ""
        L8f:
            java.lang.String r0 = "isAppInstalled packageName: "
            java.lang.String r0 = r0.concat(r8)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            int r0 = r8.length()
            if (r0 <= 0) goto La0
            r0 = r3
            goto La1
        La0:
            r0 = r4
        La1:
            if (r0 == 0) goto Lae
            android.content.Context r0 = r6.a()
            boolean r8 = com.tencent.mm.pluginsdk.model.app.k1.f(r0, r8)
            if (r8 == 0) goto Lae
            return r3
        Lae:
            java.lang.String r8 = "isAppInstalled not install, appId: "
            java.lang.String r7 = r8.concat(r7)
            com.tencent.mm.sdk.platformtools.m2.s(r1, r7, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kf1.u0.isAppInstalled(java.lang.String, java.lang.String):boolean");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void launchApplication(String appId, String scheme) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(scheme, "scheme");
        try {
            m2.j("FlutterBizAudioInteractPlugin", "launchApplication appId: " + appId + ", scheme: " + scheme, null);
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(a(), new Intent("android.intent.action.VIEW", Uri.parse(scheme)), ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(a(), appId), 2, new f0(), null);
        } catch (Throwable th6) {
            m2.n("FlutterBizAudioInteractPlugin", th6, "launchApplication exception", new Object[0]);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void launchApplicationWithUrl(String appId, String scheme, String url, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(scheme, "scheme");
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("FlutterBizAudioInteractPlugin", "launchApplicationWithUrl appId: " + appId + ", scheme: " + scheme, null);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(a(), new Intent("android.intent.action.VIEW", Uri.parse(scheme)), ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(a(), appId), 2, new g0(z16, this, appId, url), null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void markPlayTaskInFullScreenPlayerMode() {
        u7 u7Var = (u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        u7Var.M(true);
        u7Var.K(true);
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i16, int i17, Intent intent) {
        int i18 = this.f289086i;
        if (i16 == i18) {
            m2.j("FlutterBizAudioInteractPlugin", "onActivityResult createFinderRequestCode req is " + i18 + " result is " + i17, "FlutterTingInteractPlugin onActivityResult");
            if (i17 == 1) {
                StringBuilder sb6 = new StringBuilder("onActivityResult createFinderRequestCode ");
                sb6.append(intent != null ? intent.getStringExtra("KEY_FINDER_USERNAME_SELF") : null);
                m2.j("FlutterBizAudioInteractPlugin", sb6.toString(), "FlutterTingInteractPlugin onActivityResult");
                String stringExtra = intent != null ? intent.getStringExtra("KEY_FINDER_USERNAME_SELF") : null;
                di5.l lVar = this.f289087m;
                if (lVar != null) {
                    Result.Companion companion = Result.INSTANCE;
                    lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new TingFinderContactInfo(stringExtra, null, null, null, 14, null))));
                }
            } else {
                di5.l lVar2 = this.f289087m;
                if (lVar2 != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("createOver")))));
                }
            }
        }
        if (!(this.f289082e instanceof BizAudioFlutterActivity)) {
            return false;
        }
        if (i16 == 1001) {
            if (i17 == -1) {
                ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
                if (!(stringArrayListExtra == null || stringArrayListExtra.isEmpty())) {
                    x8.c1(stringArrayListExtra, ";");
                }
            }
            return true;
        }
        if (i16 == 1004 || i16 == 1006 || i16 == 1007) {
            return true;
        }
        if (i16 == 1002) {
            if (i17 == -1) {
                co.a.makeText(a(), a().getResources().getString(R.string.j3v), 0).show();
            }
            return true;
        }
        if (i16 == 1005) {
            if (i17 == -1) {
                co.a.makeText(a(), a().getResources().getString(R.string.j3v), 0).show();
            }
            return true;
        }
        if (i16 == 1003) {
            return true;
        }
        if (i16 == 2) {
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            Activity activity = this.f289082e;
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.h(activity, i16, i17, intent, true, R.string.brq, R.string.brr, 15);
        }
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("FlutterBizAudioInteractPlugin", "onAttachedToActivity", null);
        this.f289082e = binding.getActivity();
        binding.addActivityResultListener(this);
        if (this.f289082e instanceof BizAudioFlutterActivity) {
            allowRotate(this.f289090p);
        }
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262069x);
        h0 h0Var = new h0(this, a());
        this.f289085h = h0Var;
        h0Var.enable();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f289081d = p06.getApplicationContext();
        TingNativeController.Companion companion = TingNativeController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingNativeController.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        new TingMusicBottomSheetUtils(binaryMessenger2, null, 2, null);
        BinaryMessenger binaryMessenger3 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger3, "getBinaryMessenger(...)");
        new TingLaterListenChannel(binaryMessenger3, null, 2, null);
        new EventChannel(p06.getBinaryMessenger(), "ting_ugc_voice_input/event").setStreamHandler(new i0(this));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onCommonHalfScreenGoDetailClick(String identifier) {
        kotlin.jvm.internal.o.g(identifier, "identifier");
        if (kotlin.jvm.internal.o.b(identifier, "thumb_like_education")) {
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context contextA = this.f289082e;
            if (contextA == null) {
                contextA = a();
            }
            h9.b(h9VarKa, contextA, vc0.TingScene_FinderDetailPage, null, 0, null, null, 52, null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        m2.j("FlutterBizAudioInteractPlugin", "onDetachedFromActivity", null);
        this.f289082e = null;
        OrientationEventListener orientationEventListener = this.f289085h;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f289085h = null;
        x2 x2Var = (x2) bv4.n0.c(x2.class);
        if (x2Var != null) {
            ((h3) x2Var).aa();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f289082e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingNativeController.Companion companion = TingNativeController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingNativeController.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onPlayerAction(byte[] itemData, long j16) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        new kb0().parseFrom(itemData);
        if (j16 != PlayerAction.PRE.ordinal()) {
            PlayerAction.NEXT.ordinal();
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onPlayerLike(byte[] itemData, boolean z16) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f289082e = binding.getActivity();
        binding.addActivityResultListener(this);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onTingCommonEvent(long j16, Map map) {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void open3rdAppWithTingItem(String appId, byte[] itemData, long j16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(itemData, "itemData");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openAD(byte[] adSchemeInfo, long j16, di5.l callback) {
        kotlin.jvm.internal.o.g(adSchemeInfo, "adSchemeInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openByOtherApp(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openFinderAudioMinePage() {
        ((mp2.g) ((o00.e) bv4.n0.c(o00.e.class))).ga(a());
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openLiteApp(long j16, String appId, String path, String query, String str, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        Bundle bundle = new Bundle();
        bundle.putString("appId", appId);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, path);
        bundle.putString("query", query);
        bundle.putBoolean("isHalfScreen", j16 == 2);
        bundle.putString("minVersion", str);
        if (z16) {
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, z16);
            bundle.putBoolean("forbidRightGesture", true);
            bundle.putInt("nextAnimIn", R.anim.f34726e3);
            bundle.putInt("currentAnimOut", R.anim.f34724e1);
        }
        m2.j("FlutterBizAudioInteractPlugin", "gotoLiteApp appId: " + appId + ", liteAppType:" + j16 + ", path: " + path + " query: " + query, null);
        ((m4) ((k9) bv4.n0.c(k9.class))).Ka(appId);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a(), bundle, true, false, new j0(this));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openWeApp(String appId, String path, long j16, String sceneNote, boolean z16, long j17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        kotlinx.coroutines.l.d(y0.b(), null, null, new k0(appId, path, j16, sceneNote, z16, j17, this, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openWebPage(String url, OpenWebPageInfo openInfo) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(openInfo, "openInfo");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("convertActivityFromTranslucent", true);
        intent.putExtra("hide_option_menu", openInfo.getHideOptionMenu());
        c("webview", ".ui.tools.WebViewUI", intent);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void preloadMiniProgram(long j16, long j17) {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void prepareLiteApp(long j16, String appId, String page, String query) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(page, "page");
        kotlin.jvm.internal.o.g(query, "query");
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ob(7, null);
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(appId) == null) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ia(appId, null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void quickShareCategoryItem(byte[] itemData, String userName) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        kotlin.jvm.internal.o.g(userName, "userName");
        if (this.f289082e == null) {
            return;
        }
        jx from = new jx().parseFrom(itemData);
        lf1.h hVarB = b();
        kotlin.jvm.internal.o.d(from);
        Activity activity = this.f289082e;
        kotlin.jvm.internal.o.d(activity);
        hVarB.getClass();
        String strB = hVarB.b(from);
        if (strB == null) {
            return;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        lz4.b bVar = new lz4.b();
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strB);
        bVar.o(cVar);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        lf1.a aVar = new lf1.a(userName, from, strB, activity);
        ds2.t tVar = new ds2.t();
        tVar.f215825a = aVar;
        ((b45.b0) a0Var).aa(activity, bVar, userName, tVar);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void quickShareTingItem(byte[] tingItemData, String userName) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kotlin.jvm.internal.o.g(userName, "userName");
        if (this.f289082e == null) {
            return;
        }
        kb0 from = new kb0().parseFrom(tingItemData);
        lf1.h hVarB = b();
        kotlin.jvm.internal.o.d(from);
        Activity activity = this.f289082e;
        kotlin.jvm.internal.o.d(activity);
        hVarB.getClass();
        String strD = hVarB.d(from);
        if (strD == null) {
            return;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        lz4.c cVar = new lz4.c();
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(strD);
        cVar.o(cVar2);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        lf1.g gVar = new lf1.g(userName, from, strD, activity);
        ds2.t tVar = new ds2.t();
        tVar.f215825a = gVar;
        ((b45.b0) a0Var).aa(activity, cVar, userName, tVar);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void saveLocalFile(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kb0 from = new kb0().parseFrom(tingItemData);
        fz fzVarD = from.d();
        if (!x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            m2.e("FlutterBizAudioInteractPlugin", "saveLocalFile not file type and ignore", null);
            return;
        }
        String filePath = from.d().i().getFilePath();
        if (filePath == null) {
            filePath = "";
        }
        m2.j("FlutterBizAudioInteractPlugin", "saveLocalFile filePath: " + filePath + ", title: " + u4.j(from), null);
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).da(a(), filePath, new l0(this));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void scan(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void selectLocalImage(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void selectLocalPhoto(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void sendHandOffOpenCommand(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        fz fzVarD = new kb0().parseFrom(tingItemData).d();
        if (x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            return;
        }
        m2.e("FlutterBizAudioInteractPlugin", "sendHandOffOpenCommand not file type", null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setOnceOrientation(long j16) {
        BizAudioFlutterActivity bizAudioFlutterActivity;
        int i16 = (int) j16;
        if (Integer.valueOf(i16).equals(0)) {
            m2.j("FlutterBizAudioInteractPlugin", "setOnceOrientation 0", null);
            Activity activity = this.f289082e;
            bizAudioFlutterActivity = activity instanceof BizAudioFlutterActivity ? (BizAudioFlutterActivity) activity : null;
            if (bizAudioFlutterActivity != null) {
                bizAudioFlutterActivity.setRequestedOrientation(1);
            }
            int i17 = BizAudioFlutterActivity.f86947y;
            BizAudioFlutterActivity.f86947y = 1;
            this.f289089o = true;
            this.f289088n = false;
            return;
        }
        if (i16 != 1) {
            m2.e("FlutterBizAudioInteractPlugin", "setOnceOrientation value error", null);
            return;
        }
        m2.j("FlutterBizAudioInteractPlugin", "setOnceOrientation 0", null);
        Activity activity2 = this.f289082e;
        bizAudioFlutterActivity = activity2 instanceof BizAudioFlutterActivity ? (BizAudioFlutterActivity) activity2 : null;
        if (bizAudioFlutterActivity != null) {
            bizAudioFlutterActivity.setRequestedOrientation(0);
        }
        int i18 = BizAudioFlutterActivity.f86947y;
        BizAudioFlutterActivity.f86947y = 0;
        this.f289088n = true;
        this.f289089o = false;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setShowAudioRedDot(boolean z16) {
        ((a4) ((f9) bv4.n0.c(f9.class))).sa(z16);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setWindowKeepScreenOn(boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareCategoryItem(byte[] itemData, long j16) throws NoSuchAlgorithmException {
        String str;
        kotlin.jvm.internal.o.g(itemData, "itemData");
        m2.j("FlutterBizAudioInteractPlugin", "shareCategoryItem shareScene: " + j16, null);
        Activity activity = this.f289082e;
        if (activity == null) {
            return;
        }
        jx from = new jx().parseFrom(itemData);
        str = "";
        if (j16 == 1) {
            lf1.h hVarB = b();
            kotlin.jvm.internal.o.d(from);
            hVarB.getClass();
            String strK = x74.d.k(from);
            m2.j("MicroMsg.BizAudioShareHelper", "shareAlbumToChat categoryId: " + from.c() + ", categoryType: " + from.f241433n + ", coverUrl: %s", strK);
            String strB = hVarB.b(from);
            if (strB == null) {
                return;
            }
            String strSa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).sa(strK != null ? strK : "");
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", strB);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", strSa);
            intent.putExtra("Retr_Msg_thumb_url", strK);
            oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, 1004);
            return;
        }
        if (j16 != 2) {
            if (j16 == 3) {
                lf1.h hVarB2 = b();
                kotlin.jvm.internal.o.d(from);
                hVarB2.getClass();
                qa0.t tVar = (qa0.t) bv4.n0.c(qa0.t.class);
                String strK2 = x74.d.k(from);
                ((s74.m0) tVar).fa(strK2 != null ? strK2 : "", new lf1.b(from, activity, 3, hVarB2));
                return;
            }
            return;
        }
        lf1.h hVarB3 = b();
        kotlin.jvm.internal.o.d(from);
        hVarB3.getClass();
        Intent intent2 = new Intent();
        a96 a96Var = new a96();
        a96Var.f394557d = from.f241433n;
        a96Var.f394558e = x74.d.e(from);
        String strC = from.c();
        if (strC == null) {
            strC = "";
        }
        a96Var.f394559f = strC;
        String url = from.getUrl();
        String url2 = !(url == null || url.length() == 0) ? from.getUrl() : f74.m.f226834b;
        String strK3 = x74.d.k(from);
        if (strK3 == null) {
            strK3 = "";
        }
        if (!(strK3.length() == 0)) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).ma(strK3);
        }
        StringBuilder sb6 = new StringBuilder();
        try {
            if (a96Var.f394557d > 0) {
                sb6.append("<tingCategoryItem>");
                sb6.append("<type>");
                sb6.append(a96Var.f394557d);
                sb6.append("</type>");
                sb6.append("<categoryItem>");
                String str2 = a96Var.f394558e;
                if (str2 == null) {
                    str2 = "";
                }
                sb6.append(str2);
                sb6.append("</categoryItem>");
                sb6.append("<categoryId>");
                String str3 = a96Var.f394559f;
                if (str3 != null) {
                    str = str3;
                }
                sb6.append(str);
                sb6.append("</categoryId>");
                sb6.append("</tingCategoryItem>");
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BizAudioAlbumShareParser", "make content error! %s", e16.getMessage());
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        intent2.putExtra("Ksnsupload_ting_album_share_object_xml", string);
        intent2.putExtra("Ksnsupload_link", url2);
        intent2.putExtra("Ksnsupload_title", from.f());
        intent2.putExtra("Ksnsupload_type", 35);
        intent2.putExtra("need_result", true);
        intent2.putExtra("Ksnsupload_source", 1);
        oq4.l.v(activity, ".plugin.sns.ui.SnsUploadUI", intent2, 1005);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareLyric(byte[] tingItemData, List lyricItems, double d16, double d17, long j16) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kotlin.jvm.internal.o.g(lyricItems, "lyricItems");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareTingChatRoom(byte[] categoryItemData, byte[] bArr, long j16, long j17) {
        kotlin.jvm.internal.o.g(categoryItemData, "categoryItemData");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareTingChatRoomForward(byte[] categoryItemData, byte[] bArr, long j16, String str, long j17) {
        kotlin.jvm.internal.o.g(categoryItemData, "categoryItemData");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareTingItem(byte[] tingItemData, byte[] bArr, byte[] bArr2, long j16) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        m2.j("FlutterBizAudioInteractPlugin", "shareTingItem shareScene: " + j16, null);
        kb0 from = new kb0().parseFrom(tingItemData);
        Activity activity = this.f289082e;
        if (activity == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).j(new n0(j16, this, activity, from, bArr), 200L);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean showAudioRedDot() {
        ((a4) ((f9) bv4.n0.c(f9.class))).getClass();
        return w84.b.f389852a;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void showFansHalfProfile(String username, String nickname, String headImgUrl, byte[] listenBypassBuffer) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(headImgUrl, "headImgUrl");
        kotlin.jvm.internal.o.g(listenBypassBuffer, "listenBypassBuffer");
        Intent intent = new Intent();
        String strE = np2.c.e(a());
        intent.putExtra("IsPoster", true);
        intent.putExtra("feedUser", strE);
        intent.putExtra("Avatar", headImgUrl);
        intent.putExtra("Nickname", nickname);
        intent.putExtra("Username", username);
        intent.putExtra("V5UserName", username);
        intent.putExtra("Action", 1);
        intent.putExtra("listenBypassBuffer", listenBypassBuffer);
        ((f5) bv4.n0.c(f5.class)).getClass();
        xl.f125343a.g(a(), intent, 21);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void showHalfScreenWebView(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Activity activity = this.f289082e;
        if (activity == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(q2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) q2.Sc((q2) mVarC, activity, url, null, new n1(0.6f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097134, null), 4, null)).show();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void startRecognizeSong(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void startRecord(long j16, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        zs4.b.g(new q0(j16, j17, this, callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void startVoiceInput(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void stopRecognizeSong() {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void stopRecord(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        zs4.b.g(new s0(callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void stopVoiceInput() {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void updateCurrentMultiTaskId(String str, boolean z16) {
        w50.i iVar = (w50.i) bv4.n0.c(w50.i.class);
        Context context = this.f289082e;
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        ((w50.j) iVar).da(context);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void updatePersonalizedRecommend(boolean z16) {
        ((z2) ((q8) bv4.n0.c(q8.class))).Ma(Boolean.valueOf(z16), true);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void uploadLocalPhoto(SelectLocalPhotoResult localPhotoResult, di5.l callback) {
        kotlin.jvm.internal.o.g(localPhotoResult, "localPhotoResult");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void uploadRecordFileToCdn(String localFilePath, di5.l callback) {
        kotlin.jvm.internal.o.g(localFilePath, "localFilePath");
        kotlin.jvm.internal.o.g(callback, "callback");
    }
}
