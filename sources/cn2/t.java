package cn2;

import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import ki3.r2;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wk5.i0;

/* loaded from: classes13.dex */
public final class t implements r2 {

    /* renamed from: v, reason: collision with root package name */
    public static final h f25474v;

    /* renamed from: w, reason: collision with root package name */
    public static final ArrayList f25475w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f25476x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f25477y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f25478z;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f25479d;

    /* renamed from: e, reason: collision with root package name */
    public final View f25480e;

    /* renamed from: f, reason: collision with root package name */
    public final ui3.z f25481f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f25482g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f25483h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f25484i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f25485m;

    /* renamed from: n, reason: collision with root package name */
    public final EditorPanelHolder f25486n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f25487o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f25488p;

    /* renamed from: q, reason: collision with root package name */
    public int f25489q;

    /* renamed from: r, reason: collision with root package name */
    public final XEffectConfig f25490r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f25491s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f25492t;

    /* renamed from: u, reason: collision with root package name */
    public final Vibrator f25493u;

    static {
        h hVar = new h(null);
        f25474v = hVar;
        f25475w = new ArrayList(3);
        HashMap map = new HashMap();
        f25476x = "{\n                \"skin_smooth\":35,\n                \"face_morph\":20,\n                \"eye_morph\":10,\n                \"skin_bright\":20,\n                \"eye_bright\":40,\n                \"rosy\":0,\n                \"eye_pouch\":80,\n                \"smile_folds\":80,\n                \"sharpen\":40,\n                \"teeth_bright\":30,\n                \"small_head\":0,\n                \"cheek_bone\":10,\n                \"lower_jawbone\":10,\n                \"wing_of_nose\":10\n                }";
        f25477y = "{\n                \"skin_smooth\":60,\n                \"face_morph\":30,\n                \"eye_morph\":30,\n                \"skin_bright\":40,\n                \"eye_bright\":40,\n                \"rosy\":0,\n                \"eye_pouch\":90,\n                \"smile_folds\":90,\n                \"sharpen\":40,\n                \"teeth_bright\":30,\n                \"small_head\":0,\n                \"cheek_bone\":20,\n                \"lower_jawbone\":30,\n                \"wing_of_nose\":20\n        }";
        f25478z = "{\n                \"skin_smooth\":90,\n                \"face_morph\":40,\n                \"eye_morph\":35,\n                \"skin_bright\":70,\n                \"eye_bright\":40,\n                \"rosy\":0,\n                \"eye_pouch\":100,\n                \"smile_folds\":100,\n                \"sharpen\":40,\n                \"teeth_bright\":30,\n                \"small_head\":0,\n                \"cheek_bone\":40,\n                \"lower_jawbone\":50,\n                \"wing_of_nose\":30\n        }";
        String strV = j1.u().d().v(y2.USREINFO_FINDER_RECORD_BEAUTY_CONFIG_STRING, "{\n                \"skin_smooth\":35,\n                \"face_morph\":20,\n                \"eye_morph\":10,\n                \"skin_bright\":20,\n                \"eye_bright\":40,\n                \"rosy\":0,\n                \"eye_pouch\":80,\n                \"smile_folds\":80,\n                \"sharpen\":40,\n                \"teeth_bright\":30,\n                \"small_head\":0,\n                \"cheek_bone\":10,\n                \"lower_jawbone\":10,\n                \"wing_of_nose\":10\n                }");
        kotlin.jvm.internal.o.d(strV);
        hVar.a(strV, map, -1);
    }

    public t(ViewGroup parent, View view, ui3.z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f25479d = parent;
        this.f25480e = view;
        this.f25481f = status;
        this.f25483h = true;
        this.f25484i = true;
        this.f25485m = true;
        EditorPanelHolder editorPanelHolder = (EditorPanelHolder) parent.findViewById(R.id.f41456g15);
        this.f25486n = editorPanelHolder;
        this.f25488p = oh5.h.a(new k(this));
        this.f25490r = new XEffectConfig();
        this.f25491s = oh5.h.a(i.f25458d);
        this.f25492t = oh5.h.a(new j(this));
        Object systemService = view.getContext().getSystemService("vibrator");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.f25493u = (Vibrator) systemService;
        editorPanelHolder.setOnVisibleChangeCallback(new f(this));
        view.setOnClickListener(new g(this));
        r4 r4VarB = b();
        int i16 = xb5.a.f422265a;
        this.f25489q = r4VarB.getInt("beauty_suit", -1000);
        h hVar = f25474v;
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_record_beauty_config, f25476x, true);
        HashMap map = new HashMap();
        kotlin.jvm.internal.o.d(strFa);
        hVar.a(strFa, map, 0);
        ArrayList arrayList = f25475w;
        arrayList.add(map);
        String strFa2 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_record_beauty_config2, f25477y, true);
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.o.d(strFa2);
        hVar.a(strFa2, map2, 0);
        arrayList.add(map2);
        String strFa3 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_record_beauty_config3, f25478z, true);
        HashMap map3 = new HashMap();
        kotlin.jvm.internal.o.d(strFa3);
        hVar.a(strFa3, map3, 0);
        arrayList.add(map3);
    }

    public final int a(int i16, int i17) {
        if (i16 < 0) {
            return 0;
        }
        return b().getInt(d(i16, i17), c(i16, i17));
    }

    public final r4 b() {
        return (r4) this.f25491s.getValue();
    }

    public final int c(int i16, int i17) {
        HashMap map = (HashMap) ph5.n0.Y(f25475w, i16);
        Integer num = map != null ? (Integer) map.get(Integer.valueOf(i17)) : null;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final String d(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('-');
        sb6.append(i17);
        return sb6.toString();
    }

    public final View e() {
        Object value = ((oh5.n) this.f25488p).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void f() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("PARAM_BEAUTIFY_CONFIG", this.f25490r);
        this.f25481f.l(ui3.y.f373253w, bundle);
    }

    public final void g(int i16, int i17) {
        XEffectConfig xEffectConfig = this.f25490r;
        switch (i16) {
            case 0:
                xEffectConfig.f178383g = i17;
                break;
            case 1:
                xEffectConfig.f178385i = i17;
                break;
            case 2:
                xEffectConfig.f178386m = i17;
                break;
            case 3:
                xEffectConfig.f178388o = i17;
                break;
            case 4:
                xEffectConfig.f178384h = i17;
                break;
            case 5:
                xEffectConfig.f178387n = i17;
                break;
            case 6:
                xEffectConfig.f178389p = i17;
                break;
            case 7:
                xEffectConfig.f178390q = i17;
                break;
            case 8:
                xEffectConfig.f178391r = i17;
                break;
            case 9:
                xEffectConfig.f178392s = i17;
                break;
            case 10:
                xEffectConfig.f178393t = i17;
                break;
            case 11:
                xEffectConfig.f178394u = i17;
                break;
            case 12:
                xEffectConfig.f178395v = i17;
                break;
            case 13:
                xEffectConfig.f178396w = i17;
                break;
        }
    }

    public final void h(boolean z16) {
        yi3.h.f437076a.n("KEY_RECORD_IS_BEAUTIFY", Boolean.valueOf(z16));
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_BEAUTIFY_ENABLE", z16);
        this.f25481f.l(ui3.y.f373247u, bundle);
        if (z16) {
            int i16 = this.f25489q;
            int i17 = xb5.a.f422265a;
            if (i16 == -1000) {
                Object objL = j1.u().d().l(12290, null);
                Integer num = objL instanceof Integer ? (Integer) objL : null;
                if ((num != null ? num.intValue() : 0) == 2) {
                    int i18 = xb5.f.f422275a;
                    this.f25489q = 1;
                } else {
                    int i19 = xb5.f.f422275a;
                    this.f25489q = 0;
                }
                b().putInt("beauty_suit", this.f25489q);
            }
            Iterator it = ((Iterable) ((oh5.n) this.f25492t).getValue()).iterator();
            while (it.hasNext()) {
                int i26 = ((xb5.c) it.next()).f422267a;
                g(i26, a(this.f25489q, i26));
            }
            f();
        }
        this.f25490r.f178381e = z16;
    }

    public final void i() throws JSONException {
        int i16 = this.f25489q;
        XEffectConfig xEffectConfig = this.f25490r;
        xEffectConfig.f178380d = i16;
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        while (true) {
            if (i17 >= 14) {
                JSONObject jSONObject = new JSONObject();
                int i18 = this.f25489q;
                jSONObject.put("suit", i18 < 0 ? 0 : i18 + 1);
                jSONObject.put("isBeauty", this.f25489q < 0 ? 0 : 1);
                if (xEffectConfig.f178381e) {
                    jSONObject.put("beautyList", ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null));
                }
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                xEffectConfig.I = i0.r(string, ",", ";", false);
                return;
            }
            if (a(this.f25489q, i17) != c(this.f25489q, i17)) {
                switch (i17) {
                    case 1:
                        break;
                    case 2:
                        i = 2;
                        break;
                    case 3:
                        i = 12;
                        break;
                    case 4:
                        i = 3;
                        break;
                    case 5:
                        i = 4;
                        break;
                    case 6:
                        i = 9;
                        break;
                    case 7:
                        i = 10;
                        break;
                    case 8:
                        i = 11;
                        break;
                    case 9:
                        i = 13;
                        break;
                    case 10:
                        i = 5;
                        break;
                    case 11:
                        i = 6;
                        break;
                    case 12:
                        i = 7;
                        break;
                    case 13:
                        i = 8;
                        break;
                    default:
                        i = 0;
                        break;
                }
                arrayList.add(Integer.valueOf(i));
            }
            i17++;
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f25486n;
        if (!editorPanelHolder.h()) {
            return false;
        }
        editorPanelHolder.setShow(false);
        return true;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f25482g) {
            View view = this.f25480e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordBeautifyPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
