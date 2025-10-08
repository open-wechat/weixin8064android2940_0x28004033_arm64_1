package com.tencent.mm.plugin.lite.media.album;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.f;
import androidx.lifecycle.y;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.cache.ArtistCacheManager;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.lite.config.LiteAppConfigMgr;
import com.tencent.mm.sdk.platformtools.m2;
import ft2.d;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import gl.d4;
import gt2.n;
import h70.j;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.plugin.platform.PlatformView;
import j03.p;
import j03.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import k70.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y10.i0;
import yt4.e1;
import yt4.g0;
import yt4.n0;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BE\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/plugin/lite/media/album/LiteAppAlbumView;", "Lio/flutter/plugin/platform/PlatformView;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;", "Landroidx/lifecycle/f;", "Lj03/z;", "Landroid/content/Context;", "context", "", d4.COL_ID, "", "", "", "creationParams", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "binding", "<init>", "(Landroid/content/Context;ILjava/util/Map;Lio/flutter/plugin/common/MethodChannel;Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LiteAppAlbumView implements PlatformView, MethodChannel.MethodCallHandler, PluginRegistry.RequestPermissionsResultListener, f, z {

    /* renamed from: d */
    public final ViewGroup f135494d;

    /* renamed from: e */
    public final Context f135495e;

    /* renamed from: f */
    public final MethodChannel f135496f;

    /* renamed from: g */
    public p f135497g;

    /* renamed from: h */
    public final ActivityPluginBinding f135498h;

    /* renamed from: i */
    public final Activity f135499i;

    /* renamed from: m */
    public String f135500m;

    /* renamed from: n */
    public boolean f135501n;

    /* renamed from: o */
    public String f135502o;

    /* renamed from: p */
    public int f135503p;

    /* renamed from: q */
    public int f135504q;

    /* renamed from: r */
    public int f135505r;

    /* renamed from: s */
    public String f135506s;

    /* renamed from: t */
    public int f135507t;

    public LiteAppAlbumView(Context context, int i16, Map<String, ? extends Object> map, MethodChannel methodChannel, ActivityPluginBinding activityPluginBinding) throws Resources.NotFoundException {
        String str;
        o.g(context, "context");
        this.f135500m = "single";
        this.f135502o = "";
        this.f135504q = 3;
        this.f135505r = 3;
        this.f135506s = "disable";
        this.f135507t = 9;
        m2.j("MicroMsg.LiteAppAlbumView", "init params:" + map, null);
        this.f135495e = context;
        this.f135496f = methodChannel;
        this.f135498h = activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.addRequestPermissionsResultListener(this);
        }
        Activity activity = activityPluginBinding != null ? activityPluginBinding.getActivity() : null;
        this.f135499i = activity;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e9e, (ViewGroup) null);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f135494d = (ViewGroup) viewInflate;
        if (activity == null) {
            m2.e("MicroMsg.LiteAppAlbumView", "mActivity is null!", null);
            return;
        }
        m2.j("MicroMsg.LiteAppAlbumView", "mActivity is not null!", null);
        this.f135497g = new p(context, activity, this);
        if (map != null) {
            m2.j("MicroMsg.LiteAppAlbumView", "getConfig:" + map, null);
            if (map.containsKey("mode")) {
                this.f135500m = String.valueOf(map.get("mode"));
            }
            if (map.containsKey("type")) {
                this.f135504q = a(String.valueOf(map.get("type")));
            }
            if (map.containsKey("countLimit")) {
                this.f135507t = Integer.parseInt(String.valueOf(map.get("countLimit")));
            }
            if (map.containsKey("albumId")) {
                String.valueOf(map.get("albumId"));
            }
            if (map.containsKey("appId")) {
                this.f135502o = String.valueOf(map.get("appId"));
            }
            if (map.containsKey("showType")) {
                Object obj = map.get("showType");
                String str2 = obj instanceof String ? (String) obj : null;
                this.f135505r = a(str2 == null ? FlattProperty.PROC_ALL : str2);
            }
            if (map.containsKey("preview")) {
                this.f135506s = String.valueOf(map.get("preview"));
            }
            if (map.containsKey("livePhoto")) {
                this.f135501n = Boolean.parseBoolean(String.valueOf(map.get("livePhoto")));
            }
        }
        p pVar = this.f135497g;
        o.d(pVar);
        pVar.setQueryMode(this.f135500m);
        p pVar2 = this.f135497g;
        o.d(pVar2);
        pVar2.setSelectLimitCount(this.f135507t);
        p pVar3 = this.f135497g;
        o.d(pVar3);
        pVar3.setQueryType(this.f135504q);
        p pVar4 = this.f135497g;
        o.d(pVar4);
        pVar4.setShowType(this.f135505r);
        p pVar5 = this.f135497g;
        o.d(pVar5);
        pVar5.setPreview(this.f135506s);
        p pVar6 = this.f135497g;
        o.d(pVar6);
        pVar6.setLivePhoto(this.f135501n);
        m2.j("MicroMsg.LiteAppAlbumView", "appid:%s", this.f135502o);
        try {
            str = LiteAppConfigMgr.getInstance().getConfigModel(this.f135502o).systemPermission.businessScene;
        } catch (NumberFormatException unused) {
        }
        int i17 = str != null ? Integer.parseInt(str) : 0;
        this.f135503p = i17;
        p pVar7 = this.f135497g;
        o.d(pVar7);
        pVar7.setBusiness(this.f135503p);
        ((e1) ((n0) bv4.n0.c(n0.class))).Ta(g0.R);
        p pVar8 = this.f135497g;
        o.d(pVar8);
        pVar8.k();
        this.f135494d.addView(this.f135497g, -1, -1);
        Activity activity2 = this.f135499i;
        if (activity2 instanceof ComponentActivity) {
            m2.j("MicroMsg.LiteAppAlbumView", "mActivity is ComponentActivity", null);
            o.e(activity2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            ((ComponentActivity) activity2).getLifecycle().a(this);
        } else {
            m2.e("MicroMsg.LiteAppAlbumView", "mActivity is not ComponentActivity", null);
        }
        MethodChannel methodChannel2 = this.f135496f;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(this);
        }
    }

    public final int a(String str) {
        if (o.b(str, "image")) {
            return 1;
        }
        return o.b(str, "video") ? 2 : 3;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        m2.j("MicroMsg.LiteAppAlbumView", "dispose", null);
        ((e1) ((n0) bv4.n0.c(n0.class))).cb(g0.R);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f135494d;
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onCreate(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onCreate", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onCreate, %s.", pVar.f275343f);
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onDestroy(y owner) {
        n nVar;
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onDestroy", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onDestroy, %s.", pVar.f275343f);
            i0 i0Var = pVar.D;
            if (i0Var != null && (nVar = ((d) i0Var).f233380h) != null) {
                nVar.a();
            }
            ((e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
            m2.j("MicroMsg.MMPhotoEditorImpl", "cleanAllCache: ", null);
            ArtistCacheManager.a().b();
            ((q0) ((h1) bv4.n0.c(h1.class))).getClass();
            HashSet hashSetH = p0.h();
            o.f(hashSetH, "getEditedMediaItemSet(...)");
            hashSetH.clear();
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewAttached(View view) {
        o.g(view, "view");
        m2.j("MicroMsg.LiteAppAlbumView", "onFlutterViewAttached", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewDetached() {
        m2.j("MicroMsg.LiteAppAlbumView", "onFlutterViewDetached", null);
        this.f135497g = null;
        MethodChannel methodChannel = this.f135496f;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionLocked() {
        m2.j("MicroMsg.LiteAppAlbumView", "onInputConnectionLocked", null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onInputConnectionUnlocked() {
        m2.j("MicroMsg.LiteAppAlbumView", "onInputConnectionUnlocked", null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        ArrayList<String> arrayList;
        String str;
        o.g(methodCall, "methodCall");
        o.g(result, "result");
        String str2 = methodCall.method;
        Map map = (Map) methodCall.arguments;
        if (o.b(str2, "updatePhotoAlbum")) {
            Object obj = map != null ? map.get("albumId") : null;
            String str3 = obj instanceof String ? (String) obj : null;
            if (str3 == null) {
                str3 = "";
            }
            m2.j("MicroMsg.LiteAppAlbumView", "updatePhotoAlbum albumId:%s", str3);
            p pVar = this.f135497g;
            if (pVar != null) {
                String str4 = new String(Base64.decode(str3, 0));
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "decode String:%s", str4);
                GalleryItem$AlbumItem galleryItem$AlbumItem = pVar.E;
                if (galleryItem$AlbumItem.f130031g != null) {
                    str = pVar.E.f130028d + "|" + pVar.E.f130031g;
                } else {
                    str = galleryItem$AlbumItem.f130028d;
                }
                if (str4.equals(str)) {
                    m2.j("MicroMsg.LiteAppAlbumViewImpl", "selectAlbum string:%s == %s", str4, pVar.E.f130028d + "|" + pVar.E.f130031g);
                    return;
                }
                String[] strArrSplit = str4.split("\\|", 2);
                String str5 = strArrSplit[0];
                String str6 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "encodedID:%s selectAlbum:%s albumName:%s bucketId:%s", str3, str4, str5, str6);
                ((d) pVar.D).c(str5, Boolean.TRUE, str6);
                return;
            }
            return;
        }
        if (o.b(str2, "updateCountLimit")) {
            Object obj2 = map != null ? map.get("countLimit") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue = num != null ? num.intValue() : 9;
            this.f135507t = iIntValue;
            m2.j("MicroMsg.LiteAppAlbumView", "updateCountLimit countLimit:%s", Integer.valueOf(iIntValue));
            p pVar2 = this.f135497g;
            if (pVar2 != null) {
                pVar2.setSelectLimitCount(this.f135507t);
                return;
            }
            return;
        }
        boolean zB = o.b(str2, "updateType");
        String str7 = FlattProperty.PROC_ALL;
        if (zB) {
            Object obj3 = map != null ? map.get("type") : null;
            String str8 = obj3 instanceof String ? (String) obj3 : null;
            if (str8 != null) {
                str7 = str8;
            }
            int iA = a(str7);
            this.f135504q = iA;
            m2.j("MicroMsg.LiteAppAlbumView", "updateType type:%s", Integer.valueOf(iA));
            p pVar3 = this.f135497g;
            if (pVar3 != null) {
                pVar3.setQueryType(this.f135504q);
                return;
            }
            return;
        }
        if (o.b(str2, "updateShowType")) {
            Object obj4 = map != null ? map.get("showType") : null;
            String str9 = obj4 instanceof String ? (String) obj4 : null;
            if (str9 != null) {
                str7 = str9;
            }
            int iA2 = a(str7);
            this.f135505r = iA2;
            m2.j("MicroMsg.LiteAppAlbumView", "updateShowType showType:%s", Integer.valueOf(iA2));
            p pVar4 = this.f135497g;
            if (pVar4 != null) {
                pVar4.setShowType(this.f135505r);
                return;
            }
            return;
        }
        if (o.b(str2, "updateMode")) {
            Object obj5 = map != null ? map.get("mode") : null;
            String str10 = obj5 instanceof String ? (String) obj5 : null;
            if (str10 == null) {
                str10 = "single";
            }
            this.f135500m = str10;
            m2.j("MicroMsg.LiteAppAlbumView", "updateMode mode:%s", str10);
            p pVar5 = this.f135497g;
            if (pVar5 != null) {
                pVar5.setQueryMode(this.f135500m);
                return;
            }
            return;
        }
        if (o.b(str2, "updateSelectedIds")) {
            if ((map != null ? map.get("selectedIds") : null) instanceof ArrayList) {
                Object obj6 = map.get("selectedIds");
                arrayList = obj6 instanceof ArrayList ? (ArrayList) obj6 : null;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
            } else {
                arrayList = new ArrayList<>();
            }
            m2.j("MicroMsg.LiteAppAlbumView", "updateSelectedIds selectedIds:%s", arrayList);
            p pVar6 = this.f135497g;
            if (pVar6 != null) {
                pVar6.setSelectedIds(arrayList);
                return;
            }
            return;
        }
        if (o.b(str2, "updateLivePhoto")) {
            Object obj7 = map != null ? map.get("livePhoto") : null;
            Boolean bool = obj7 instanceof Boolean ? (Boolean) obj7 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            this.f135501n = zBooleanValue;
            m2.j("MicroMsg.LiteAppAlbumView", "updateLivePhoto livePhoto:%b", Boolean.valueOf(zBooleanValue));
            p pVar7 = this.f135497g;
            if (pVar7 != null) {
                pVar7.setLivePhoto(this.f135501n);
            }
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onPause(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onPause", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "on onPause, %s.", pVar.f275343f);
        }
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        if (this.f135497g == null) {
            m2.j("MicroMsg.LiteAppAlbumView", "liteAppAlbumViewImpl is null", null);
            return true;
        }
        m2.j("MicroMsg.LiteAppAlbumView", "liteAppAlbumViewImpl onRequestPermissionsResult!", null);
        p pVar = this.f135497g;
        o.d(pVar);
        if (grantResults.length <= 0) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return true;
        }
        m2.j("MicroMsg.LiteAppAlbumViewImpl", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(grantResults[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 145) {
            return true;
        }
        if (grantResults[0] == 0) {
            pVar.e();
        } else {
            j jVar = (j) bv4.n0.c(j.class);
            Context context = pVar.getContext();
            ((g70.f) jVar).getClass();
            if (yn.e.b(context)) {
                m2.j("MicroMsg.LiteAppAlbumViewImpl", "onRequestPermissionsResult: still show part", null);
            } else {
                pVar.p(Boolean.TRUE);
            }
        }
        pVar.b();
        return true;
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onResume(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onResume", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            Object[] objArr = new Object[4];
            objArr[0] = pVar.f275343f;
            objArr[1] = Boolean.valueOf(pVar.f275344g);
            j jVar = (j) bv4.n0.c(j.class);
            Context context = pVar.getContext();
            ((g70.f) jVar).getClass();
            objArr[2] = Boolean.valueOf(yn.e.b(context));
            objArr[3] = Boolean.valueOf(pVar.f275351q.getVisibility() == 0);
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onResume, %s. %b %b %b", objArr);
            j jVar2 = (j) bv4.n0.c(j.class);
            Context context2 = pVar.getContext();
            ((g70.f) jVar2).getClass();
            if (!yn.e.b(context2) && pVar.f275344g) {
                pVar.e();
                pVar.f275344g = false;
            } else if (pVar.f275351q.getVisibility() == 0) {
                pVar.e();
            }
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onStart(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onStart", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onStart, %s.", pVar.f275343f);
        }
    }

    @Override // androidx.lifecycle.f, androidx.lifecycle.h
    public void onStop(y owner) {
        o.g(owner, "owner");
        m2.j("MicroMsg.LiteAppAlbumView", "onStop", null);
        p pVar = this.f135497g;
        if (pVar != null) {
            m2.j("MicroMsg.LiteAppAlbumViewImpl", "onStop, %s.", pVar.f275343f);
            ((q0) ((h1) bv4.n0.c(h1.class))).getClass();
            p0.g().c();
            ((q0) ((h1) bv4.n0.c(h1.class))).getClass();
            p0.g().b();
        }
    }
}
