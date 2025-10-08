package iv0;

import com.tencent.mm.autogen.events.MusicActionEvent;
import dl.fk;

/* loaded from: classes9.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f272595d;

    public j(r rVar) {
        this.f272595d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 6;
        fkVar.f212807b = this.f272595d;
        musicActionEvent.e();
    }
}
