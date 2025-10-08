package iv0;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.MusicActionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import dl.fk;

/* loaded from: classes9.dex */
public abstract class m {
    public static o a() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        musicActionEvent.f51854g.f212806a = 8;
        musicActionEvent.e();
        return musicActionEvent.f51855h.f212935d;
    }

    public static r b() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        musicActionEvent.f51854g.f212806a = -2;
        musicActionEvent.e();
        return musicActionEvent.f51855h.f212932a;
    }

    public static boolean c() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        musicActionEvent.f51854g.f212806a = -3;
        musicActionEvent.e();
        return musicActionEvent.f51855h.f212933b;
    }

    public static boolean d() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        musicActionEvent.f51854g.f212806a = 9;
        musicActionEvent.e();
        return musicActionEvent.f51855h.f212933b;
    }

    public static final String e(String str) {
        m2.j("MicroMsg.MusicHelper", "markMusicVipIdPrefix:%s", str);
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!x8.K0(str) && (str.startsWith("getlinkclisdkmid_") || str.startsWith("getlinkmid_"))) {
            return str;
        }
        return "getlinkclisdkmid_" + str;
    }

    public static final void f() {
        x3.h(new d());
    }

    public static final void g() {
        x3.h(new e());
    }

    public static boolean h(int i16) {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 7;
        fkVar.f212811f = i16;
        musicActionEvent.e();
        return musicActionEvent.f51855h.f212933b;
    }

    public static void i(r rVar) {
        x3.h(new k(rVar));
    }

    public static final void j() {
        x3.h(new f());
    }

    public static void k(r rVar) {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 16;
        fkVar.f212807b = rVar;
        musicActionEvent.e();
    }
}
