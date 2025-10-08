package wk0;

import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f392736d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar) {
        super(0);
        this.f392736d = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = this.f392736d;
        if (uVar.f392748i && !uVar.f392747h) {
            if (uVar.f392750k == null) {
                uVar.f392750k = new p(uVar);
            }
            ImageView imageView = uVar.f392744e;
            imageView.removeCallbacks(uVar.f392750k);
            imageView.postDelayed(uVar.f392750k, 300L);
            m2.j("MicroMsg.MagicSclViewCoverLogic", "CoverLogic, surface update after scl remove cover", null);
        }
        return f0.f319900a;
    }
}
