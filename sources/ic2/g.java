package ic2;

import android.content.Context;
import androidx.lifecycle.o;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f269257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f269257d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        o lifecycle;
        h hVar = this.f269257d;
        Context context = hVar.f111732d;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.a(hVar.f269266s);
        }
        return f0.f319900a;
    }
}
