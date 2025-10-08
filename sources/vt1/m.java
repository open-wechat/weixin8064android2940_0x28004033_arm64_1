package vt1;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ s f386040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar) {
        super(2);
        this.f386040d = sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        m2.j("MicroMsg.VideoRenderViewController", "onVideoSizeChanged: " + jLongValue + " * " + jLongValue2, null);
        ((g3) this.f386040d.f386020d).i(new Size((int) jLongValue, (int) jLongValue2));
        return f0.f319900a;
    }
}
