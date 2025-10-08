package ja3;

import android.os.Looper;
import bv4.n0;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.tav.core.AssetExtension;
import dl.ik;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class b implements com.tencent.mm.plugin.music.player.base.l {

    /* renamed from: a */
    public boolean f278919a;

    /* renamed from: c */
    public boolean f278921c;

    /* renamed from: d */
    public ca3.h f278922d;

    /* renamed from: e */
    public ca3.e f278923e;

    /* renamed from: b */
    public String f278920b = "";

    /* renamed from: f */
    public long f278924f = 0;

    /* renamed from: g */
    public long f278925g = 0;

    /* renamed from: h */
    public long f278926h = 0;

    /* renamed from: i */
    public final l5[] f278927i = {null};

    /* renamed from: j */
    public final LinkedList f278928j = new LinkedList();

    public void k() {
        if (u3.j.a(a3.f181960a, "android.permission.READ_PHONE_STATE") != 0) {
            m2.e("MicroMsg.Music.BaseMusicPlayer", "addPhoneStatusWatcher() not have read_phone_state perm", null);
            return;
        }
        l5[] l5VarArr = this.f278927i;
        if (l5VarArr[0] != null) {
            return;
        }
        synchronized (l5VarArr) {
            l5[] l5VarArr2 = this.f278927i;
            if (l5VarArr2[0] != null) {
                return;
            }
            l5VarArr2[0] = new a(this);
            ((p5) n0.c(p5.class)).aa(this.f278927i[0]);
        }
    }

    public void l(iv0.r rVar) {
        String str;
        Object[] objArr = new Object[1];
        if (rVar == null || (str = rVar.f272608e) == null) {
            str = "";
        }
        objArr[0] = str;
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onCompleteEvent: %s", objArr);
        this.f278920b = "ended";
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 7;
        ikVar.f213156b = rVar;
        ikVar.f213159e = "ended";
        ikVar.f213158d = getDuration();
        ikVar.f213157c = rVar.f272608e;
        ikVar.f213160f = e();
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.b(rVar);
        }
    }

    public void m(iv0.r rVar, int i16) {
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onErrorEvent with errCode:%d", Integer.valueOf(i16));
        this.f278920b = "error";
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 4;
        ikVar.f213156b = rVar;
        ikVar.f213159e = "error";
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        ikVar.f213164j = com.tencent.mm.plugin.music.player.base.m.b(i16);
        ikVar.f213165k = com.tencent.mm.plugin.music.player.base.m.a(i16);
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.s(rVar, i16);
        }
    }

    public void n(iv0.r rVar) {
        String str;
        Object[] objArr = new Object[1];
        if (rVar == null || (str = rVar.f272608e) == null) {
            str = "";
        }
        objArr[0] = str;
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onPauseEvent: %s", objArr);
        this.f278920b = "pause";
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 3;
        ikVar.f213156b = rVar;
        ikVar.f213159e = "pause";
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.j(rVar);
        }
    }

    public void o(iv0.r rVar) {
        String str;
        Object[] objArr = new Object[1];
        if (rVar == null || (str = rVar.f272608e) == null) {
            str = "";
        }
        objArr[0] = str;
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onResumeEvent: %s", objArr);
        this.f278920b = AssetExtension.SCENE_PLAY;
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 1;
        ikVar.f213156b = rVar;
        ikVar.f213159e = AssetExtension.SCENE_PLAY;
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.g(rVar);
        }
    }

    public void p(iv0.r rVar) {
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onSeekToEvent", null);
        this.f278920b = "seeked";
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 8;
        ikVar.f213156b = rVar;
        ikVar.f213159e = "seeked";
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.i(rVar);
        }
    }

    public void q(iv0.r rVar) {
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onStartEvent %b", Boolean.valueOf(i()));
        this.f278920b = AssetExtension.SCENE_PLAY;
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 0;
        ikVar.f213156b = rVar;
        ikVar.f213159e = AssetExtension.SCENE_PLAY;
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.k(rVar);
        }
    }

    public void r(iv0.r rVar) {
        String str;
        Object[] objArr = new Object[1];
        if (rVar == null || (str = rVar.f272608e) == null) {
            str = "";
        }
        objArr[0] = str;
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onStopEvent: %s", objArr);
        this.f278920b = "stop";
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 2;
        ikVar.f213156b = rVar;
        ikVar.f213159e = "stop";
        ikVar.f213158d = getDuration();
        ikVar.f213160f = e();
        boolean z16 = this.f278921c;
        this.f278921c = false;
        ikVar.f213162h = z16;
        musicPlayerEvent.b(Looper.getMainLooper());
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.m(rVar);
        }
    }

    public boolean s() {
        ca3.e eVar = this.f278923e;
        return eVar != null && eVar.requestFocus();
    }

    public boolean t(iv0.r rVar) {
        if (rVar != null) {
            return rVar.V;
        }
        return true;
    }

    public void u(com.tencent.mm.plugin.music.player.base.k kVar) {
        if (kVar == null) {
            return;
        }
        LinkedList linkedList = this.f278928j;
        if (linkedList.contains(kVar)) {
            linkedList.remove(kVar);
        }
    }
}
