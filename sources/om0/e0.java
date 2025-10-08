package om0;

import android.media.MediaFormat;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(r0 r0Var) {
        super(1);
        this.f320701d = r0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MediaFormat mediaFormat = (MediaFormat) obj;
        kotlin.jvm.internal.o.g(mediaFormat, "mediaFormat");
        r0 r0Var = this.f320701d;
        m2.j(r0Var.f320795t, "onFormatChanged, format:" + mediaFormat, null);
        k kVar = r0Var.F;
        if (kVar != null) {
            kVar.j(mediaFormat);
        }
        return oh5.f0.f319900a;
    }
}
