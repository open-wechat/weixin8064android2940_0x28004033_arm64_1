package com.tencent.mm.plugin.appbrand.media.music;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.n3;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import f74.k8;
import gf5.kb0;
import iv0.m;
import iv0.r;
import java.util.HashMap;
import vj.i9;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a */
    public String f80825a;

    /* renamed from: b */
    public String f80826b;

    /* renamed from: c */
    public r f80827c;

    /* renamed from: d */
    public Object f80828d;

    /* renamed from: e */
    public g f80829e;

    /* renamed from: f */
    public int f80830f;

    /* renamed from: g */
    public String f80831g;

    /* renamed from: h */
    public String f80832h;

    /* renamed from: i */
    public final HashMap f80833i = new HashMap();

    public h(e eVar) {
    }

    public void a(IListener iListener, String str) {
        HashMap map = this.f80833i;
        if (map.get(str) != null) {
            m2.j("MicroMsg.AppBrandMusicPlayerManager", "listeners already add appid: %s", str);
        } else {
            iListener.alive();
            map.put(str, iListener);
        }
    }

    public boolean b(String str, String str2) {
        r rVarB;
        if (!str2.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
            return str.equalsIgnoreCase(this.f80825a) && (rVarB = m.b()) != null && rVarB.f272608e.equals(this.f80826b);
        }
        m2.j("MicroMsg.AppBrandMusicPlayerManager", "play option appid %s, pre appid %s", str, this.f80825a);
        return true;
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.AppBrandMusicPlayerManager", "appId is empty", null);
            return false;
        }
        if (!str.equalsIgnoreCase(this.f80825a)) {
            m2.e("MicroMsg.AppBrandMusicPlayerManager", "appId is not equals pre play id", null);
            return false;
        }
        if (TextUtils.isEmpty(this.f80826b)) {
            m2.e("MicroMsg.AppBrandMusicPlayerManager", "now app not play music", null);
            return false;
        }
        if (!((this.f80828d == null || this.f80829e == null) ? false : true)) {
            r rVarB = m.b();
            if (rVarB == null) {
                m2.e("MicroMsg.AppBrandMusicPlayerManager", "wrapper is null", null);
                return false;
            }
            if (!this.f80826b.equalsIgnoreCase(rVarB.f272608e)) {
                m2.e("MicroMsg.AppBrandMusicPlayerManager", "musicId is diff", null);
                return false;
            }
            if (m.c()) {
                return true;
            }
            m2.j("MicroMsg.AppBrandMusicPlayerManager", "MusicHelper.isPlayingMusic FALSE", null);
            return false;
        }
        String str2 = this.f80826b;
        ((n3) this.f80829e).getClass();
        kb0 kb0VarHb = ((k8) ((i9) n0.c(i9.class))).Hb();
        String strB = kb0VarHb != null ? kb0VarHb.b() : null;
        if (strB == null) {
            strB = "";
        }
        if (!str2.equalsIgnoreCase(strB)) {
            m2.e("MicroMsg.AppBrandMusicPlayerManager", "ting musicId is diff", null);
            return false;
        }
        ((n3) this.f80829e).getClass();
        if (((k8) ((i9) n0.c(i9.class))).cb()) {
            return true;
        }
        m2.j("MicroMsg.AppBrandMusicPlayerManager", "tingMusicServices.isPlayingMusic FALSE", null);
        return false;
    }

    public void d(String str) {
        IListener iListener = (IListener) this.f80833i.remove(str);
        if (iListener == null) {
            m2.j("MicroMsg.AppBrandMusicPlayerManager", "listeners already remove appid: %s", str);
        } else {
            iListener.dead();
        }
    }
}
