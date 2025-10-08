package jm2;

import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.kc;
import dl.ld;
import g32.j3;
import g32.y6;
import wq4.al2;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class a2 extends r {

    /* renamed from: d */
    public final String f281059d;

    /* renamed from: e */
    public final String f281060e;

    /* renamed from: f */
    public final int f281061f;

    /* renamed from: g */
    public final int f281062g;

    /* renamed from: h */
    public final int f281063h;

    /* renamed from: i */
    public final al2 f281064i;

    /* renamed from: j */
    public final xm2 f281065j;

    /* renamed from: k */
    public Long f281066k;

    /* renamed from: l */
    public Long f281067l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(String username, String wxUsername, int i16, int i17, int i18, al2 al2Var, xm2 xm2Var) {
        super(null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        this.f281059d = username;
        this.f281060e = wxUsername;
        this.f281061f = i16;
        this.f281062g = i17;
        this.f281063h = i18;
        this.f281064i = al2Var;
        this.f281065j = xm2Var;
    }

    @Override // jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.a(callback);
        new j3(new y6(this.f281061f == 1, this.f281059d, this.f281060e, this.f281062g, this.f281063h, this.f281066k, this.f281067l, this.f281065j), this.f281064i).j().K(new z1(callback, this));
    }

    @Override // jm2.r
    public String c() {
        return "id_" + this.f281059d + '_' + this.f281060e + '_' + this.f281066k + '_' + this.f281067l + '_' + this.f281063h + '_' + this.f281061f + '_' + this.f281062g;
    }

    public final IEvent d(boolean z16) {
        boolean z17 = this.f281061f == 1;
        if (!z16) {
            z17 = !z17;
        }
        Long l16 = this.f281066k;
        if (l16 != null) {
            long jLongValue = l16.longValue();
            FinderMentionUpdateEvent finderMentionUpdateEvent = new FinderMentionUpdateEvent();
            kc kcVar = finderMentionUpdateEvent.f51651g;
            kcVar.f213408b = jLongValue;
            kcVar.f213410d = 1;
            kcVar.f213409c = z17;
            return finderMentionUpdateEvent;
        }
        Long l17 = this.f281067l;
        if (l17 == null) {
            return null;
        }
        long jLongValue2 = l17.longValue();
        FinderThanksUpdateEvent finderThanksUpdateEvent = new FinderThanksUpdateEvent();
        String str = this.f281060e;
        ld ldVar = finderThanksUpdateEvent.f51678g;
        ldVar.f213501c = str;
        ldVar.f213499a = jLongValue2;
        ldVar.f213502d = this.f281062g;
        ldVar.f213500b = z17;
        return finderThanksUpdateEvent;
    }

    public String toString() {
        return "action_" + this.f281059d + '_' + this.f281060e + '_' + this.f281061f + '_' + this.f281177c + '_' + this.f281066k + '_' + this.f281067l + '_' + this.f281063h + '_' + this.f281062g;
    }

    public /* synthetic */ a2(String str, String str2, int i16, int i17, int i18, al2 al2Var, xm2 xm2Var, int i19, kotlin.jvm.internal.i iVar) {
        this(str, str2, i16, i17, i18, (i19 & 32) != 0 ? null : al2Var, (i19 & 64) != 0 ? null : xm2Var);
    }
}
