package hl2;

import ah0.v;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButtonViewModel$thanksUpdateListener$1;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ld;
import gl.dd;
import hl2.q;
import hl2.r;
import hl2.s;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import sf2.e1;
import wq4.df2;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class s {

    /* renamed from: a */
    public final int f263191a;

    /* renamed from: b */
    public final long f263192b;

    /* renamed from: c */
    public final FinderCommentInfo f263193c;

    /* renamed from: d */
    public final e1 f263194d;

    /* renamed from: e */
    public WeakReference f263195e;

    /* renamed from: f */
    public boolean f263196f;

    /* renamed from: g */
    public final String f263197g;

    /* renamed from: h */
    public final int f263198h;

    /* renamed from: i */
    public final df2 f263199i;

    /* renamed from: j */
    public final xm2 f263200j;

    /* renamed from: k */
    public final FinderThanksButtonViewModel$thanksUpdateListener$1 f263201k;

    public s() {
        this.f263191a = 1;
        this.f263198h = 5;
        FinderThanksButtonViewModel$thanksUpdateListener$1 finderThanksButtonViewModel$thanksUpdateListener$1 = new IListener<FinderThanksUpdateEvent>(this, b0.f50648d) { // from class: com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButtonViewModel$thanksUpdateListener$1

            /* renamed from: d */
            public final WeakReference f120785d;

            public FinderThanksButtonViewModel$thanksUpdateListener$1(s this, b0 b0Var) {
                super(b0Var);
                this.f120785d = new WeakReference(this);
                this.__eventId = 1097932050;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ld ldVar;
                String str;
                FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                o.g(event, "event");
                s sVar = (s) this.f120785d.get();
                if (sVar == null || (ldVar = event.f51678g) == null) {
                    return false;
                }
                int i16 = ldVar.f213502d;
                String str2 = sVar.f263197g;
                long j16 = sVar.f263192b;
                if (i16 != 6) {
                    if (i16 != 7 || (str = ldVar.f213501c) == null) {
                        return false;
                    }
                    long j17 = ldVar.f213499a;
                    if (j16 != j17 || !o.b(str, str2)) {
                        return false;
                    }
                    v.V(new r(j17, str, event, sVar));
                    return false;
                }
                String str3 = ldVar.f213501c;
                if (str3 == null) {
                    return false;
                }
                long j18 = ldVar.f213499a;
                if (j16 != j18 || !o.b(str3, str2)) {
                    return false;
                }
                v.V(new q(j18, str3, event, sVar));
                return false;
            }
        };
        this.f263201k = finderThanksButtonViewModel$thanksUpdateListener$1;
        finderThanksButtonViewModel$thanksUpdateListener$1.alive();
    }

    public s(boolean z16, long j16, String wxUsername, int i16, t delegate, FinderCommentInfo finderCommentInfo, e1 e1Var, int i17, df2 df2Var, xm2 xm2Var) {
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f263191a = 1;
        this.f263198h = 5;
        FinderThanksButtonViewModel$thanksUpdateListener$1 finderThanksButtonViewModel$thanksUpdateListener$1 = new IListener<FinderThanksUpdateEvent>(this, b0.f50648d) { // from class: com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButtonViewModel$thanksUpdateListener$1

            /* renamed from: d */
            public final WeakReference f120785d;

            public FinderThanksButtonViewModel$thanksUpdateListener$1(s this, b0 b0Var) {
                super(b0Var);
                this.f120785d = new WeakReference(this);
                this.__eventId = 1097932050;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ld ldVar;
                String str;
                FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                o.g(event, "event");
                s sVar = (s) this.f120785d.get();
                if (sVar == null || (ldVar = event.f51678g) == null) {
                    return false;
                }
                int i162 = ldVar.f213502d;
                String str2 = sVar.f263197g;
                long j162 = sVar.f263192b;
                if (i162 != 6) {
                    if (i162 != 7 || (str = ldVar.f213501c) == null) {
                        return false;
                    }
                    long j17 = ldVar.f213499a;
                    if (j162 != j17 || !o.b(str, str2)) {
                        return false;
                    }
                    v.V(new r(j17, str, event, sVar));
                    return false;
                }
                String str3 = ldVar.f213501c;
                if (str3 == null) {
                    return false;
                }
                long j18 = ldVar.f213499a;
                if (j162 != j18 || !o.b(str3, str2)) {
                    return false;
                }
                v.V(new q(j18, str3, event, sVar));
                return false;
            }
        };
        this.f263201k = finderThanksButtonViewModel$thanksUpdateListener$1;
        finderThanksButtonViewModel$thanksUpdateListener$1.alive();
        this.f263192b = j16;
        this.f263196f = z16;
        this.f263191a = i16;
        this.f263197g = wxUsername;
        this.f263193c = finderCommentInfo;
        this.f263194d = e1Var;
        this.f263198h = i17;
        this.f263199i = df2Var;
        this.f263200j = xm2Var;
        this.f263195e = new WeakReference(delegate);
        m2.j("FinderThanksButtonViewModel", "init with isThank:" + z16 + ", feedId:" + j16 + ", wxUsername:" + wxUsername + ", interactionType:" + i16 + ", commentInfo:" + finderCommentInfo + ", likeInfo:" + e1Var + ", thankForwardScene:" + i17 + ", thankInfo:" + df2Var + ", shareUserInfo:" + xm2Var, null);
    }

    public s(dd mention, t delegate) {
        kotlin.jvm.internal.o.g(mention, "mention");
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f263191a = 1;
        this.f263198h = 5;
        FinderThanksButtonViewModel$thanksUpdateListener$1 finderThanksButtonViewModel$thanksUpdateListener$1 = new IListener<FinderThanksUpdateEvent>(this, b0.f50648d) { // from class: com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButtonViewModel$thanksUpdateListener$1

            /* renamed from: d */
            public final WeakReference f120785d;

            public FinderThanksButtonViewModel$thanksUpdateListener$1(s this, b0 b0Var) {
                super(b0Var);
                this.f120785d = new WeakReference(this);
                this.__eventId = 1097932050;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ld ldVar;
                String str;
                FinderThanksUpdateEvent event = (FinderThanksUpdateEvent) iEvent;
                o.g(event, "event");
                s sVar = (s) this.f120785d.get();
                if (sVar == null || (ldVar = event.f51678g) == null) {
                    return false;
                }
                int i162 = ldVar.f213502d;
                String str2 = sVar.f263197g;
                long j162 = sVar.f263192b;
                if (i162 != 6) {
                    if (i162 != 7 || (str = ldVar.f213501c) == null) {
                        return false;
                    }
                    long j17 = ldVar.f213499a;
                    if (j162 != j17 || !o.b(str, str2)) {
                        return false;
                    }
                    v.V(new r(j17, str, event, sVar));
                    return false;
                }
                String str3 = ldVar.f213501c;
                if (str3 == null) {
                    return false;
                }
                long j18 = ldVar.f213499a;
                if (j162 != j18 || !o.b(str3, str2)) {
                    return false;
                }
                v.V(new q(j18, str3, event, sVar));
                return false;
            }
        };
        this.f263201k = finderThanksButtonViewModel$thanksUpdateListener$1;
        finderThanksButtonViewModel$thanksUpdateListener$1.alive();
        this.f263196f = (mention.field_extFlag & 32) > 0;
        this.f263195e = new WeakReference(delegate);
        m2.j("FinderThanksButtonViewModel", "init with mention:" + mention, null);
    }
}
