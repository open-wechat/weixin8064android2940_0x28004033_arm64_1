package ii3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.vfs.w6;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class h1 {

    /* renamed from: b */
    public static final h1 f270361b = new h1();

    /* renamed from: a */
    public final Map f270362a = Collections.synchronizedMap(new HashMap());

    public static final /* synthetic */ String a(h1 h1Var) {
        h1Var.getClass();
        return "MicroMsg.StoryAudioManager";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Context context, AudioCacheInfo info, di5.p pVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        StringBuilder sb6 = new StringBuilder("cacheAudio: ");
        sb6.append(context);
        sb6.append(", ");
        sb6.append(pVar == null);
        m2.j("MicroMsg.StoryAudioManager", sb6.toString(), null);
        if (context instanceof MMFragmentActivity) {
            e((c65.b) context, info, pVar);
            return;
        }
        m2.s("MicroMsg.StoryAudioManager", "context is not LifeCycle: " + context, null);
        e(null, info, pVar);
    }

    public final void c(AudioCacheInfo info, di5.p pVar) {
        kotlin.jvm.internal.o.g(info, "info");
        e(null, info, pVar);
    }

    public final void d(r64.a mediaInfo, di5.p pVar) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        String str = "ringtone_" + mediaInfo.f342883s;
        m2.j("MicroMsg.StoryAudioManager", "start cacheAudio, mediaId mapping:" + mediaInfo.f342883s + " => " + str + ", videoFlag:" + mediaInfo.f342882r, null);
        q64.c cVar = q64.c.f333499a;
        e1 e1Var = new e1(this, pVar, mediaInfo);
        String str2 = str == null ? mediaInfo.f342883s : str;
        String str3 = str2 == null ? "" : str2;
        String str4 = mediaInfo.f342885u;
        String str5 = str4 == null ? "" : str4;
        String str6 = mediaInfo.f342884t;
        String str7 = str6 == null ? "" : str6;
        int i16 = mediaInfo.f342865a;
        String str8 = mediaInfo.f342866b;
        if (str8 == null) {
            str8 = "xV2";
        }
        String str9 = str8;
        String str10 = mediaInfo.f342867c;
        String str11 = str10 == null ? "" : str10;
        String str12 = mediaInfo.f342868d;
        String str13 = str12 == null ? "" : str12;
        String str14 = mediaInfo.f342882r;
        q64.b bVarB = cVar.b(str3, str5, str7, i16, str9, str11, str13, str14 == null ? "" : str14, e1Var, "MicroMsg.StoryAudioManager");
        bVarB.V = 0;
        bVarB.f214980y1 = 0;
        ((na0.z) bv4.n0.c(na0.z.class)).ga().g(str, new c1(bVarB), new d1(this, str, mediaInfo, pVar));
    }

    public final void e(c65.b bVar, AudioCacheInfo info, di5.p pVar) {
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.StoryAudioManager", "cache audio " + info.f146496e, null);
        if (!(info.f146509u.length() == 0)) {
            if (w6.k(info.f146500i) && w6.l(info.f146500i) > 0 && info.f146501m) {
                m2.j("MicroMsg.StoryAudioManager", "info is cached, directly invoke callback success", null);
                if (pVar != null) {
                    pVar.invoke(Boolean.TRUE, info.f146500i);
                    return;
                }
                return;
            }
            m2.j("MicroMsg.StoryAudioManager", "info is not cached, start download", null);
            String str = info.f146497f;
            kotlin.jvm.internal.o.d(str);
            String strValueOf = String.valueOf(info.f146496e);
            String str2 = info.f146500i;
            kotlin.jvm.internal.o.d(str2);
            r64.a aVar = new r64.a(strValueOf, str2, str, 0, 0);
            aVar.f342868d = info.f146509u;
            if (info.f146514z) {
                aVar.f342882r = "A0";
            }
            d(aVar, pVar);
            return;
        }
        Integer numValueOf = Integer.valueOf(info.f146496e);
        Map map = this.f270362a;
        j jVar = (j) map.get(numValueOf);
        if (jVar != null) {
            if (pVar != null) {
                jVar.f270372i.add(pVar);
                return;
            }
            return;
        }
        if (w6.k(info.f146500i)) {
            m2.j("MicroMsg.StoryAudioManager", "cacheAudio is exist " + info.f146500i, null);
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, info.f146500i);
                return;
            }
            return;
        }
        j jVar2 = new j(bVar, info);
        jVar2.f270372i.add(new g1(this, pVar, info));
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(jVar2.f270370g)) {
            c65.b bVar2 = jVar2.f270367d;
            if (bVar2 != null) {
                bVar2.keep(jVar2);
            }
        } else {
            jVar2.a(false, null);
        }
        map.put(Integer.valueOf(info.f146496e), jVar2);
    }

    public final void f(AudioCacheInfo audioCacheInfo) {
        if (audioCacheInfo != null) {
            j jVar = (j) this.f270362a.remove(Integer.valueOf(audioCacheInfo.f146496e));
            if (jVar != null) {
                StringBuilder sb6 = new StringBuilder("cancel ");
                String str = jVar.f270371h;
                sb6.append(str);
                m2.j(jVar.f270369f, sb6.toString(), null);
                ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(str);
                jVar.f270372i.clear();
            }
        }
    }
}
