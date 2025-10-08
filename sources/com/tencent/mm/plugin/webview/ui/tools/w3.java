package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w3 {
    public static final Map L = new LinkedHashMap();
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final String f176816J;
    public String K;

    /* renamed from: a, reason: collision with root package name */
    public tw4.t4 f176817a;

    /* renamed from: b, reason: collision with root package name */
    public int f176818b;

    /* renamed from: c, reason: collision with root package name */
    public int f176819c;

    /* renamed from: d, reason: collision with root package name */
    public final String f176820d;

    /* renamed from: e, reason: collision with root package name */
    public long f176821e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f176822f;

    /* renamed from: g, reason: collision with root package name */
    public yt.n2 f176823g;

    /* renamed from: h, reason: collision with root package name */
    public final List f176824h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f176825i;

    /* renamed from: j, reason: collision with root package name */
    public List f176826j;

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f176827k;

    /* renamed from: l, reason: collision with root package name */
    public final List f176828l;

    /* renamed from: m, reason: collision with root package name */
    public final List f176829m;

    /* renamed from: n, reason: collision with root package name */
    public final List f176830n;

    /* renamed from: o, reason: collision with root package name */
    public final String f176831o;

    /* renamed from: p, reason: collision with root package name */
    public final String f176832p;

    /* renamed from: q, reason: collision with root package name */
    public final String f176833q;

    /* renamed from: r, reason: collision with root package name */
    public final String f176834r;

    /* renamed from: s, reason: collision with root package name */
    public final String f176835s;

    /* renamed from: t, reason: collision with root package name */
    public final String f176836t;

    /* renamed from: u, reason: collision with root package name */
    public final String f176837u;

    /* renamed from: v, reason: collision with root package name */
    public final String f176838v;

    /* renamed from: w, reason: collision with root package name */
    public final String f176839w;

    /* renamed from: x, reason: collision with root package name */
    public final String f176840x;

    /* renamed from: y, reason: collision with root package name */
    public final String f176841y;

    /* renamed from: z, reason: collision with root package name */
    public final String f176842z;

    public w3(a6 menuHelperParam) {
        kotlin.jvm.internal.o.g(menuHelperParam, "menuHelperParam");
        this.f176820d = "MicroMsg.WebViewBizCustomBottomSheetHelper";
        this.f176822f = true;
        this.f176824h = new ArrayList();
        this.f176827k = new WeakReference(menuHelperParam);
        this.f176828l = new LinkedList();
        this.f176829m = new LinkedList();
        this.f176830n = new LinkedList();
        this.f176831o = "client:SendAppMessage";
        this.f176832p = "client:ShareTimeline";
        this.f176833q = "client:ToggleStar";
        this.f176834r = "client:AddFav";
        this.f176835s = "client:WebSearch";
        this.f176836t = "client:OpenOnPC";
        this.f176837u = "client:OpenInWeRead";
        this.f176838v = "client:OpenInWeBrowser";
        this.f176839w = "client:SendByMail";
        this.f176840x = "client:OpenInWeApp";
        this.f176841y = "client:AddFloatWindow";
        this.f176842z = "client:ListenArticle";
        this.A = "client:ListenLater";
        this.B = "client:SaveAsImage";
        this.C = "client:CopyLink";
        this.D = "client:Refresh";
        this.E = "client:SearchInPage";
        this.F = "client:AdjustFont";
        this.G = "client:ShareQQ";
        this.H = "client:ShareQZone";
        this.I = "client:Complain";
        this.f176816J = "client:Translate";
    }

    public final boolean a(int i16) {
        a6 a6VarF = f();
        return a6VarF != null && a6VarF.l(i16);
    }

    public final boolean b(int i16) {
        a6 a6VarF = f();
        return a6VarF != null && a6VarF.m(i16);
    }

    public final void c(String eventType, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(eventType, "eventType");
        WebViewUI webViewUIG = g();
        if (webViewUIG == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("event", eventType);
        String str = "";
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            String str2 = (String) ((LinkedHashMap) L).get(Integer.valueOf(itemId));
            if (str2 != null) {
                str = str2;
            }
        }
        map.put(gl.d4.COL_ID, str);
        map.put("shareScene", Integer.valueOf(this.f176819c));
        if (kotlin.jvm.internal.o.b(eventType, "click") && menuItem != null && (menuItem instanceof tw4.h4)) {
            map.put("isDisabled", Boolean.valueOf(((tw4.h4) menuItem).f367662r));
        }
        map.toString();
        webViewUIG.f173806x0.n("onBizCustomSharePanelEvent", map);
    }

    public final void d() {
        List list = this.f176824h;
        ((ArrayList) list).clear();
        Map map = L;
        ((LinkedHashMap) map).clear();
        List list2 = this.f176826j;
        String str = this.f176820d;
        if (list2 != null) {
            if (list2 != null) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    yt.b bVarJ = j((Map) it.next());
                    if (bVarJ != null) {
                        ((ArrayList) list).add(bVarJ);
                    }
                }
            }
            this.f176825i = !list.isEmpty();
            com.tencent.mm.sdk.platformtools.m2.j(str, "generate panel action groups from parsed data: " + ((ArrayList) list).size() + " groups", null);
            return;
        }
        String str2 = this.K;
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "actionsString is empty, skip parsing", null);
            this.f176825i = false;
            return;
        }
        List listK = k(this.K);
        if (listK != null) {
            Iterator it5 = listK.iterator();
            while (it5.hasNext()) {
                yt.b bVarJ2 = j((Map) it5.next());
                if (bVarJ2 != null) {
                    ((ArrayList) list).add(bVarJ2);
                }
            }
        }
        this.f176825i = !list.isEmpty();
        com.tencent.mm.sdk.platformtools.m2.j(str, "update panel info complete with " + ((ArrayList) list).size() + " action groups, dynamic mappings: " + map.size(), null);
    }

    public final Drawable e(String base64String, int i16) {
        WebViewUI webViewUIG = g();
        if (webViewUIG == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f176820d, "getDrawableWithSVGLibrary activity is null", null);
            return null;
        }
        yt.o2 o2Var = (yt.o2) bv4.n0.c(yt.o2.class);
        if (o2Var == null) {
            return null;
        }
        String str = ((rj1.a) o2Var).f346461d;
        kotlin.jvm.internal.o.g(base64String, "base64String");
        try {
            byte[] bArrDecode = Base64.decode(base64String, 0);
            kotlin.jvm.internal.o.d(bArrDecode);
            j7.t2 t2VarG = new j7.r3().g(new ByteArrayInputStream(new String(bArrDecode, wk5.c.f393260a).getBytes()), true);
            if (t2VarG == null) {
                return null;
            }
            int i17 = (int) (i16 * webViewUIG.getResources().getDisplayMetrics().density);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i17));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/BizCustomBottomSheetService", "getDrawableWithSVGLibrary", "(Ljava/lang/String;Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/brandservice/BizCustomBottomSheetService", "getDrawableWithSVGLibrary", "(Ljava/lang/String;Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            float f16 = i17;
            t2VarG.j(f16);
            t2VarG.i(f16);
            t2VarG.f(canvas);
            return new BitmapDrawable(webViewUIG.getResources(), bitmapCreateBitmap);
        } catch (IllegalArgumentException e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "Invalid Base64 string", e16);
            return null;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "Error processing SVG", e17);
            return null;
        }
    }

    public final a6 f() {
        return (a6) this.f176827k.get();
    }

    public final WebViewUI g() {
        a6 a6VarF = f();
        if (a6VarF != null) {
            return a6VarF.c();
        }
        return null;
    }

    public final boolean h(int i16) {
        WebViewUI webViewUIC;
        a6 a6VarF = f();
        JsapiPermissionWrapper jsapiPermissionWrapperQ7 = (a6VarF == null || (webViewUIC = a6VarF.c()) == null) ? null : webViewUIC.q7();
        a6 a6VarF2 = f();
        return a6VarF2 != null && a6VarF2.x(jsapiPermissionWrapperQ7, i16);
    }

    public final boolean i() {
        yt.n2 n2Var = this.f176823g;
        return n2Var != null && ((el1.d) ((oh5.n) ((cl1.m) n2Var).f24635d).getValue()).d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0be7  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0c06 A[Catch: IllegalArgumentException -> 0x0c0f, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x0c0f, blocks: (B:477:0x0bfa, B:483:0x0c06), top: B:527:0x0bfa }] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0c2c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0c3b  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0c47  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0c4a A[Catch: IllegalArgumentException -> 0x0c58, TryCatch #3 {IllegalArgumentException -> 0x0c58, blocks: (B:494:0x0c3e, B:500:0x0c4a, B:502:0x0c53, B:501:0x0c4f), top: B:533:0x0c3e }] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0c4f A[Catch: IllegalArgumentException -> 0x0c58, TryCatch #3 {IllegalArgumentException -> 0x0c58, blocks: (B:494:0x0c3e, B:500:0x0c4a, B:502:0x0c53, B:501:0x0c4f), top: B:533:0x0c3e }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0c7c  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0c7f  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0c82  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0c89  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0c3e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yt.b j(java.util.Map r50) {
        /*
            Method dump skipped, instructions count: 3342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.w3.j(java.util.Map):yt.b");
    }

    public final List k(String str) throws JSONException {
        int i16;
        if (str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            int i17 = 0;
            while (i17 < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i17);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if ((obj instanceof JSONArray) && kotlin.jvm.internal.o.b(next, "items")) {
                        ArrayList arrayList2 = new ArrayList();
                        int length2 = ((JSONArray) obj).length();
                        int i18 = 0;
                        while (i18 < length2) {
                            JSONObject jSONObject2 = ((JSONArray) obj).getJSONObject(i18);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator<String> itKeys2 = jSONObject2.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                kotlin.jvm.internal.o.d(next2);
                                Object obj2 = jSONObject2.get(next2);
                                kotlin.jvm.internal.o.f(obj2, "get(...)");
                                linkedHashMap2.put(next2, obj2);
                                length = length;
                            }
                            arrayList2.add(linkedHashMap2);
                            i18++;
                            length = length;
                        }
                        i16 = length;
                        kotlin.jvm.internal.o.d(next);
                        linkedHashMap.put(next, arrayList2);
                    } else {
                        i16 = length;
                        kotlin.jvm.internal.o.d(next);
                        kotlin.jvm.internal.o.d(obj);
                        linkedHashMap.put(next, obj);
                    }
                    length = i16;
                }
                int i19 = length;
                arrayList.add(linkedHashMap);
                i17++;
                length = i19;
            }
            return arrayList;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f176820d, "Failed to parse actions JSON string: " + e16.getMessage(), null);
            return null;
        }
    }

    public final boolean l(int i16) {
        WebViewUI webViewUIC;
        a6 a6VarF = f();
        JsapiPermissionWrapper jsapiPermissionWrapperQ7 = (a6VarF == null || (webViewUIC = a6VarF.c()) == null) ? null : webViewUIC.q7();
        a6 a6VarF2 = f();
        return a6VarF2 != null && a6VarF2.e0(jsapiPermissionWrapperQ7, i16);
    }

    public final void m(long j16, int i16, int i17) {
        Dialog dialog;
        ViewTreeObserver viewTreeObserver;
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Window window5;
        WebViewUI webViewUIG = g();
        String str = this.f176820d;
        View decorView = null;
        if (webViewUIG == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "showBizCustomBottomSheet: activity is null", null);
            return;
        }
        this.f176821e = j16;
        this.f176818b = i16;
        this.f176819c = i17;
        List list = this.f176828l;
        ((LinkedList) list).clear();
        List list2 = this.f176829m;
        ((LinkedList) list2).clear();
        List list3 = this.f176830n;
        ((LinkedList) list3).clear();
        this.f176822f = true;
        this.f176817a = new s3(this);
        if (this.f176823g == null) {
            ((rj1.a) ((yt.o2) bv4.n0.c(yt.o2.class))).getClass();
            this.f176823g = new cl1.m(webViewUIG);
        }
        d();
        ArrayList arrayList = (ArrayList) this.f176824h;
        if (arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "showBizAuthorMenu: panelActionGroups is null or empty", null);
            return;
        }
        yt.n2 n2Var = this.f176823g;
        if (n2Var != null) {
            cl1.m mVar = (cl1.m) n2Var;
            TextView textView = mVar.f24647p;
            textView.setText("");
            textView.setVisibility(8);
            mVar.f24641j.setVisibility(8);
            TextView textView2 = mVar.f24648q;
            textView2.setText("");
            textView2.setVisibility(8);
            mVar.f24642k.setVisibility(8);
            TextView textView3 = mVar.f24649r;
            textView3.setText("");
            textView3.setVisibility(8);
            mVar.f24643l.setVisibility(8);
        }
        if (arrayList.size() > 0) {
            r3 r3Var = new r3(this, 0, arrayList, list);
            yt.n2 n2Var2 = this.f176823g;
            if (n2Var2 != null) {
                String title = ((yt.b) arrayList.get(0)).f439238a;
                cl1.m mVar2 = (cl1.m) n2Var2;
                kotlin.jvm.internal.o.g(title, "title");
                mVar2.f24653v = r3Var;
                TextView textView4 = mVar2.f24647p;
                textView4.setText(title);
                textView4.setVisibility(0);
                mVar2.f24641j.setVisibility(0);
            }
        }
        if (arrayList.size() > 1) {
            r3 r3Var2 = new r3(this, 1, arrayList, list2);
            yt.n2 n2Var3 = this.f176823g;
            if (n2Var3 != null) {
                String title2 = ((yt.b) arrayList.get(1)).f439238a;
                cl1.m mVar3 = (cl1.m) n2Var3;
                kotlin.jvm.internal.o.g(title2, "title");
                mVar3.f24654w = r3Var2;
                TextView textView5 = mVar3.f24648q;
                textView5.setText(title2);
                textView5.setVisibility(0);
                mVar3.f24642k.setVisibility(0);
            }
        }
        if (arrayList.size() > 2) {
            r3 r3Var3 = new r3(this, 2, arrayList, list3);
            yt.n2 n2Var4 = this.f176823g;
            if (n2Var4 != null) {
                String title3 = ((yt.b) arrayList.get(2)).f439238a;
                cl1.m mVar4 = (cl1.m) n2Var4;
                kotlin.jvm.internal.o.g(title3, "title");
                mVar4.f24655x = r3Var3;
                TextView textView6 = mVar4.f24649r;
                textView6.setText(title3);
                textView6.setVisibility(0);
                mVar4.f24643l.setVisibility(0);
            }
        }
        if (!i()) {
            tw4.t4 t4Var = this.f176817a;
            if (t4Var != null) {
                yt.n2 n2Var5 = this.f176823g;
                if (n2Var5 != null) {
                    ((cl1.m) n2Var5).f24644m.f24617e = t4Var;
                }
                if (n2Var5 != null) {
                    ((cl1.m) n2Var5).f24645n.f24617e = t4Var;
                }
                if (n2Var5 != null) {
                    ((cl1.m) n2Var5).f24646o.f24617e = t4Var;
                }
            }
            yt.n2 n2Var6 = this.f176823g;
            if (n2Var6 != null) {
                ((el1.d) ((oh5.n) ((cl1.m) n2Var6).f24635d).getValue()).f221978p = new v3(this);
            }
        }
        yt.n2 n2Var7 = this.f176823g;
        if (n2Var7 != null) {
            cl1.m mVar5 = (cl1.m) n2Var7;
            RecyclerView recyclerView = mVar5.f24641j;
            List list4 = recyclerView.A1;
            if (list4 != null) {
                ((ArrayList) list4).clear();
            }
            RecyclerView recyclerView2 = mVar5.f24642k;
            List list5 = recyclerView2.A1;
            if (list5 != null) {
                ((ArrayList) list5).clear();
            }
            RecyclerView recyclerView3 = mVar5.f24643l;
            List list6 = recyclerView3.A1;
            if (list6 != null) {
                ((ArrayList) list6).clear();
            }
            recyclerView.f(mVar5.f24650s);
            recyclerView2.f(mVar5.f24651t);
            recyclerView3.f(mVar5.f24652u);
            mVar5.f24640i.setOnScrollChangeListener(new cl1.i(mVar5));
            tw4.o4 o4Var = mVar5.f24653v;
            oh5.g gVar = mVar5.f24636e;
            if (o4Var != null) {
                o4Var.onCreateMMMenu((tw4.g4) ((oh5.n) gVar).getValue());
            }
            tw4.g4 g4Var = (tw4.g4) ((oh5.n) gVar).getValue();
            cl1.c cVar = mVar5.f24644m;
            cVar.f24616d = g4Var;
            if (g4Var != null) {
                g4Var.size();
                ((Number) ((oh5.n) cVar.f24618f.f24634c).getValue()).intValue();
            }
            cVar.notifyDataSetChanged();
            tw4.o4 o4Var2 = mVar5.f24654w;
            oh5.g gVar2 = mVar5.f24637f;
            if (o4Var2 != null) {
                o4Var2.onCreateMMMenu((tw4.g4) ((oh5.n) gVar2).getValue());
            }
            tw4.g4 g4Var2 = (tw4.g4) ((oh5.n) gVar2).getValue();
            cl1.c cVar2 = mVar5.f24645n;
            cVar2.f24616d = g4Var2;
            if (g4Var2 != null) {
                g4Var2.size();
                ((Number) ((oh5.n) cVar2.f24618f.f24634c).getValue()).intValue();
            }
            cVar2.notifyDataSetChanged();
            tw4.o4 o4Var3 = mVar5.f24655x;
            oh5.g gVar3 = mVar5.f24638g;
            if (o4Var3 != null) {
                o4Var3.onCreateMMMenu((tw4.g4) ((oh5.n) gVar3).getValue());
            }
            tw4.g4 g4Var3 = (tw4.g4) ((oh5.n) gVar3).getValue();
            cl1.c cVar3 = mVar5.f24646o;
            cVar3.f24616d = g4Var3;
            if (g4Var3 != null) {
                g4Var3.size();
                ((Number) ((oh5.n) cVar3.f24618f.f24634c).getValue()).intValue();
            }
            cVar3.notifyDataSetChanged();
            mVar5.f24639h.post(new cl1.k(mVar5));
            oh5.g gVar4 = mVar5.f24635d;
            if (((el1.d) ((oh5.n) gVar4).getValue()).d()) {
                return;
            }
            el1.d dVar = (el1.d) ((oh5.n) gVar4).getValue();
            dVar.a();
            dVar.f221972g = dVar.c();
            dVar.f221973h = dVar.b();
            dVar.a().setTranslationY(0.0f);
            if (dVar.f221970e != null) {
                ViewParent parent = dVar.a().getParent();
                kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).setVisibility(0);
                dVar.a();
                ViewGroup.LayoutParams layoutParams = dVar.a().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                boolean z16 = dVar.f221972g;
                View view = dVar.f221974i;
                if (z16 && view != null) {
                    view.getWindowVisibleDisplayFrame(new Rect());
                    layoutParams2.width = (int) Math.min(r12.right, r12.bottom);
                    layoutParams2.gravity = 1;
                    Object parent2 = dVar.a().getParent();
                    if (parent2 instanceof View) {
                        ((View) parent2).setOnTouchListener(null);
                    }
                    if ((parent2 instanceof ViewGroup) && (((ViewGroup) parent2).getLayoutParams() instanceof androidx.coordinatorlayout.widget.c)) {
                        dVar.e();
                    }
                }
                dVar.a().setLayoutParams(layoutParams2);
                Dialog dialog2 = dVar.f221970e;
                if (dialog2 != null && (window5 = dialog2.getWindow()) != null) {
                    window5.addFlags(Integer.MIN_VALUE);
                }
                Dialog dialog3 = dVar.f221970e;
                if (dialog3 != null && (window4 = dialog3.getWindow()) != null) {
                    window4.clearFlags(8);
                }
                Dialog dialog4 = dVar.f221970e;
                if (dialog4 != null && (window3 = dialog4.getWindow()) != null) {
                    window3.clearFlags(131072);
                }
                Dialog dialog5 = dVar.f221970e;
                if (dialog5 != null && (window2 = dialog5.getWindow()) != null) {
                    window2.clearFlags(128);
                }
                Dialog dialog6 = dVar.f221970e;
                if (dialog6 != null && (window = dialog6.getWindow()) != null) {
                    decorView = window.getDecorView();
                }
                if (decorView != null) {
                    decorView.setSystemUiVisibility(0);
                }
                if (view != null) {
                    boolean z17 = dVar.f221975m == null;
                    ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                    dVar.f221975m = viewTreeObserver2;
                    if (z17 && viewTreeObserver2 != null) {
                        viewTreeObserver2.addOnGlobalLayoutListener(dVar);
                    }
                }
                ViewGroup viewGroup = dVar.f221981s;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnPreDrawListener(new el1.c(dVar));
                }
                Context context = dVar.f221969d;
                if (context instanceof Activity) {
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    if (!((Activity) context).isFinishing() && (dialog = dVar.f221970e) != null) {
                        dialog.show();
                    }
                }
                BottomSheetBehavior bottomSheetBehavior = dVar.f221977o;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.f26074p = dVar.f221980r;
                }
            }
        }
    }
}
