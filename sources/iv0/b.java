package iv0;

import com.tencent.mm.autogen.events.MusicActionEvent;
import dl.fk;
import java.util.List;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f272592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f272593e;

    public b(List list, boolean z16) {
        this.f272592d = list;
        this.f272593e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicActionEvent musicActionEvent = new MusicActionEvent();
        fk fkVar = musicActionEvent.f51854g;
        fkVar.f212806a = 5;
        fkVar.f212808c = this.f272592d;
        fkVar.f212810e = this.f272593e;
        musicActionEvent.e();
    }
}
