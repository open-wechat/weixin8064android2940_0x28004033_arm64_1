package q82;

import android.view.View;
import com.tencent.trtc.TRTCCloud;
import s82.u;

/* loaded from: classes14.dex */
public final class l implements c {

    /* renamed from: a */
    public final TRTCCloud f333650a;

    /* renamed from: b */
    public final p82.d f333651b;

    /* renamed from: c */
    public final int f333652c;

    /* renamed from: d */
    public ae2.q f333653d;

    /* renamed from: e */
    public String f333654e;

    /* renamed from: f */
    public j f333655f;

    /* renamed from: g */
    public j f333656g;

    public l(TRTCCloud trtcCloud, p82.d service) {
        kotlin.jvm.internal.o.g(trtcCloud, "trtcCloud");
        kotlin.jvm.internal.o.g(service, "service");
        this.f333650a = trtcCloud;
        this.f333651b = service;
        this.f333652c = View.generateViewId();
        this.f333654e = "KTVBgmPlayer";
    }

    @Override // q82.c
    public void a(float f16) {
        j jVar = this.f333655f;
        if (jVar != null) {
            jVar.f333648g.f333650a.getAudioEffectManager().setMusicPitch(jVar.f333643b.f333625a, f16);
        }
        j jVar2 = this.f333656g;
        if (jVar2 != null) {
            jVar2.f333648g.f333650a.getAudioEffectManager().setMusicPitch(jVar2.f333643b.f333625a, f16);
        }
    }

    @Override // q82.c
    public void b(b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        j jVar = this.f333655f;
        if (jVar != null) {
            jVar.f333644c = listener;
        }
    }

    @Override // q82.c
    public boolean c() {
        j jVar = this.f333655f;
        return jVar != null && jVar.f333646e;
    }

    @Override // q82.c
    public void d(p channel, ae2.q songData) {
        kotlin.jvm.internal.o.g(channel, "channel");
        kotlin.jvm.internal.o.g(songData, "songData");
        StringBuilder sb6 = new StringBuilder("KTVBgmPlayer_");
        ae2.q qVar = this.f333653d;
        j jVar = null;
        sb6.append(qVar != null ? qVar.a() : null);
        sb6.append('_');
        int i16 = this.f333652c;
        sb6.append(i16);
        this.f333654e = sb6.toString();
        this.f333653d = songData;
        String strA = songData.a();
        int iGenerateViewId = View.generateViewId() + i16;
        ae2.o oVar = songData.f2679c;
        this.f333655f = new j(this, strA, new a(iGenerateViewId, oVar.f2672b));
        String str = oVar.f2673c;
        if (str != null) {
            j jVar2 = oVar.f2671a ? new j(this, songData.a(), new a(i16 + View.generateViewId(), str)) : null;
            if (jVar2 != null) {
                jVar = jVar2;
            }
        }
        this.f333656g = jVar;
        j jVar3 = this.f333655f;
        if (jVar3 != null) {
            jVar3.f();
        }
        j jVar4 = this.f333656g;
        if (jVar4 != null) {
            jVar4.f();
        }
        e(channel);
    }

    @Override // q82.c
    public void destroy() {
        j jVar = this.f333655f;
        if (jVar != null) {
            jVar.a();
        }
        j jVar2 = this.f333656g;
        if (jVar2 != null) {
            jVar2.a();
        }
    }

    @Override // q82.c
    public void e(p channel) {
        kotlin.jvm.internal.o.g(channel, "channel");
        int i16 = k.f333649a[channel.ordinal()];
        p82.d dVar = this.f333651b;
        if (i16 == 1) {
            j jVar = this.f333655f;
            if (jVar != null) {
                jVar.d(0);
            }
            j jVar2 = this.f333655f;
            if (jVar2 != null) {
                jVar2.e(0);
            }
            j jVar3 = this.f333656g;
            if (jVar3 != null) {
                jVar3.d(((u) dVar).a());
            }
            j jVar4 = this.f333656g;
            if (jVar4 != null) {
                jVar4.e(((u) dVar).a());
                return;
            }
            return;
        }
        j jVar5 = this.f333655f;
        if (jVar5 != null) {
            jVar5.d(((u) dVar).a());
        }
        j jVar6 = this.f333655f;
        if (jVar6 != null) {
            jVar6.e(((u) dVar).a());
        }
        j jVar7 = this.f333656g;
        if (jVar7 != null) {
            jVar7.d(0);
        }
        j jVar8 = this.f333656g;
        if (jVar8 != null) {
            jVar8.e(0);
        }
    }

    @Override // q82.c
    public long f() {
        j jVar = this.f333655f;
        if (jVar != null) {
            return jVar.f333648g.f333650a.getAudioEffectManager().getMusicCurrentPosInMS(jVar.f333643b.f333625a);
        }
        return 0L;
    }

    @Override // q82.c
    public boolean isPlaying() {
        j jVar = this.f333655f;
        return jVar != null && jVar.f333647f;
    }

    @Override // q82.c
    public void pause() {
        j jVar = this.f333655f;
        if (jVar != null) {
            jVar.b();
        }
        j jVar2 = this.f333656g;
        if (jVar2 != null) {
            jVar2.b();
        }
    }

    @Override // q82.c
    public void resume() {
        j jVar = this.f333655f;
        if (jVar != null) {
            jVar.c();
        }
        j jVar2 = this.f333656g;
        if (jVar2 != null) {
            jVar2.c();
        }
    }

    @Override // q82.c
    public void setVolume(int i16) {
        if (!((u) this.f333651b).d()) {
            j jVar = this.f333655f;
            if (jVar != null) {
                jVar.d(i16);
            }
            j jVar2 = this.f333655f;
            if (jVar2 != null) {
                jVar2.e(i16);
                return;
            }
            return;
        }
        j jVar3 = this.f333655f;
        if (jVar3 != null) {
            jVar3.d(0);
        }
        j jVar4 = this.f333655f;
        if (jVar4 != null) {
            jVar4.e(0);
        }
        j jVar5 = this.f333656g;
        if (jVar5 != null) {
            jVar5.d(i16);
        }
        j jVar6 = this.f333656g;
        if (jVar6 != null) {
            jVar6.e(i16);
        }
    }
}
