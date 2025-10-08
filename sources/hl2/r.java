package hl2;

import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ld;
import java.lang.ref.WeakReference;
import oh5.f0;
import wq4.df2;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f263189f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f263190g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(long j16, String str, FinderThanksUpdateEvent finderThanksUpdateEvent, s sVar) {
        super(0);
        this.f263187d = j16;
        this.f263188e = str;
        this.f263189f = finderThanksUpdateEvent;
        this.f263190g = sVar;
    }

    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    @Override // di5.a
    public Object invoke() {
        t tVar;
        m2.j("FinderThanksButtonViewModel", "thank forward UpdateListener event objectID:" + this.f263187d + " wxUsername:" + this.f263188e, null);
        ld ldVar = this.f263189f.f51678g;
        ?? r06 = (ldVar == null || !ldVar.f213500b) ? 0 : 1;
        s sVar = this.f263190g;
        sVar.f263196f = r06;
        df2 df2Var = sVar.f263199i;
        if (df2Var != null) {
            df2Var.set(1, Integer.valueOf((int) r06));
        }
        WeakReference weakReference = sVar.f263195e;
        if (weakReference != null && (tVar = (t) weakReference.get()) != null) {
            ((FinderThanksButton) tVar).G();
        }
        return f0.f319900a;
    }
}
