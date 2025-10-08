package ev1;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureDecoration;
import com.tencent.mm.plugin.emojicapture.ui.editor.text.FontAnimTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(CaptureContainer captureContainer) {
        super(0);
        this.f224195d = captureContainer;
    }

    @Override // di5.a
    public Object invoke() {
        CaptureContainer captureContainer = this.f224195d;
        captureContainer.f93102g.e();
        vu1.a presenter = captureContainer.getPresenter();
        if (presenter != null) {
            av1.g gVar = (av1.g) presenter;
            m2.j("MicroMsg.CapturePresenter", "stop record " + gVar.f9545e, null);
            av1.b bVar = gVar.f9545e;
            av1.b bVar2 = av1.b.f9535g;
            if (bVar != bVar2) {
                gVar.f9545e = bVar2;
                long j16 = gVar.f9546f;
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                bv1.f fVar = gVar.f9552l;
                if (jElapsedRealtime < 600) {
                    if (fVar != null) {
                        gw0.v vVar = bv1.f.f18235b;
                        if (vVar != null) {
                            vVar.stop(true);
                        }
                        bv1.f.f18235b = null;
                    }
                    gVar.f9545e = av1.b.f9533e;
                } else {
                    Context context = gVar.f9541a;
                    String string = context.getString(R.string.ggc);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    ((cv1.m) gVar.f9543c).f(context, string, true, 0, new av1.d(gVar));
                    CaptureDecoration f93108p = gVar.f9542b.getF93108p();
                    f93108p.f93119v.b();
                    FontAnimTextView fontAnimTextView = f93108p.f93120w;
                    fontAnimTextView.removeCallbacks(fontAnimTextView.f93238g);
                    if (gVar.f9547g) {
                        if (fVar != null) {
                            gw0.v vVar2 = bv1.f.f18235b;
                            if (vVar2 != null) {
                                vVar2.stop(true);
                            }
                            bv1.f.f18235b = null;
                        }
                        gVar.f9553m.d();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EmojiCaptureReporter emojiCaptureReporter = gVar.f9544d;
                    emojiCaptureReporter.f93043f = jCurrentTimeMillis;
                    long j17 = jCurrentTimeMillis - emojiCaptureReporter.f93042e;
                    emojiCaptureReporter.f93048n = j17;
                    EmojiCaptureReporter.b(4, emojiCaptureReporter.f93041d, 0L, j17, 0L, 0L, 0L, 0, 0, emojiCaptureReporter.G);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
