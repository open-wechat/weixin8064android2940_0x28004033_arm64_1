package lk0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.WindowInsets;
import b43.x0;
import bv4.n0;
import com.tencent.mm.flutter.plugin.proto.e0;
import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizApiResponse;
import com.tencent.pigeon.flutter_magic_brush.MagicSclBizFlutterApi;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import ph5.b1;
import pk0.f0;
import pk0.j0;
import pk0.k0;
import tk0.l0;

/* loaded from: classes8.dex */
public abstract class a0 implements FlutterPlugin, j, pk0.g, ActivityAware {

    /* renamed from: d */
    public final p f298527d;

    /* renamed from: e */
    public final HashMap f298528e;

    /* renamed from: f */
    public MagicSclBizFlutterApi f298529f;

    /* renamed from: g */
    public boolean f298530g;

    /* renamed from: h */
    public final LinkedList f298531h;

    /* renamed from: i */
    public final HashMap f298532i;

    /* renamed from: m */
    public final HashSet f298533m;

    /* renamed from: n */
    public final HashSet f298534n;

    /* renamed from: o */
    public WeakReference f298535o;

    /* renamed from: p */
    public final Map f298536p;

    public a0(p mbPlugin) {
        kotlin.jvm.internal.o.g(mbPlugin, "mbPlugin");
        this.f298527d = mbPlugin;
        this.f298528e = new HashMap();
        this.f298531h = new LinkedList();
        this.f298532i = new HashMap();
        this.f298533m = new HashSet();
        this.f298534n = new HashSet();
        this.f298536p = b1.d(new oh5.l("testOk", new q(this)));
    }

    public abstract void a(nk0.x xVar);

    public void attachFrameSet(String rootId, String frameSetId, String extra) {
        nk0.x xVarN;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        kotlin.jvm.internal.o.g(extra, "extra");
        j0 j0VarN = n();
        if (j0VarN == null || (xVarN = j0VarN.N(frameSetId)) == null) {
            return;
        }
        xVarN.a();
    }

    public f0 b(String path, String query) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        j0 j0VarN = n();
        if (j0VarN != null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            return j0VarN.G(this, context, j0VarN.L(), path, query, true);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "request frameSetRoot but biz not start yet", null);
        return null;
    }

    public void c(String rootId) {
        kotlin.jvm.internal.o.g(rootId, "rootId");
        this.f298528e.remove(rootId);
        j0 j0VarN = n();
        if (j0VarN != null) {
            j0VarN.c0(rootId);
        }
    }

    public abstract Map d();

    public final nk0.x e(String str, String str2, int i16) throws Throwable {
        WeakReference weakReference;
        Activity activity;
        oh5.l lVar;
        nk0.x xVar;
        Rect rect;
        Rect rect2;
        boolean z16;
        Rect rect3;
        Rect rect4;
        WindowInsets windowInsets;
        HashMap map;
        int iIntValue;
        f0 f0Var = (f0) this.f298528e.get(str);
        if (f0Var == null) {
            return null;
        }
        oh5.l lVarD = f0Var.d(str2);
        nk0.x xVar2 = (nk0.x) lVarD.f319907d;
        if (((Boolean) lVarD.f319908e).booleanValue() && i16 != 0) {
            xVar2.f312509p = i16;
        }
        if (xVar2.f312509p == 0) {
            com.tencent.mm.flutter.plugin.proto.i builder = com.tencent.mm.flutter.plugin.proto.j.f63999o.toBuilder();
            j0 j0VarN = n();
            Integer numValueOf = j0VarN != null ? Integer.valueOf(j0VarN.C(new ak0.d(builder, new WeakReference(this)))) : null;
            int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
            builder.f63991d |= 1;
            builder.f63992e = iIntValue2;
            builder.onChanged();
            xVar2.f312509p = numValueOf != null ? numValueOf.intValue() : 0;
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "this.viewId is changed to " + numValueOf + ", name:" + str2, null);
        } else {
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "this.viewId is " + xVar2.f312509p + ",so no addCustomView, name:" + str2, null);
        }
        x0 x0Var = x0.f11923a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i17 = x0Var.a(context).x;
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        int i18 = x0Var.a(context2).y;
        if (i17 > i18) {
            i17 = i18;
        }
        int iA = dk0.b.a(Integer.valueOf(i17));
        WeakReference weakReference2 = this.f298535o;
        if (weakReference2 == null || (activity = (Activity) weakReference2.get()) == null) {
            el0.b bVar = el0.b.f221964a;
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mActivities");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(objInvoke);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.util.ArrayMap<kotlin.Any, kotlin.Any>");
                ArrayMap arrayMap = (ArrayMap) obj;
                if (arrayMap.size() >= 1) {
                    for (Object obj2 : arrayMap.values()) {
                        Class<?> cls2 = obj2.getClass();
                        Field declaredField2 = cls2.getDeclaredField("paused");
                        declaredField2.setAccessible(true);
                        if (!declaredField2.getBoolean(obj2)) {
                            Field declaredField3 = cls2.getDeclaredField(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                            declaredField3.setAccessible(true);
                            Object obj3 = declaredField3.get(obj2);
                            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.app.Activity");
                            weakReference = new WeakReference((Activity) obj3);
                            break;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            weakReference = null;
            activity = weakReference != null ? (Activity) weakReference.get() : null;
        }
        el0.b bVar2 = el0.b.f221964a;
        if (activity == null) {
            map = new HashMap();
            lVar = lVarD;
            xVar = xVar2;
        } else {
            x0 x0Var2 = x0.f11923a;
            Context context3 = a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            Point pointA = x0Var2.a(context3);
            int i19 = pointA.x;
            int i26 = pointA.y;
            HashMap map2 = new HashMap();
            SparseArray sparseArray = yq.u.f438429a;
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            int i27 = displayMetrics.widthPixels;
            int i28 = displayMetrics.heightPixels;
            synchronized (yq.u.class) {
                try {
                    int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
                    SparseArray sparseArray2 = yq.u.f438430b;
                    if (sparseArray2.get(rotation) != null) {
                        rect2 = (Rect) sparseArray2.get(rotation);
                        lVar = lVarD;
                        xVar = xVar2;
                    } else if (activity.getWindow() == null) {
                        lVar = lVarD;
                        xVar = xVar2;
                        rect2 = null;
                    } else {
                        try {
                            if (yq.u.e(activity, true)) {
                                if (Build.VERSION.SDK_INT < 28 || (windowInsets = (WindowInsets) yq.u.f438429a.get(rotation)) == null || windowInsets.getDisplayCutout() == null) {
                                    lVar = lVarD;
                                    xVar = xVar2;
                                    z16 = false;
                                    rect3 = null;
                                } else {
                                    lVar = lVarD;
                                    xVar = xVar2;
                                    rect3 = new Rect(windowInsets.getDisplayCutout().getSafeInsetLeft(), windowInsets.getDisplayCutout().getSafeInsetTop(), i27 - windowInsets.getDisplayCutout().getSafeInsetRight(), i28 - windowInsets.getDisplayCutout().getSafeInsetBottom());
                                    z16 = true;
                                }
                                if (z16) {
                                    rect2 = rect3;
                                } else {
                                    int iB = yq.u.b(activity);
                                    if (rotation == 0) {
                                        rect4 = new Rect(0, iB, i27, i28);
                                    } else if (rotation == 1) {
                                        rect4 = new Rect(iB, 0, i27, i28);
                                    } else if (rotation == 2) {
                                        rect4 = new Rect(0, 0, i27, i28 - iB);
                                    } else if (rotation != 3) {
                                        rect = new Rect(0, 0, i27, i28);
                                    } else {
                                        rect4 = new Rect(0, 0, i27 - iB, i28);
                                    }
                                    rect2 = rect4;
                                }
                                sparseArray2.put(rotation, rect2);
                            } else {
                                lVar = lVarD;
                                xVar = xVar2;
                                rect = new Rect(0, 0, i27, i28);
                            }
                            rect2 = rect;
                            sparseArray2.put(rotation, rect2);
                        } catch (Throwable th6) {
                            th = th6;
                            throw th;
                        }
                    }
                    if (rect2 != null) {
                        int iB2 = fi5.d.b(rect2.left / bVar2.a());
                        int iB3 = fi5.d.b(rect2.top / bVar2.a());
                        int i29 = rect2.right;
                        if (i29 <= i19) {
                            i19 = i29;
                        }
                        int iB4 = fi5.d.b(i19 / bVar2.a());
                        int i36 = rect2.bottom;
                        if (i36 <= i26) {
                            i26 = i36;
                        }
                        int iB5 = fi5.d.b(i26 / bVar2.a());
                        map2.put("left", Integer.valueOf(iB2));
                        map2.put("top", Integer.valueOf(iB3));
                        map2.put("right", Integer.valueOf(iB4));
                        map2.put("bottom", Integer.valueOf(iB5));
                        map2.put("width", Integer.valueOf(iB4 - iB2));
                        map2.put("height", Integer.valueOf(iB5 - iB3));
                    }
                    map = map2;
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        }
        if (map.get("width") == null || map.get("height") == null) {
            iIntValue = iA;
        } else {
            Object obj4 = map.get("width");
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) obj4).intValue();
            Object obj5 = map.get("height");
            kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue3 = ((Integer) obj5).intValue();
            if (iIntValue > iIntValue3) {
                iIntValue = iIntValue3;
            }
        }
        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "width:" + iA + " safeWidth:" + iIntValue, null);
        nk0.x xVar3 = xVar;
        xVar3.f312499f = iIntValue;
        if (((Boolean) lVar.f319908e).booleanValue()) {
            m(xVar3);
        }
        return xVar3;
    }

    public void f(String rootId, String name, String data, MagicSclBrandReporter$PreloadScene preloadScene, String str, di5.l callback) throws Throwable {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        kotlin.jvm.internal.o.g(rootId, "rootId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(preloadScene, "preloadScene");
        kotlin.jvm.internal.o.g(callback, "callback");
        f0 f0Var3 = (f0) this.f298528e.get(rootId);
        if (f0Var3 != null) {
            nk0.x xVarE = e(rootId, name, 0);
            if (xVarE != null) {
                m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "initFrameSet " + rootId + ' ' + name + ' ' + preloadScene + ' ' + str + ' ' + xVarE, null);
                if (xVarE.f312507n || xVarE.f312506m) {
                    m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "preLayout existed " + xVarE, null);
                    callback.invoke(Double.valueOf((double) dk0.b.b(Integer.valueOf(xVarE.f312500g))));
                    return;
                }
                m2.j("MicroMsg.MagicSclFrameSet.SCL", "preloadScene from " + xVarE.f312504k + " to " + preloadScene + ", " + xVarE, null);
                xVarE.f312504k = preloadScene;
                l0 l0Var = l0.f365117a;
                String frameSetId = xVarE.f312495b;
                synchronized (l0Var) {
                    kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
                    tk0.j0 j0VarA = l0Var.a(frameSetId);
                    j0VarA.f365111a = System.currentTimeMillis();
                    m2.j("MicroMsg.MagicSclBrandReporter", "markInitTime " + frameSetId + ' ' + j0VarA.f365111a, null);
                }
                xVarE.f312501h = new s(xVarE, callback, this);
                f0Var3.a(data, str);
                xVarE.d();
                f0Var2 = oh5.f0.f319900a;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                callback.invoke(null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "frameSetRoot for " + rootId + " not found! " + name, null);
            callback.invoke(null);
        }
    }

    public final void g(String apiName, byte[] bArr, di5.l lVar) {
        kotlin.jvm.internal.o.g(apiName, "apiName");
        j0 j0VarN = n();
        if (j0VarN != null) {
            MagicSclBizFlutterApi magicSclBizFlutterApi = this.f298529f;
            oh5.f0 f0Var = oh5.f0.f319900a;
            if (magicSclBizFlutterApi != null) {
                magicSclBizFlutterApi.invoke(j0VarN.L(), apiName, bArr, new t(lVar, this));
            } else {
                m2.s("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "invoke " + apiName + " failed because no flutter Api", null);
                if (lVar != null) {
                    lVar.invoke(new MagicSclBizApiResponse(4097, "no flutter Api", null, 4, null));
                } else {
                    f0Var = null;
                }
            }
            if (f0Var != null) {
                return;
            }
        }
        m2.s("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "invoke " + apiName + " failed because no biz", null);
        if (lVar != null) {
            lVar.invoke(new MagicSclBizApiResponse(4098, "no biz", null, 4, null));
        }
    }

    public final boolean h(k0 k0Var) {
        if (k0Var.f327905b.length() > 0) {
            nk0.x xVarDa = ((nk0.z) ((ok0.r) n0.c(ok0.r.class))).da(k0Var.f327905b);
            if (xVarDa != null && xVarDa.f312506m) {
                return true;
            }
        }
        return false;
    }

    public final MagicSclBizApiResponse i(byte[] bArr) {
        return new MagicSclBizApiResponse(0L, "", bArr);
    }

    public final void j(k0 k0Var) {
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry;
        nk0.x xVarM;
        CopyOnWriteArraySet copyOnWriteArraySet;
        synchronized (this.f298533m) {
            if (this.f298533m.contains(k0Var.f327905b)) {
                m2.s("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "canvas destroyed before created!", null);
                j0 j0VarN = n();
                if (j0VarN != null && (xVarM = j0VarN.M(k0Var.f327904a)) != null && (copyOnWriteArraySet = xVarM.f312498e) != null) {
                    copyOnWriteArraySet.remove(Integer.valueOf(k0Var.f327904a));
                }
                k0Var.f327905b = "";
            } else {
                if ((k0Var.f327905b.length() > 0) && k0Var.f327917n) {
                    p pVar = this.f298527d;
                    String viewId = k0Var.b();
                    pVar.getClass();
                    kotlin.jvm.internal.o.g(viewId, "viewId");
                    k kVar = (k) pVar.f298565h.remove(viewId);
                    if (kVar != null && (surfaceTextureEntry = kVar.f298552c) != null) {
                        surfaceTextureEntry.release();
                    }
                    m2.j("MagicBrushFlutterPlugin.SCL", "remove viewId: ".concat(viewId), null);
                    k0Var.f327917n = false;
                } else {
                    m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "canvas not created or not having frameset id: " + k0Var.f327905b + ", created: " + k0Var.f327917n, null);
                }
            }
        }
    }

    public void k(k0 sclCanvas) {
        kotlin.jvm.internal.o.g(sclCanvas, "sclCanvas");
        synchronized (this.f298533m) {
            StringBuilder sb6 = new StringBuilder("try notifyFlutterCanvasViewCreated ");
            sb6.append(sclCanvas);
            sb6.append(", and is created? ");
            sb6.append(((nk0.z) ((ok0.r) n0.c(ok0.r.class))).da(sclCanvas.f327905b) != null);
            m2.o("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", sb6.toString(), new Object[0]);
            if (!h(sclCanvas)) {
                m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "frame set not created. pending create " + sclCanvas, null);
                this.f298533m.add(sclCanvas.f327905b);
                sclCanvas.f327918o = true;
            } else if (sclCanvas.f327911h == null) {
                m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "not provide external view when notify! " + sclCanvas, null);
            } else if (sclCanvas.f327917n) {
                m2.e("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "scl canvas already created!!", null);
            } else {
                sclCanvas.f327917n = true;
                p pVar = this.f298527d;
                String str = sclCanvas.f327905b;
                String strB = sclCanvas.b();
                c43.g gVar = sclCanvas.f327911h;
                kotlin.jvm.internal.o.d(gVar);
                pVar.b(str, strB, gVar);
                this.f298533m.remove(sclCanvas.f327905b);
            }
        }
    }

    public void l(int i16, c43.g view, int i17, int i18, int i19, int i26) {
        oh5.f0 f0Var;
        pk0.l0 l0Var;
        k0 k0VarA;
        kotlin.jvm.internal.o.g(view, "view");
        m2.o("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onCanvasViewLayout id[" + i16 + "] " + i17 + ' ' + i18 + ' ' + i19 + ' ' + i26, new Object[0]);
        j0 j0VarN = n();
        if (j0VarN == null || (l0Var = j0VarN.f327890m) == null || (k0VarA = l0Var.a(i16)) == null) {
            f0Var = null;
        } else {
            k0VarA.f327911h = view;
            k0VarA.f327906c = i17;
            k0VarA.f327907d = i18;
            k0VarA.f327908e = i19;
            k0VarA.f327909f = i26;
            k0VarA.a();
            if (k0VarA.f327905b.length() > 0) {
                synchronized (this.f298533m) {
                    if (h(k0VarA)) {
                        this.f298527d.c(k0VarA.b(), i17, i18, i19, i26);
                    } else {
                        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "frame set not created. pending layout " + k0VarA, null);
                        this.f298534n.add(k0VarA.f327905b);
                    }
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "try layout no " + i16 + " found", null);
        }
    }

    public abstract void m(nk0.x xVar);

    public abstract j0 n();

    public abstract void o(nk0.x xVar);

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f298535o = new WeakReference(binding.getActivity());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        this.f298529f = new MagicSclBizFlutterApi(binaryMessenger, null, 2, null);
        synchronized (this) {
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onAttachedToEngine " + this.f298531h.size(), null);
            this.f298530g = true;
            Iterator it = this.f298531h.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.f298531h.clear();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f298535o = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f298529f = null;
        synchronized (this) {
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onDetachedFromEngine", null);
            this.f298530g = false;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f298535o = new WeakReference(binding.getActivity());
    }

    public void p(nk0.x frameSet, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        com.tencent.mm.flutter.plugin.proto.d0 d0VarJ = e0.j();
        String str = frameSet.f312494a;
        str.getClass();
        d0VarJ.f63967d |= 1;
        d0VarJ.f63968e = str;
        d0VarJ.onChanged();
        long jCurrentTimeMillis = System.currentTimeMillis();
        d0VarJ.f63967d |= 2;
        d0VarJ.f63969f = jCurrentTimeMillis;
        d0VarJ.onChanged();
        g("onRenderFinish", d0VarJ.build().toByteArray(), null);
    }
}
