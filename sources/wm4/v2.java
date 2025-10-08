package wm4;

import android.content.Intent;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.xlabeffect.WeVisUpdateReceiver;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import wq4.xu6;
import wq4.zu6;

@cv4.b
/* loaded from: classes6.dex */
public final class v2 extends bv4.w implements lc0.s {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f393946d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f393947e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f393948f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f393949g;

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedList f393950h;

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f393951i;

    static {
        v2 v2Var = new v2();
        f393946d = v2Var;
        f393947e = "MicroMsg.WeVisEffectConfigMgr";
        f393948f = 604800000L;
        f393949g = 86400000L;
        f393950h = new LinkedList();
        f393951i = new HashMap();
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            ah0.v.T(5000L, o2.f393875d);
        } else {
            v2Var.ga();
        }
    }

    public String aa(lc0.u scene, String configKey) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(configKey, "configKey");
        return (String) ((HashMap) da(scene)).get(configKey);
    }

    public Map da(lc0.u scene) {
        String str;
        HashMap map;
        Set<Map.Entry> setEntrySet;
        kotlin.jvm.internal.o.g(scene, "scene");
        HashMap map2 = new HashMap();
        switch (scene.ordinal()) {
            case 0:
            case 4:
                str = "voip";
                break;
            case 1:
                str = "zpbq";
                break;
            case 2:
            case 3:
                str = "livevlog";
                break;
            case 5:
                str = "sightcameracap";
                break;
            case 6:
                str = "livepusher";
                break;
            case 7:
            default:
                str = null;
                break;
            case 8:
                str = "miaojian";
                break;
            case 9:
                str = Platform.UNKNOWN;
                break;
        }
        if (str != null && (map = (HashMap) f393951i.get(str)) != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                kotlin.jvm.internal.o.f(key, "<get-key>(...)");
                map2.put(key, String.valueOf(((xu6) entry.getValue()).f414655f));
            }
        }
        return map2;
    }

    public final com.tencent.mm.sdk.platformtools.r4 fa() {
        return p3.f393888a.b();
    }

    public final void ga() {
        zu6 zu6Var = new zu6();
        com.tencent.mm.sdk.platformtools.r4 r4VarFa = fa();
        p3 p3Var = p3.f393888a;
        byte[] bArrJ = r4VarFa.j("effect_config");
        if (bArrJ != null) {
            try {
                zu6Var.parseFrom(bArrJ);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        ma(zu6Var, false);
    }

    public final void ma(zu6 zu6Var, boolean z16) {
        LinkedList<xu6> linkedList = f393950h;
        linkedList.clear();
        linkedList.addAll(zu6Var.f416398d);
        for (xu6 xu6Var : linkedList) {
            String str = xu6Var.f414656g;
            HashMap map = f393951i;
            HashMap map2 = (HashMap) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
                String Scenario = xu6Var.f414656g;
                kotlin.jvm.internal.o.f(Scenario, "Scenario");
                map.put(Scenario, map2);
            }
            String ConfigKey = xu6Var.f414653d;
            kotlin.jvm.internal.o.f(ConfigKey, "ConfigKey");
            map2.put(ConfigKey, xu6Var);
            com.tencent.mm.sdk.platformtools.m2.j(f393947e, "updateConfigMap: scene:" + xu6Var.f414656g + ", key:" + xu6Var.f414653d + ", value:" + xu6Var.f414655f, null);
        }
        int i16 = WeVisUpdateReceiver.f178379a;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            Intent intent = new Intent("com.tencent.mm.WeVisUpdate");
            intent.putExtra("type", "effect_config");
            intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
            com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent);
        }
    }
}
