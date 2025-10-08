package com.tencent.mm.cache;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import gk.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import ot4.d;
import ul.b;
import ul.c;
import ul.f;
import ul.m;

/* loaded from: classes13.dex */
public class ArtistCacheManager extends BroadcastReceiver {

    /* renamed from: c */
    public static ArtistCacheManager f60703c;

    /* renamed from: d */
    public static final HashMap f60704d = new HashMap();

    /* renamed from: e */
    public static final HashSet f60705e = new HashSet();

    /* renamed from: a */
    public String f60706a;

    /* renamed from: b */
    public boolean f60707b;

    public static ArtistCacheManager a() {
        if (f60703c == null) {
            f60703c = new ArtistCacheManager();
        }
        return f60703c;
    }

    public void b() {
        m2.j("MicroMsg.ArtistCacheManager", "[clearAllCache]", null);
        if (this.f60707b) {
            m2.j("MicroMsg.ArtistCacheManager", "[clearAllCache %s] skip, mCacheAlive true", Integer.valueOf(hashCode()));
            return;
        }
        Iterator it = f60704d.entrySet().iterator();
        while (it.hasNext()) {
            ((c) ((Map.Entry) it.next()).getValue()).a();
        }
        f60705e.clear();
        f60703c = null;
        d.b(new b(this), "MicroMsg.ArtistCacheManager[clearAllCache]");
        f.f373953c.f373954a.clear();
    }

    public m c(a aVar) {
        HashMap map = f60704d;
        if (map.containsKey(this.f60706a)) {
            return ((c) map.get(this.f60706a)).b(aVar);
        }
        m2.e("MicroMsg.ArtistCacheManager", "[getArtistCache] id is not contains! %s", this.f60706a);
        return null;
    }

    public boolean d(a aVar) {
        HashMap map = f60704d;
        return map.containsKey(this.f60706a) && ((c) map.get(this.f60706a)).f373946a.containsKey(aVar);
    }

    public void e() {
        m2.j("MicroMsg.ArtistCacheManager", "[%s] makeCacheDead: ", Integer.valueOf(hashCode()));
        this.f60707b = false;
        if (f60703c != null) {
            b();
        }
    }

    public void f(String str) {
        this.f60706a = str;
        HashMap map = f60704d;
        m2.j("MicroMsg.ArtistCacheManager", "registerCache: id:%s, contained:%b", str, Boolean.valueOf(map.containsKey(str)));
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, new c(this));
    }

    public void g(String str) {
        m2.j("MicroMsg.ArtistCacheManager", "unregisterCache: id:%s", str);
        this.f60706a = null;
        HashMap map = f60704d;
        if (map.containsKey(str)) {
            ((c) map.get(str)).a();
            map.remove(str);
        }
        d.b(new ul.a(this), "MicroMsg.ArtistCacheManager[clearAllCache]");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("MicroMsg.ArtistCacheManager", "[onReceive]", null);
        if (intent == null || !intent.getAction().equals("com.tencent.mm.plugin.photoedit.action.clear")) {
            return;
        }
        b();
    }
}
