package iv0;

import com.tencent.mm.autogen.events.MusicActionEvent;
import dl.fk;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f272594d;

    public c(p pVar) {
        this.f272594d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 13;
        fkVar.f212813h = this.f272594d;
        musicActionEvent.e();
    }
}
