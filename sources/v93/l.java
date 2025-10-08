package v93;

import android.os.Looper;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import dl.g0;

/* loaded from: classes13.dex */
public class l implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f380417a;

    public l(i iVar) {
        this.f380417a = iVar;
    }

    public void a(String str) {
        i iVar;
        d0 d0VarO = this.f380417a.o(str);
        if (d0VarO == null) {
            m2.e("MicroMsg.Audio.AudioPlayerMgr", "onStart player is null", null);
            return;
        }
        this.f380417a.v(str, d0VarO);
        synchronized (this.f380417a.f380404p) {
            iVar = this.f380417a;
            iVar.f380405q = false;
        }
        x3.l(iVar.P);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 11;
        g0Var.f212880d = "real_play";
        g0Var.f212879c = str;
        g0Var.f212881e = this.f380417a.m(str);
        audioPlayerEvent.b(Looper.getMainLooper());
    }
}
