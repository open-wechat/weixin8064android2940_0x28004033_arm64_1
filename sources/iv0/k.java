package iv0;

import com.tencent.mm.autogen.events.MusicActionEvent;
import dl.fk;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f272596d;

    public k(r rVar) {
        this.f272596d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 0;
        fkVar.f212807b = this.f272596d;
        musicActionEvent.e();
    }
}
