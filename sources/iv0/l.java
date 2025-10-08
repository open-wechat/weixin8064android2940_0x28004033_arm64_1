package iv0;

import com.tencent.mm.autogen.events.MusicActionEvent;
import dl.fk;
import java.util.List;

/* loaded from: classes9.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f272597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272598e;

    public l(List list, int i16) {
        this.f272597d = list;
        this.f272598e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 4;
        fkVar.f212808c = this.f272597d;
        fkVar.f212809d = this.f272598e;
        musicActionEvent.e();
    }
}
