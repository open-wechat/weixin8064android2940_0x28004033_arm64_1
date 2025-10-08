package f74;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.xl;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.plugin.ting.widget.TingChatRoomView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.pigeon.ting.OpenWebPageInfo;
import com.tencent.pigeon.ting.SelectLocalPhotoResult;
import com.tencent.pigeon.ting.ThirdAppInfo;
import com.tencent.pigeon.ting.TingADErrorCode;
import com.tencent.pigeon.ting.TingADResult;
import com.tencent.pigeon.ting.TingBrandContactInfo;
import com.tencent.pigeon.ting.TingFinderContactInfo;
import com.tencent.pigeon.ting.TingLaterListenChannel;
import com.tencent.pigeon.ting.TingMusicBottomSheetUtils;
import com.tencent.pigeon.ting.TingNativeController;
import com.tencent.pigeon.ting.TingPoiInfo;
import com.tencent.pigeon.ting.TingStarItemChangeChannel;
import com.tencent.pigeon.ting.TingStarSnapInfo;
import com.tencent.pigeon.ting.TingUserContactInfo;
import com.tencent.pigeon.ting.UploadLocalPhotoResult;
import gf5.bb0;
import gf5.db0;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import gf5.vz;
import gf5.zz;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import org.json.JSONObject;
import vj.f9;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.q8;
import vj.v8;
import wq4.a96;
import wq4.zg0;
import wq4.zx3;

/* loaded from: classes9.dex */
public final class v2 implements TingNativeController, FlutterPlugin, ActivityAware, PluginRegistry.ActivityResultListener {

    /* renamed from: r */
    public static TingLaterListenChannel f227046r;

    /* renamed from: s */
    public static TingStarItemChangeChannel f227047s;

    /* renamed from: d */
    public Context f227048d;

    /* renamed from: e */
    public Activity f227049e;

    /* renamed from: g */
    public s74.f f227051g;

    /* renamed from: h */
    public EventChannel.EventSink f227052h;

    /* renamed from: i */
    public OrientationEventListener f227053i;

    /* renamed from: n */
    public di5.l f227055n;

    /* renamed from: o */
    public boolean f227056o;

    /* renamed from: p */
    public boolean f227057p;

    /* renamed from: q */
    public boolean f227058q;

    /* renamed from: f */
    public final oh5.g f227050f = oh5.h.a(k2.f226788d);

    /* renamed from: m */
    public final int f227054m = 3004;

    public final Context a() {
        Activity activity = this.f227049e;
        if (activity != null) {
            return activity;
        }
        Context context = this.f227048d;
        if (context != null) {
            return context;
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return context2;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void addOrRevertBlackList(byte[] tingBypassBuffer, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(tingBypassBuffer, "tingBypassBuffer");
        kotlin.jvm.internal.o.g(callback, "callback");
        b94.q4.a(tingBypassBuffer, z16, new b1(callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void addToStar(byte[] listenItemData, long j16, boolean z16, boolean z17, TingStarSnapInfo tingStarSnapInfo, boolean z18) {
        Rect rect;
        Bitmap bitmap;
        Activity activity;
        kotlin.jvm.internal.o.g(listenItemData, "listenItemData");
        try {
            fz from = new fz().parseFrom(listenItemData);
            byte[] buffer = tingStarSnapInfo != null ? tingStarSnapInfo.getBuffer() : null;
            if (tingStarSnapInfo == null || buffer == null) {
                rect = null;
                bitmap = null;
            } else {
                int length = buffer.length;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(length));
                arrayList.add(0);
                arrayList.add(buffer);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/ting/FlutterTingInteractPlugin", "addToStar", "([BJZZLcom/tencent/pigeon/ting/TingStarSnapInfo;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/ting/FlutterTingInteractPlugin", "addToStar", "([BJZZLcom/tencent/pigeon/ting/TingStarSnapInfo;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                Rect rect2 = new Rect();
                Double left = tingStarSnapInfo.getLeft();
                int iDoubleValue = left != null ? (int) left.doubleValue() : 0;
                rect2.left = iDoubleValue;
                Double width = tingStarSnapInfo.getWidth();
                rect2.right = iDoubleValue + (width != null ? (int) width.doubleValue() : 0);
                Double top = tingStarSnapInfo.getTop();
                int iDoubleValue2 = top != null ? (int) top.doubleValue() : 0;
                rect2.top = iDoubleValue2;
                Double height = tingStarSnapInfo.getHeight();
                rect2.bottom = iDoubleValue2 + (height != null ? (int) height.doubleValue() : 0);
                rect = rect2;
                bitmap = bitmapDecodeByteArray;
            }
            r74.l lVar = new r74.l(new r74.m(this.f227049e));
            kotlin.jvm.internal.o.d(from);
            r74.l.c0(lVar, from, z17, z16, rect, bitmap, false, 32, null);
            if (!z18 || (activity = this.f227049e) == null) {
                return;
            }
            activity.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "addToStar Exception=" + e16, null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void allowRotate(boolean z16) {
        TingFlutterActivity tingFlutterActivity;
        if (z16) {
            v4.g("allow rotate", "FlutterTingInteractPlugin");
            Activity activity = this.f227049e;
            tingFlutterActivity = activity instanceof TingFlutterActivity ? (TingFlutterActivity) activity : null;
            if (tingFlutterActivity != null) {
                tingFlutterActivity.setRequestedOrientation(4);
            }
            int i16 = TingFlutterActivity.A;
            TingFlutterActivity.A = 4;
            this.f227058q = true;
            return;
        }
        v4.g("disallow rotate", "FlutterTingInteractPlugin");
        Activity activity2 = this.f227049e;
        tingFlutterActivity = activity2 instanceof TingFlutterActivity ? (TingFlutterActivity) activity2 : null;
        if (tingFlutterActivity != null) {
            tingFlutterActivity.setRequestedOrientation(1);
        }
        int i17 = TingFlutterActivity.A;
        TingFlutterActivity.A = 1;
        this.f227058q = false;
    }

    public final r74.v b() {
        return (r74.v) ((oh5.n) this.f227050f).getValue();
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
        nVar.f2919d = new c1(callback);
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d((FragmentActivity) a(), nVar);
    }

    public final void c(String userName, long j16, long j17, String str, long j18, boolean z16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        v4.g("gotoFinderAccountProfile userName:" + userName + " tabType=" + j16, "FlutterTingInteractPlugin");
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new x1(contextA, j16, j17, userName, str, z16, j18, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean canShowHandOffOpenCommandItem(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        fz fzVarD = new kb0().parseFrom(tingItemData).d();
        if (x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            return ((mx2.i) bv4.n0.c(mx2.i.class)).of() && ((mx2.i) bv4.n0.c(mx2.i.class)).j1() != null;
        }
        com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "canShowHandOffOpenCommandItem not file type", null);
        return false;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void consumeWCCoin(byte[] param, di5.l callback) {
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(callback, "callback");
        db0 from = new db0().parseFrom(param);
        ge4.l lVar = new ge4.l(from.f239278d, (FragmentActivity) a(), new d1(callback), new e1(callback), new f1(callback));
        lVar.f237859g = (from.f239280f[2] ? from.f239279e : com.tencent.mm.protobuf.g.f181695b).g();
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
        new cf4.u(lVar).f();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void containsInStar(List listenId, boolean z16, di5.l callback) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(callback, "callback");
        b94.q4.b((String[]) listenId.toArray(new String[0]), z16, new g1(callback));
    }

    public final void d(String str, String str2, Intent intent) {
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new s2(contextA, str, str2, intent, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean deleteFavBySourceId(String sourceId) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        h1 h1Var = new h1(c0Var);
        ((yz.q) ((zz.u) bv4.n0.c(zz.u.class))).aa(sourceId);
        h1Var.invoke(Boolean.TRUE);
        return c0Var.f292771d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void destroyAndReopenTingMiniProgram(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "destroyAndReopenTingMiniProgram scene: " + j16, null);
        TingFlutterActivity tingFlutterActivity = ((pa0.i3) ((v8) bv4.n0.c(v8.class))).f325980e;
        Boolean boolValueOf = tingFlutterActivity != null ? Boolean.valueOf(tingFlutterActivity.isPaused()) : null;
        pa0.i3 i3Var = (pa0.i3) ((v8) bv4.n0.c(v8.class));
        TingFlutterActivity tingFlutterActivity2 = i3Var.f325980e;
        if (tingFlutterActivity2 != null) {
            tingFlutterActivity2.finish();
        }
        i3Var.ga(null);
        ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).u(new j1(boolValueOf, j16));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void followBrandAccount(String username, boolean z16, long j16, String str, String str2, String str3, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        v4.g("followBrandAccount, username:" + username + "\uff0c scene:" + j16 + ", sceneNote:" + str2 + ", isCancel:" + z16, "FlutterTingInteractPlugin");
        if (z16) {
            ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).getClass();
            ((xt.e) ((yt.m2) bv4.n0.c(yt.m2.class))).aa(bu0.z.b(username), this.f227049e, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(username, true), false);
            return;
        }
        qo4.a aVar = new qo4.a();
        aVar.f338453a = str;
        aVar.f338455c = str2;
        aVar.f338456d = str3;
        aVar.f338459g = false;
        com.tencent.mm.sdk.platformtools.x3.h(new k1(((xp4.p) ((qo4.m1) bv4.n0.c(qo4.m1.class))).aa(a(), username, (int) j16, new l1(callback), aVar)));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void followFinderAccount(String username, boolean z16, byte[] bArr, long j16, String str, di5.l callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArr2 = bArr;
        if (str == null) {
            str = "";
        }
        m1 m1Var = new m1(callback);
        ((s01.f) iVar).getClass();
        u01.e.a(username, z16, bArr2, j16, str, m1Var);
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
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "recycle bitmap:%s", bitmapGa);
        bitmapGa.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        try {
            byteArrayOutputStream.close();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FlutterTingInteractPlugin", e16, "", new Object[0]);
        }
        return ThirdAppInfo.copy$default(thirdAppInfo, null, null, null, byteArray, byteArray, 7, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingBrandContactInfo getBrandContactInfo(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        n1 n1Var = new n1(h0Var);
        ((s01.f) iVar).getClass();
        u01.e.b(username, n1Var);
        return (TingBrandContactInfo) h0Var.f292782d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingUserContactInfo getContactInfo(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        o1 o1Var = new o1(h0Var);
        ((s01.f) iVar).getClass();
        u01.e.c(username, o1Var);
        return (TingUserContactInfo) h0Var.f292782d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public List getContactInfoFromHash(List hashusernames) {
        kotlin.jvm.internal.o.g(hashusernames, "hashusernames");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        String[] hashUsernames = (String[]) hashusernames.toArray(new String[0]);
        p1 p1Var = new p1(h0Var);
        ((s01.f) iVar).getClass();
        kotlin.jvm.internal.o.g(hashUsernames, "hashUsernames");
        u01.e.d(hashUsernames, p1Var);
        return (List) h0Var.f292782d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingFinderContactInfo getFinderAccountInfo() {
        String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(a());
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.s1 s1VarB = b32.h.f11556a.b(strSa);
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
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(callback, "callback");
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        q1 q1Var = new q1(callback);
        ((s01.f) iVar).getClass();
        u01.e.e(userName, q1Var);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public long getIdentityType() {
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        b94.q4.c(new r1(g0Var));
        return g0Var.f292780d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public TingPoiInfo getPoiInfo() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new TingPoiInfo(null, null, null, null, 15, null);
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        s1 s1Var = new s1(h0Var);
        ((s01.f) iVar).getClass();
        u01.e.f(s1Var);
        return (TingPoiInfo) h0Var.f292782d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void getWCCoinBalance(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).b(new t1(callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public String getWxUsername() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        y20.i iVar = (y20.i) bv4.n0.c(y20.i.class);
        u1 u1Var = new u1(h0Var);
        ((s01.f) iVar).getClass();
        String strS = nt0.w1.s();
        u1Var.invoke(strS != null ? strS : "");
        return (String) h0Var.f292782d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToCreateFinderAccount(String str, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f227055n = callback;
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        Context contextA = a();
        if (str == null) {
            str = "";
        }
        ((dz0.w6) f5Var).Ca(contextA, str, this.f227054m);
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
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "goToMusicChatroom", null);
        jx jxVar = new jx();
        jxVar.j(categoryId);
        Activity activity = this.f227049e;
        if (activity != null) {
            h9.a(((k8) ((i9) bv4.n0.c(i9.class))).Ka(), activity, jxVar, null, false, null, 28, null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToProfile(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new v1(userName, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void goToQQMusicPayment(String appId, String mid) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(mid, "mid");
        Context contextA = a();
        iv0.r rVar = new iv0.r();
        rVar.f272620t = appId;
        new k74.a(appId, mid).j().i(new o5(contextA, rVar));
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
        d("webview", ".ui.tools.WebViewUI", intent);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoAppInstallPage(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        String str = kotlin.jvm.internal.o.b("wx5aa333606550dfd5", appId) ? "https://y.qq.com/m/download/index.html?channelId=2005000732" : kotlin.jvm.internal.o.b("wx8dd6ecd81906fd84", appId) ? "https://a.app.qq.com/o/simple.jsp?pkgname=com.netease.cloudmusic" : kotlin.jvm.internal.o.b("wx79f2c4418704b4f8", appId) ? "https://a.app.qq.com/o/simple.jsp?pkgname=com.kugou.android" : kotlin.jvm.internal.o.b("wxc305711a2a7ad71c", appId) ? "https://a.app.qq.com/o/simple.jsp?pkgname=cn.kuwo.player" : "";
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "gotoAppInstallPage appId: " + appId + ", url: %s", str);
        goToWebPage(str, -1L);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoBusinessAccountProfile(String userName, long j16, String str) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (userName.length() == 0) {
            return;
        }
        v4.g("gotoBusinessAccountProfile, userName:" + userName + ", scene:" + j16 + ", sceneNote:" + str, "FlutterTingInteractPlugin");
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new w1(userName, j16, str, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoBusinessArticle(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("forceHideShare", true);
        Intent intentPutExtra = intent.putExtra("convertActivityFromTranslucent", true);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        d("webview", ".ui.tools.WebViewUI", intentPutExtra);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderAccountProfile(String userName, long j16, long j17, String str, long j18) {
        kotlin.jvm.internal.o.g(userName, "userName");
        c(userName, j16, j17, str, j18, false);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderAccountProfileHalfPage(String username, long j16, long j17, String str, long j18) {
        kotlin.jvm.internal.o.g(username, "username");
        c(username, j16, j17, str, j18, true);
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
        v4.e("gotoFinderDetail tid:" + tid + ", nonceId:" + nonceId + ", needGetRelatedList: " + z16 + ", sessionId: " + sessionId + ", startTime:" + j16, "FlutterTingInteractPlugin");
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new y1(contextA, tid, nonceId, z16, sessionId, j16, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderFeed(String tid, String nonceId, String sessionId) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "gotoFinderFeed tid: " + tid + ", nonceId: " + nonceId + ", sessionId: " + sessionId, null);
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new z1(tid, nonceId, contextA, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderLive(String tid, String nonceId) {
        kotlin.jvm.internal.o.g(tid, "tid");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        Context contextA = this.f227049e;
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
        ((v52.f1) e0Var).sa(context, null, zx3Var, true, zg0Var, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoFinderMyProfileAudioTab(TingFinderContactInfo tingFinderContactInfo) {
        if (tingFinderContactInfo == null) {
            v4.g("gotoFinderMyProfileAudioTab contactInfo is null", "FlutterTingInteractPlugin");
            return;
        }
        v4.g("gotoFinderMyProfileAudioTab userName:" + tingFinderContactInfo.getUsername(), "FlutterTingInteractPlugin");
        Context contextA = this.f227049e;
        if (contextA == null) {
            contextA = a();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new a2(contextA, tingFinderContactInfo, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void gotoTingSettingPage() {
        d("setting", ".ui.setting.SettingsMusicUI", new Intent());
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean hasAddedInFavDB(String sourceId) {
        kotlin.jvm.internal.o.g(sourceId, "sourceId");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        b94.q4.d(sourceId, new b2(c0Var));
        return c0Var.f292771d;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void hybridOpenAudioMine() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void inPlayer(boolean z16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0054  */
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
            java.lang.String r1 = "FlutterTingInteractPlugin"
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
        throw new UnsupportedOperationException("Method not decompiled: f74.v2.isAppInstalled(java.lang.String, java.lang.String):boolean");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void launchApplication(String appId, String scheme) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(scheme, "scheme");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "launchApplication appId: " + appId + ", scheme: " + scheme, null);
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(a(), new Intent("android.intent.action.VIEW", Uri.parse(scheme)), ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(a(), appId), 2, new c2(), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FlutterTingInteractPlugin", th6, "launchApplication exception", new Object[0]);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void launchApplicationWithUrl(String appId, String scheme, String url, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(scheme, "scheme");
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "launchApplicationWithUrl appId: " + appId + ", scheme: " + scheme, null);
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(a(), new Intent("android.intent.action.VIEW", Uri.parse(scheme)), ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(a(), appId), 2, new d2(z16, this, appId, url), null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void markPlayTaskInFullScreenPlayerMode() {
        u7 u7Var = (u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        u7Var.M(true);
        u7Var.K(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01f6 A[PHI: r8 r13
  0x01f6: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:208:0x01a4, B:210:0x01e2] A[DONT_GENERATE, DONT_INLINE]
  0x01f6: PHI (r13v3 android.graphics.Bitmap) = (r13v8 android.graphics.Bitmap), (r13v4 android.graphics.Bitmap) binds: [B:208:0x01a4, B:210:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x029d  */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onActivityResult(int r24, int r25, android.content.Intent r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.v2.onActivityResult(int, int, android.content.Intent):boolean");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "onAttachedToActivity", null);
        this.f227049e = binding.getActivity();
        binding.addActivityResultListener(this);
        if (this.f227049e instanceof TingFlutterActivity) {
            allowRotate(this.f227058q);
        }
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262062q);
        e2 e2Var = new e2(this, a());
        this.f227053i = e2Var;
        e2Var.enable();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f227048d = p06.getApplicationContext();
        TingNativeController.Companion companion = TingNativeController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingNativeController.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        BinaryMessenger binaryMessenger2 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger2, "getBinaryMessenger(...)");
        new TingMusicBottomSheetUtils(binaryMessenger2, null, 2, null);
        BinaryMessenger binaryMessenger3 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger3, "getBinaryMessenger(...)");
        f227046r = new TingLaterListenChannel(binaryMessenger3, null, 2, null);
        BinaryMessenger binaryMessenger4 = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger4, "getBinaryMessenger(...)");
        f227047s = new TingStarItemChangeChannel(binaryMessenger4, null, 2, null);
        pa0.q1 q1Var = (pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class));
        q1Var.getClass();
        com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
        b93.d dVar = q1Var.f326052d;
        ((com.tencent.mm.plugin.multitask.p1) l0Var).getClass();
        ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).getClass();
        if (dVar != null) {
            com.tencent.mm.plugin.multitask.i1.f141635x.add(dVar);
        }
        new EventChannel(p06.getBinaryMessenger(), "ting_ugc_voice_input/event").setStreamHandler(new f2(this));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onCommonHalfScreenGoDetailClick(String identifier) {
        kotlin.jvm.internal.o.g(identifier, "identifier");
        if (kotlin.jvm.internal.o.b(identifier, "thumb_like_education")) {
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context contextA = this.f227049e;
            if (contextA == null) {
                contextA = a();
            }
            h9.b(h9VarKa, contextA, vc0.TingScene_FinderDetailPage, null, 0, null, null, 52, null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "onDetachedFromActivity", null);
        this.f227049e = null;
        OrientationEventListener orientationEventListener = this.f227053i;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f227053i = null;
        yb0.x2 x2Var = (yb0.x2) bv4.n0.c(yb0.x2.class);
        if (x2Var != null) {
            ((xb0.h3) x2Var).aa();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f227049e = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        TingNativeController.Companion companion = TingNativeController.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingNativeController.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        pa0.q1 q1Var = (pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class));
        q1Var.getClass();
        com.tencent.mm.plugin.multitask.l0 l0Var = (com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class);
        b93.d dVar = q1Var.f326052d;
        ((com.tencent.mm.plugin.multitask.p1) l0Var).getClass();
        ((com.tencent.mm.plugin.multitask.i1) ((com.tencent.mm.plugin.multitask.j0) bv4.n0.c(com.tencent.mm.plugin.multitask.j0.class))).getClass();
        if (dVar != null) {
            com.tencent.mm.plugin.multitask.i1.f141635x.remove(dVar);
        }
        f227046r = null;
        f227047s = null;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onPlayerAction(byte[] itemData, long j16) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        b94.q4.e(itemData, j16, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onPlayerLike(byte[] itemData, boolean z16) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f227049e = binding.getActivity();
        binding.addActivityResultListener(this);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void onTingCommonEvent(long j16, Map map) {
        String string = map != null ? new JSONObject(map).toString() : "";
        kotlin.jvm.internal.o.d(string);
        b94.q4.f(j16, string, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01b9  */
    @Override // com.tencent.pigeon.ting.TingNativeController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void open3rdAppWithTingItem(java.lang.String r12, byte[] r13, long r14) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.v2.open3rdAppWithTingItem(java.lang.String, byte[], long):void");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openAD(byte[] adSchemeInfo, long j16, di5.l callback) {
        kotlin.jvm.internal.o.g(adSchemeInfo, "adSchemeInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        try {
            zz from = new zz().parseFrom(adSchemeInfo);
            c94.l lVar = c94.l.f21068a;
            kotlin.jvm.internal.o.d(from);
            lVar.b(from, j16, callback, a());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "openAD exp=" + e16, null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new TingADResult(Long.valueOf((long) TingADErrorCode.OPEN_FAIL.ordinal())))));
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openByOtherApp(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kb0 from = new kb0().parseFrom(tingItemData);
        fz fzVarD = from.d();
        if (!x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "openByOtherApp not file type and ignore", null);
            return;
        }
        String filePath = from.d().i().getFilePath();
        if (filePath == null) {
            filePath = "";
        }
        vz vzVarI = from.d().i();
        String str = vzVarI.hasFieldNumber(3) ? vzVarI.f245639f : "";
        String str2 = str != null ? str : "";
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "openByOtherApp filePath: " + filePath + ", fileExt: " + str2 + ", title: " + u4.j(from), null);
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        Activity activity = this.f227049e;
        ((as.a) vVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.f.n(activity, filePath, str2, 8, 2);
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
            bundle.putInt("nextAnimIn", R.anim.e3);
            bundle.putInt("currentAnimOut", R.anim.e1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "gotoLiteApp appId: " + appId + ", liteAppType:" + j16 + ", path: " + path + " query: " + query, null);
        ((pa0.m4) ((k9) bv4.n0.c(k9.class))).Ka(appId);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a(), bundle, true, false, new g2(this));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openWeApp(String appId, String path, long j16, String sceneNote, boolean z16, long j17) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(sceneNote, "sceneNote");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new h2(appId, path, j16, sceneNote, z16, j17, this, null), 3, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void openWebPage(String url, OpenWebPageInfo openInfo) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(openInfo, "openInfo");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("convertActivityFromTranslucent", true);
        intent.putExtra("hide_option_menu", openInfo.getHideOptionMenu());
        d("webview", ".ui.tools.WebViewUI", intent);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void preloadMiniProgram(long j16, long j17) {
        b94.q4.g(j16, j17, null);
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
        if (this.f227049e == null) {
            return;
        }
        jx from = new jx().parseFrom(itemData);
        r74.v vVarB = b();
        kotlin.jvm.internal.o.d(from);
        Activity activity = this.f227049e;
        kotlin.jvm.internal.o.d(activity);
        vVarB.getClass();
        String strC = vVarB.c(from);
        if (strC == null) {
            return;
        }
        lz4.b bVar = new lz4.b();
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strC);
        bVar.o(cVar);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        r74.n nVar = new r74.n(userName, from, strC, activity);
        ds2.t tVar = new ds2.t();
        tVar.f215825a = nVar;
        ds2.a0.D0.getClass();
        tVar.f215827c = ds2.y.f215832a;
        ((b45.b0) a0Var).aa(activity, bVar, userName, tVar);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void quickShareTingItem(byte[] tingItemData, String userName) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kotlin.jvm.internal.o.g(userName, "userName");
        if (this.f227049e == null) {
            return;
        }
        kb0 from = new kb0().parseFrom(tingItemData);
        r74.v vVarB = b();
        kotlin.jvm.internal.o.d(from);
        Activity activity = this.f227049e;
        kotlin.jvm.internal.o.d(activity);
        vVarB.getClass();
        String strF = vVarB.f(from);
        if (strF == null) {
            return;
        }
        lz4.c cVar = new lz4.c();
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(strF);
        cVar.o(cVar2);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        r74.u uVar = new r74.u(userName, from, strF, activity);
        ds2.t tVar = new ds2.t();
        tVar.f215825a = uVar;
        ds2.a0.D0.getClass();
        tVar.f215827c = ds2.y.f215832a;
        ((b45.b0) a0Var).aa(activity, cVar, userName, tVar);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void saveLocalFile(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kb0 from = new kb0().parseFrom(tingItemData);
        fz fzVarD = from.d();
        if (!x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "saveLocalFile not file type and ignore", null);
            return;
        }
        String filePath = from.d().i().getFilePath();
        if (filePath == null) {
            filePath = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "saveLocalFile filePath: " + filePath + ", title: " + u4.j(from), null);
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).da(a(), filePath, new i2(this));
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
        s74.f fVar = new s74.f(new j2(callback), new WeakReference(this.f227049e));
        v4.e("selectPhoto", fVar.f353585c);
        Activity activity = (Activity) fVar.f353584b.get();
        if (activity != null) {
            Intent intent = new Intent();
            ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.g(activity, 10, intent);
        }
        this.f227051g = fVar;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void sendHandOffOpenCommand(byte[] tingItemData) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        fz fzVarD = new kb0().parseFrom(tingItemData).d();
        if (!x74.l.j(fzVarD != null ? fzVarD.f240146e : 0)) {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "sendHandOffOpenCommand not file type", null);
            return;
        }
        HandOff handOffJ1 = ((mx2.i) bv4.n0.c(mx2.i.class)).j1();
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "sendHandOffOpenCommand handOffFile: " + handOffJ1, null);
        if (handOffJ1 != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffJ1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FlutterTingInteractPlugin", "sendHandOffOpenCommand handOffFile null", null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setOnceOrientation(long j16) {
        TingFlutterActivity tingFlutterActivity;
        int i16 = (int) j16;
        if (Integer.valueOf(i16).equals(0)) {
            v4.g("setOnceOrientation 0", "FlutterTingInteractPlugin");
            Activity activity = this.f227049e;
            tingFlutterActivity = activity instanceof TingFlutterActivity ? (TingFlutterActivity) activity : null;
            if (tingFlutterActivity != null) {
                tingFlutterActivity.setRequestedOrientation(1);
            }
            int i17 = TingFlutterActivity.A;
            TingFlutterActivity.A = 1;
            this.f227057p = true;
            this.f227056o = false;
            return;
        }
        if (i16 != 1) {
            v4.f("setOnceOrientation value error", "FlutterTingInteractPlugin");
            return;
        }
        v4.g("setOnceOrientation 0", "FlutterTingInteractPlugin");
        Activity activity2 = this.f227049e;
        tingFlutterActivity = activity2 instanceof TingFlutterActivity ? (TingFlutterActivity) activity2 : null;
        if (tingFlutterActivity != null) {
            tingFlutterActivity.setRequestedOrientation(0);
        }
        int i18 = TingFlutterActivity.A;
        TingFlutterActivity.A = 0;
        this.f227056o = true;
        this.f227057p = false;
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setShowAudioRedDot(boolean z16) {
        ((pa0.a4) ((f9) bv4.n0.c(f9.class))).sa(z16);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void setWindowKeepScreenOn(boolean z16, di5.l callback) {
        Activity activity;
        Window window;
        Window window2;
        kotlin.jvm.internal.o.g(callback, "callback");
        try {
            if (z16) {
                Context contextA = a();
                activity = contextA instanceof Activity ? (Activity) contextA : null;
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    window2.addFlags(128);
                }
            } else {
                Context contextA2 = a();
                activity = contextA2 instanceof Activity ? (Activity) contextA2 : null;
                if (activity != null && (window = activity.getWindow()) != null) {
                    window.clearFlags(128);
                }
            }
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FlutterTingInteractPlugin", e16, "keepScreenOn", new Object[0]);
            Result.Companion companion2 = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        }
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareCategoryItem(byte[] itemData, long j16) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "shareCategoryItem shareScene: " + j16, null);
        Activity activity = this.f227049e;
        if (activity == null) {
            return;
        }
        jx from = new jx().parseFrom(itemData);
        if (j16 == 1) {
            r74.v vVarB = b();
            kotlin.jvm.internal.o.d(from);
            vVarB.getClass();
            String strK = x74.d.k(from);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingShareHelper", "shareAlbumToChat categoryId: " + from.c() + ", categoryType: " + from.f241433n + ", coverUrl: %s", strK);
            String strC = vVarB.c(from);
            if (strC == null) {
                return;
            }
            String strSa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).sa(strK != null ? strK : "");
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", strC);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("ForwardParams_EnableContentClick", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", strSa);
            intent.putExtra("Retr_Msg_thumb_url", strK);
            oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, 1004);
            return;
        }
        if (j16 != 2) {
            if (j16 == 3) {
                r74.v vVarB2 = b();
                kotlin.jvm.internal.o.d(from);
                vVarB2.b(activity, from, 3);
                return;
            }
            return;
        }
        r74.v vVarB3 = b();
        kotlin.jvm.internal.o.d(from);
        vVarB3.getClass();
        Intent intent2 = new Intent();
        a96 a96Var = new a96();
        a96Var.f394557d = from.f241433n;
        a96Var.f394558e = x74.d.e(from);
        String strC2 = from.c();
        if (strC2 == null) {
            strC2 = "";
        }
        a96Var.f394559f = strC2;
        String url = from.getUrl();
        String url2 = !(url == null || url.length() == 0) ? from.getUrl() : m.f226834b;
        String strK2 = x74.d.k(from);
        String str = strK2 != null ? strK2 : "";
        if (!(str.length() == 0)) {
            ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).ma(str);
        }
        intent2.putExtra("Ksnsupload_ting_album_share_object_xml", r74.g.a(a96Var));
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
        Activity activity = this.f227049e;
        if (activity == null) {
            return;
        }
        jx from = new jx().parseFrom(categoryItemData);
        r74.v vVarB = b();
        kotlin.jvm.internal.o.d(from);
        vVarB.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingShareHelper", "shareChatRoomToChat categoryId: " + from.c() + ", categoryType: " + from.f241433n, null);
        String strD = vVarB.d(activity, from, null);
        if (strD == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Retr_Msg_Type", 2);
        intent.putExtra("Retr_Msg_content", strD);
        intent.putExtra("Multi_Retr", true);
        intent.putExtra("Retr_go_to_chattingUI", false);
        intent.putExtra("Retr_show_success_tips", true);
        oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, 1006);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareTingChatRoomForward(byte[] categoryItemData, byte[] bArr, long j16, String str, long j17) {
        kotlin.jvm.internal.o.g(categoryItemData, "categoryItemData");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "shareTingChatRoomForward " + str, null);
        Activity activity = this.f227049e;
        if (activity == null) {
            return;
        }
        jx from = new jx().parseFrom(categoryItemData);
        fz from2 = new fz().parseFrom(bArr);
        r74.v vVarB = b();
        kotlin.jvm.internal.o.d(from);
        vVarB.getClass();
        if (str == null) {
            return;
        }
        Context baseContext = activity.getBaseContext();
        kotlin.jvm.internal.o.f(baseContext, "getBaseContext(...)");
        String strD = vVarB.d(baseContext, from, from2);
        if (strD == null) {
            return;
        }
        qo4.o1 o1Var = (qo4.o1) bv4.n0.c(qo4.o1.class);
        r74.t tVar = new r74.t(str, strD, activity);
        ((xp4.j1) o1Var).getClass();
        xp4.h1 h1Var = new xp4.h1(activity);
        boolean z16 = x8.f182599a;
        rn0.q qVarU = rn0.q.u(strD);
        x74.b bVar = (x74.b) qVarU.x(x74.b.class);
        if (bVar != null) {
            View viewInflate = View.inflate(activity, R.layout.ebi, null);
            TingChatRoomView tingChatRoomView = (TingChatRoomView) viewInflate.findViewById(R.id.u12);
            tingChatRoomView.setContainerBackgroundColor(activity.getResources().getColor(R.color.d));
            String title = qVarU.f347423f;
            kotlin.jvm.internal.o.f(title, "title");
            tingChatRoomView.c(x74.d.d(activity, title, bVar.f421291f, bVar.f421292g));
            h1Var.c(viewInflate);
            h1Var.h(false);
        }
        h1Var.l(str);
        h1Var.g(Boolean.TRUE);
        h1Var.h(false);
        h1Var.j(R.string.ya);
        h1Var.a(tVar);
        h1Var.f425980c.show();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void shareTingItem(byte[] tingItemData, byte[] bArr, byte[] bArr2, long j16) {
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "shareTingItem shareScene: " + j16, null);
        kb0 from = new kb0().parseFrom(tingItemData);
        Activity activity = this.f227049e;
        if (activity == null) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).j(new l2(j16, this, activity, from, bArr), 200L);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public boolean showAudioRedDot() {
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        m2 m2Var = new m2(c0Var);
        ((pa0.a4) ((f9) bv4.n0.c(f9.class))).getClass();
        m2Var.invoke(Boolean.valueOf(w84.b.f389852a));
        return c0Var.f292771d;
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
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        xl.f125343a.g(a(), intent, 21);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void showHalfScreenWebView(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        Activity activity = this.f227049e;
        if (activity == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(yb0.q2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) yb0.q2.Sc((yb0.q2) mVarC, activity, url, null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.6f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097134, null), 4, null)).show();
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void startRecognizeSong(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void startRecord(long j16, long j17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        zs4.b.g(new p2(j16, j17, this, callback));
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
        zs4.b.g(new r2(callback));
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void stopVoiceInput() {
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void updateCurrentMultiTaskId(String str, boolean z16) {
        w50.i iVar = (w50.i) bv4.n0.c(w50.i.class);
        Context context = this.f227049e;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        ((w50.j) iVar).da(context);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void updatePersonalizedRecommend(boolean z16) {
        ((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ma(Boolean.valueOf(z16), true);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void uploadLocalPhoto(SelectLocalPhotoResult localPhotoResult, di5.l callback) {
        kotlin.jvm.internal.o.g(localPhotoResult, "localPhotoResult");
        kotlin.jvm.internal.o.g(callback, "callback");
        String path = localPhotoResult.getPath();
        if (path == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(new UploadLocalPhotoResult(-1L, "empty image path", null, 4, null))));
            return;
        }
        s74.j jVar = new s74.j(new t2(callback));
        v4.g("uploadImage path:".concat(path), jVar.f353611b);
        dm.l lVar = new dm.l();
        lVar.field_fileType = 20303;
        lVar.field_appType = CdnLogic.kAppTypeTingImage;
        lVar.f214951h = 3;
        lVar.field_mediaId = path;
        lVar.field_fullpath = com.tencent.mm.vfs.w6.i(path, false);
        ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).getClass();
        hu0.v vVarCa = hu0.c3.Ca();
        us4.i.c(new LifecycleScope("ImageUploadTask", null, 0, 6, null), null, new s74.i(vVarCa != null ? vVarCa.T3(lVar) : null, jVar, null), 1, null);
    }

    @Override // com.tencent.pigeon.ting.TingNativeController
    public void uploadRecordFileToCdn(String localFilePath, di5.l callback) {
        kotlin.jvm.internal.o.g(localFilePath, "localFilePath");
        kotlin.jvm.internal.o.g(callback, "callback");
        b94.q4.h(localFilePath, new u2(callback));
    }
}
