package od4;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class z extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318855a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(OpenGlRender openGlRender, Looper looper) {
        super(looper);
        this.f318855a = openGlRender;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f318855a.j();
    }
}
