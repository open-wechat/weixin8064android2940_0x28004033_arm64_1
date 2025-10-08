package sc4;

import com.tencent.mm.plugin.vlog.ui.video.remux.work.RemuxBackgroundWork;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rd5.t0;

/* loaded from: classes4.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemuxBackgroundWork f354779d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f354780e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(RemuxBackgroundWork remuxBackgroundWork, Continuation continuation) {
        super(2);
        this.f354779d = remuxBackgroundWork;
        this.f354780e = continuation;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        o.g(errMsg, "errMsg");
        m2.j(this.f354779d.f166050o, "export callback " + Thread.currentThread().getName(), null);
        String strC = this.f354779d.f8141e.f8148b.c("KEY_EXPORT_BACKGROUND_WORK_TAG_ID");
        m2.j(this.f354779d.f166050o, "export callback >> code: " + iIntValue + ", errMsg: " + errMsg + ", workTagId: " + strC, null);
        ((t0) t0.f344539d).h(new b(this.f354779d, strC, this.f354780e, iIntValue), "sns_background_thread");
        return f0.f319900a;
    }
}
