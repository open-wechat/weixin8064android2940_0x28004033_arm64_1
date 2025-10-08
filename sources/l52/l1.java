package l52;

import com.tencent.mm.sdk.platformtools.m2;
import xm2.ha;
import xm2.o9;

/* loaded from: classes2.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ha f295924d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(ha haVar) {
        super(1);
        this.f295924d = haVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 view = (o9) obj;
        kotlin.jvm.internal.o.g(view, "view");
        String videoMediaId = view.getVideoMediaId();
        ha haVar = this.f295924d;
        if (kotlin.jvm.internal.o.b(videoMediaId, haVar != null ? haVar.f424937c : null)) {
            StringBuilder sb6 = new StringBuilder("playVideo, advance pause view, mediaId=");
            sb6.append(haVar != null ? haVar.f424937c : null);
            m2.j("FinderVideoPassive", sb6.toString(), null);
            view.pause();
        }
        return Boolean.FALSE;
    }
}
