package js0;

import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m7 f283609d;

    /* renamed from: e */
    public final /* synthetic */ String f283610e;

    /* renamed from: f */
    public final /* synthetic */ String f283611f;

    /* renamed from: g */
    public final /* synthetic */ int f283612g;

    /* renamed from: h */
    public final /* synthetic */ boolean f283613h;

    /* renamed from: i */
    public final /* synthetic */ String f283614i;

    /* renamed from: m */
    public final /* synthetic */ boolean f283615m;

    /* renamed from: n */
    public final /* synthetic */ boolean f283616n;

    /* renamed from: o */
    public final /* synthetic */ boolean f283617o;

    /* renamed from: p */
    public final /* synthetic */ boolean f283618p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(m7 m7Var, String str, String str2, int i16, boolean z16, String str3, boolean z17, boolean z18, boolean z19, boolean z26, Continuation continuation) {
        super(2, continuation);
        this.f283609d = m7Var;
        this.f283610e = str;
        this.f283611f = str2;
        this.f283612g = i16;
        this.f283613h = z16;
        this.f283614i = str3;
        this.f283615m = z17;
        this.f283616n = z18;
        this.f283617o = z19;
        this.f283618p = z26;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f283609d, this.f283610e, this.f283611f, this.f283612g, this.f283613h, this.f283614i, this.f283615m, this.f283616n, this.f283617o, this.f283618p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m2 m2Var = (m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j(this.f283609d.f283623d, "markSCWillStartPreviewing: templateID=" + this.f283610e + ", templateTabID=" + this.f283611f + ", templateIndex=" + this.f283612g + ", isTemplateSelectDefault=" + this.f283613h + ", musicID=" + this.f283614i + ", isFrontFacingCamera=" + this.f283615m + ", isMicrophoneOpened=" + this.f283616n + ", isFavorite=" + this.f283617o + ", isAIGC=" + this.f283618p, null);
        this.f283609d.B = this.f283615m;
        MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283609d.f283626g;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (mJPublisherSessionMetrics != null) {
            mJPublisherSessionMetrics.S(this.f283610e, this.f283611f, this.f283612g, this.f283613h, this.f283614i, this.f283615m, this.f283616n, this.f283617o, this.f283618p);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f283609d.f283623d, "mjPublisherSessionMetrics is null. Please call initMetrics() first.", null);
        }
        return f0Var2;
    }
}
