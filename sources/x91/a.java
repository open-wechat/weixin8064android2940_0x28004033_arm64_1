package x91;

import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import f65.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f421568a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f421569b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f421570c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final Map f421571d = new ConcurrentHashMap();

    public static void a(String str) {
        m2.j("MicroMsg.Audio.AppBrandAudioClientService", "onCreate", null);
        ((ConcurrentHashMap) f421568a).clear();
        q3 q3Var = com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74686a;
        m2.j("MicroMsg.Audio.AudioApiTaskExecutor", "onCreate %s", str);
        ((ConcurrentSkipListSet) com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74689d).add(str);
        ((ConcurrentHashMap) f421571d).put(str, Boolean.TRUE);
    }

    public static void b(String str) {
        m2.j("MicroMsg.Audio.AppBrandAudioClientService", "onDestroy", null);
        q3 q3Var = com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74686a;
        m2.j("MicroMsg.Audio.AudioApiTaskExecutor", "onDestroy:%s", str);
        ConcurrentSkipListSet concurrentSkipListSet = (ConcurrentSkipListSet) com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74689d;
        if (concurrentSkipListSet.remove(str) && concurrentSkipListSet.isEmpty()) {
            synchronized (com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74688c) {
                if (com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74687b != null) {
                    ((ConcurrentHashMap) i.f226151a).remove("app_brand_audio_player".toUpperCase(Locale.ENGLISH));
                    com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74687b.quit();
                    com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74687b = null;
                    com.tencent.mm.plugin.appbrand.jsapi.audio.b.f74686a = null;
                }
            }
        }
        ((ConcurrentHashMap) f421568a).clear();
        Iterator it = f421570c.iterator();
        while (it.hasNext()) {
            IListener iListener = (IListener) ((HashMap) f421569b).remove((String) it.next());
            if (iListener != null) {
                iListener.dead();
            }
        }
        ((HashMap) f421569b).clear();
        f421570c.clear();
        ((ConcurrentHashMap) f421571d).remove(str);
    }

    public static void c(String str) {
        Map map = f421569b;
        if (!((HashMap) map).containsKey(str)) {
            m2.e("MicroMsg.Audio.AppBrandAudioClientService", "appId:%s not exist the appId for listener", str);
            return;
        }
        f421570c.remove(str);
        IListener iListener = (IListener) ((HashMap) map).remove(str);
        if (iListener != null) {
            iListener.dead();
        }
    }
}
