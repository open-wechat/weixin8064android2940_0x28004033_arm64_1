package ii3;

import android.content.res.Resources;
import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import da3.s1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.d64;
import wq4.er0;
import wq4.u54;
import wq4.v64;
import wq4.w64;

/* loaded from: classes12.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final AudioCacheInfo a(er0 info, int i16, boolean z16) throws Resources.NotFoundException {
        AudioCacheInfo audioCacheInfo;
        int i17;
        int i18;
        long j16;
        kotlin.jvm.internal.o.g(info, "info");
        d64 d64Var = info.f398432d;
        if (d64Var != null) {
            audioCacheInfo = new AudioCacheInfo();
            u54 u54Var = d64Var.f397174d;
            String str = u54Var != null ? u54Var.f411346g : null;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                audioCacheInfo.f146499h.add(str);
            }
            String strValueOf = u54Var != null ? u54Var.f411343d : null;
            if (strValueOf == null || strValueOf.length() == 0) {
                strValueOf = String.valueOf(d64Var.hashCode());
            }
            String strO = kk3.c0.f290904a.o(String.valueOf(strValueOf));
            audioCacheInfo.f146500i = strO;
            String str2 = d64Var.f397176f;
            if (str2 == null) {
                str2 = "";
            }
            audioCacheInfo.f146497f = str2;
            audioCacheInfo.f146501m = w6.l(strO) > 0;
            audioCacheInfo.f146502n = false;
            String str3 = u54Var != null ? u54Var.f411345f : null;
            if (str3 == null) {
                str3 = "";
            }
            audioCacheInfo.f146508t = str3;
            audioCacheInfo.f146503o = i16;
            long j17 = d64Var.f397178h;
            audioCacheInfo.E = j17;
            long j18 = d64Var.f397179i;
            audioCacheInfo.F = j18;
            audioCacheInfo.f146505q = (!z16 || j17 < 0 || j18 <= 0 || j18 <= j17) ? u54Var != null ? u54Var.f411348i : 0 : (int) (j18 - j17);
            audioCacheInfo.B = d64Var.f397175e == 1;
            audioCacheInfo.A = u54Var;
            String str4 = u54Var != null ? u54Var.f411347h : null;
            if (str4 == null) {
                str4 = "";
            }
            audioCacheInfo.f146510v = str4;
            String str5 = d64Var.f397174d.f411344e == 4 ? "wxfinderobject_" + d64Var.f397174d.f411349m : "Listen_" + d64Var.f397174d.f411343d;
            kotlin.jvm.internal.o.g(str5, "<set-?>");
            audioCacheInfo.C = str5;
            int i19 = d64Var.f397181n;
            String str6 = u54Var != null ? u54Var.f411343d : null;
            if (str6 == null) {
                str6 = "";
            }
            audioCacheInfo.f146496e = i19 != 0 ? i19 : str6.length() == 0 ? d64Var.hashCode() : str6.hashCode();
            audioCacheInfo.D = d64Var.f397189v;
            v64 v64Var = audioCacheInfo.f146495d;
            v64Var.f412300v = d64Var.f397188u;
            v64Var.f412285d = d64Var.f397181n;
            v64Var.f412301w = ah0.v.Y(str6);
            v64Var.f412293o = audioCacheInfo.f146510v;
            v64Var.f412288g = audioCacheInfo.f146497f;
            v64Var.f412291m = new LinkedList(audioCacheInfo.f146499h);
            v64Var.f412290i = audioCacheInfo.f146508t;
            String str7 = d64Var.f397180m;
            ArrayList arrayList = new ArrayList();
            ((x50.m0) ((y50.q0) bv4.n0.c(y50.q0.class))).getClass();
            ArrayList arrayList2 = new ArrayList();
            da3.h1 h1VarF = da3.h1.f(str7, "", "", true, "", false, false);
            if (h1VarF.e() > 0) {
                int iE = h1VarF.e();
                for (int i26 = 0; i26 < iE; i26 = i18) {
                    da3.f1 f1VarD = h1VarF.d(i26);
                    int i27 = i26 + 1;
                    da3.f1 f1VarD2 = h1VarF.d(i27);
                    if (f1VarD != null) {
                        i17 = iE;
                        i18 = i27;
                        j16 = f1VarD.f209456a;
                    } else {
                        i17 = iE;
                        i18 = i27;
                        j16 = 0;
                    }
                    String str8 = f1VarD != null ? f1VarD.f209457b : null;
                    arrayList2.add(new s1(str8 == null ? "" : str8, j16, f1VarD2 != null ? f1VarD2.f209456a : j16));
                    iE = i17;
                }
            }
            Iterator it = arrayList2.iterator();
            int i28 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i29 = i28 + 1;
                if (i28 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                s1 s1Var = (s1) next;
                arrayList.add(new h(s1Var.f209523a, (int) s1Var.f209524b, (int) s1Var.f209525c));
                i28 = i29;
            }
            if (x8.L0(arrayList)) {
                String string = a3.f181964e.getString(R.string.h4i);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                arrayList.add(new h(string, 0, 0));
            }
            audioCacheInfo.f146498g = arrayList;
            audioCacheInfo.f146506r = !x8.K0(d64Var.f397180m);
            StringBuilder sb6 = new StringBuilder("createFromListenBgmItem: ");
            sb6.append(str3);
            sb6.append(" musicType:");
            sb6.append(d64Var.f397188u);
            sb6.append(" listenType:");
            u54 u54Var2 = d64Var.f397174d;
            sb6.append(u54Var2 != null ? Integer.valueOf(u54Var2.f411344e) : null);
            sb6.append(" musicSid:");
            sb6.append(i19);
            sb6.append(" listenId:");
            sb6.append(str6);
            sb6.append(" mjMusicId:");
            sb6.append(audioCacheInfo.C);
            sb6.append(" cachePathHash:");
            sb6.append(strO.hashCode());
            sb6.append(" isNewPublisher:");
            sb6.append(z16);
            sb6.append(" duration:");
            sb6.append(u54Var != null ? Integer.valueOf(u54Var.f411348i) : null);
            sb6.append(" mir_begin:");
            sb6.append(d64Var.f397178h);
            sb6.append(" mir_end:");
            sb6.append(d64Var.f397179i);
            m2.j("MicroMsg.AudioCacheInfo", sb6.toString(), null);
        } else {
            audioCacheInfo = new AudioCacheInfo();
        }
        audioCacheInfo.G = info.f398433e;
        audioCacheInfo.f146513y = info.f398434f;
        return audioCacheInfo;
    }

    public final AudioCacheInfo b(MJMusicInfo info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        audioCacheInfo.f146503o = i16;
        String musicID = info.getMusicID();
        kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
        audioCacheInfo.C = musicID;
        String songName = info.getSongName();
        kotlin.jvm.internal.o.f(songName, "getSongName(...)");
        audioCacheInfo.f146508t = songName;
        audioCacheInfo.f146499h.add(info.getSingerNames());
        audioCacheInfo.f146496e = info.getMusicID().hashCode();
        String coverImageURL = info.getCoverImageURL();
        if (coverImageURL == null) {
            coverImageURL = "";
        }
        audioCacheInfo.f146510v = coverImageURL;
        audioCacheInfo.f146505q = (int) info.getDuration().toMilliseconds();
        audioCacheInfo.f146497f = "";
        audioCacheInfo.f146502n = false;
        audioCacheInfo.f146501m = false;
        ArrayList arrayList = new ArrayList();
        MJLyricInfo[] lyricObjs = info.getLyricObjs();
        if (lyricObjs != null) {
            for (MJLyricInfo mJLyricInfo : lyricObjs) {
                if (mJLyricInfo != null) {
                    int milliseconds = (int) mJLyricInfo.getStartTime().toMilliseconds();
                    String content = mJLyricInfo.getContent();
                    kotlin.jvm.internal.o.f(content, "getContent(...)");
                    h hVar = new h(content, milliseconds, milliseconds);
                    if (!x8.L0(arrayList)) {
                        ((h) arrayList.get(arrayList.size() - 1)).f270353c = milliseconds;
                    }
                    arrayList.add(hVar);
                }
            }
        }
        audioCacheInfo.f146498g = arrayList;
        audioCacheInfo.f146506r = !arrayList.isEmpty();
        v64 v64Var = audioCacheInfo.f146495d;
        v64Var.f412300v = 0;
        v64Var.f412301w = x8.E1(info.getMusicID());
        v64Var.f412293o = audioCacheInfo.f146510v;
        v64Var.f412288g = audioCacheInfo.f146497f;
        v64Var.f412291m = new LinkedList(audioCacheInfo.f146499h);
        v64Var.f412290i = audioCacheInfo.f146508t;
        m2.j("MicroMsg.AudioCacheInfo", "createFromMJMusicInfo: musicId=" + audioCacheInfo.f146496e + ", name=" + audioCacheInfo.f146508t + ", mjMusicId=" + audioCacheInfo.C + ", lyricsList=" + audioCacheInfo.f146498g + ',', null);
        return audioCacheInfo;
    }

    public final AudioCacheInfo c(v64 info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
        audioCacheInfo.f146495d = info;
        audioCacheInfo.f146496e = info.f412285d;
        audioCacheInfo.f146497f = info.f412288g;
        ArrayList arrayList = new ArrayList();
        LinkedList lyrics = info.f412292n;
        kotlin.jvm.internal.o.f(lyrics, "lyrics");
        Iterator it = lyrics.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w64 w64Var = (w64) it.next();
            if (!x8.K0(w64Var.f413189e)) {
                String lyrics_content = w64Var.f413189e;
                kotlin.jvm.internal.o.f(lyrics_content, "lyrics_content");
                int i17 = w64Var.f413188d;
                h hVar = new h(lyrics_content, i17, i17);
                if (!x8.L0(arrayList)) {
                    ((h) arrayList.get(arrayList.size() - 1)).f270353c = w64Var.f413188d;
                }
                arrayList.add(hVar);
            }
        }
        if (x8.L0(arrayList)) {
            String string = a3.f181964e.getString(R.string.h4i);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            arrayList.add(new h(string, 0, 0));
        }
        audioCacheInfo.f146499h.addAll(info.f412291m);
        audioCacheInfo.f146498g = arrayList;
        kk3.c0 c0Var = kk3.c0.f290904a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(info.f412285d);
        sb6.append('_');
        sb6.append(kc.c());
        String strO = c0Var.o(sb6.toString());
        audioCacheInfo.f146500i = strO;
        audioCacheInfo.f146501m = w6.l(strO) > 0;
        audioCacheInfo.f146502n = false;
        String song_name = info.f412290i;
        kotlin.jvm.internal.o.f(song_name, "song_name");
        audioCacheInfo.f146508t = song_name;
        audioCacheInfo.f146503o = i16;
        audioCacheInfo.f146505q = info.f412297s;
        audioCacheInfo.f146506r = info.f412298t == 1;
        String str = info.C;
        if (str == null) {
            str = "";
        }
        audioCacheInfo.C = str;
        m2.j("MicroMsg.AudioCacheInfo", "createFromMusicInfo: musicId=" + audioCacheInfo.f146496e + ", name=" + audioCacheInfo.f146508t + ", lyricsList=" + audioCacheInfo.f146498g + ", mjMusicId=" + audioCacheInfo.C, null);
        return audioCacheInfo;
    }
}
