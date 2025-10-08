package ca3;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public List f21335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f21336e;

    public y(z zVar, v vVar) {
        this.f21336e = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA = pa3.c.a(this.f21336e.p());
        int i16 = this.f21336e.f21338d;
        boolean z16 = false;
        for (int i17 = 0; i17 < this.f21335d.size(); i17++) {
            if (((String) this.f21335d.get(i17)).equals(strA)) {
                z16 = true;
                i16 = i17;
            }
        }
        if (z16) {
            synchronized (this.f21336e.f21341g) {
                for (int i18 = i16 + 1; i18 < this.f21335d.size(); i18++) {
                    ((ArrayList) this.f21336e.f21339e).add((String) this.f21335d.get(i18));
                }
                for (int i19 = 0; i19 < i16; i19++) {
                    ((ArrayList) this.f21336e.f21339e).add((String) this.f21335d.get(i19));
                }
            }
            m2.j("MicroMsg.Music.MusicWechatPrivateLogic", "GetMusicWrapperListTask currentMusicSize=%d currentMusicIndex=%d", Integer.valueOf(((ArrayList) this.f21336e.f21339e).size()), Integer.valueOf(this.f21336e.f21338d));
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            musicPlayerEvent.f51857g.f213155a = 5;
            musicPlayerEvent.e();
        }
    }
}
