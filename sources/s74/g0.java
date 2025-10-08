package s74;

import android.view.View;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.z f353592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f353593e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(qa0.z zVar, View view) {
        super(0);
        this.f353592d = zVar;
        this.f353593e = view;
    }

    @Override // di5.a
    public Object invoke() {
        qa0.z zVar = this.f353592d;
        if (zVar != null) {
            int i16 = zVar.f334043b | (-16777216);
            boolean zC = oj.C();
            View view = this.f353593e;
            if (zC) {
                if (view != null) {
                    view.setBackgroundColor(x3.b.c(i16, -16777216, 0.5f));
                }
            } else if (view != null) {
                view.setBackgroundColor(i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
