package g32;

import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import dl.kc;
import dl.ld;
import wq4.xm2;

/* loaded from: classes2.dex */
public final class y6 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f235819a;

    /* renamed from: b, reason: collision with root package name */
    public final String f235820b;

    /* renamed from: c, reason: collision with root package name */
    public final String f235821c;

    /* renamed from: d, reason: collision with root package name */
    public final int f235822d;

    /* renamed from: e, reason: collision with root package name */
    public final int f235823e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f235824f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f235825g;

    /* renamed from: h, reason: collision with root package name */
    public final xm2 f235826h;

    public y6(boolean z16, String username, String wxUsername, int i16, int i17, Long l16, Long l17, xm2 xm2Var) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(wxUsername, "wxUsername");
        this.f235819a = z16;
        this.f235820b = username;
        this.f235821c = wxUsername;
        this.f235822d = i16;
        this.f235823e = i17;
        this.f235824f = l16;
        this.f235825g = l17;
        this.f235826h = xm2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z16) {
        FinderThanksUpdateEvent finderThanksUpdateEvent;
        boolean z17 = this.f235819a;
        if (z16) {
            z17 = !z17;
        }
        Long l16 = this.f235824f;
        if (l16 != null) {
            long jLongValue = l16.longValue();
            FinderMentionUpdateEvent finderMentionUpdateEvent = new FinderMentionUpdateEvent();
            kc kcVar = finderMentionUpdateEvent.f51651g;
            kcVar.f213408b = jLongValue;
            kcVar.f213410d = 1;
            kcVar.f213409c = z17;
            finderThanksUpdateEvent = finderMentionUpdateEvent;
        } else {
            Long l17 = this.f235825g;
            if (l17 == null) {
                return;
            }
            long jLongValue2 = l17.longValue();
            FinderThanksUpdateEvent finderThanksUpdateEvent2 = new FinderThanksUpdateEvent();
            String str = this.f235821c;
            ld ldVar = finderThanksUpdateEvent2.f51678g;
            ldVar.f213501c = str;
            ldVar.f213499a = jLongValue2;
            ldVar.f213502d = this.f235822d;
            ldVar.f213500b = z17;
            finderThanksUpdateEvent = finderThanksUpdateEvent2;
        }
        finderThanksUpdateEvent.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6)) {
            return false;
        }
        y6 y6Var = (y6) obj;
        return this.f235819a == y6Var.f235819a && kotlin.jvm.internal.o.b(this.f235820b, y6Var.f235820b) && kotlin.jvm.internal.o.b(this.f235821c, y6Var.f235821c) && this.f235822d == y6Var.f235822d && this.f235823e == y6Var.f235823e && kotlin.jvm.internal.o.b(this.f235824f, y6Var.f235824f) && kotlin.jvm.internal.o.b(this.f235825g, y6Var.f235825g) && kotlin.jvm.internal.o.b(this.f235826h, y6Var.f235826h);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.f235819a) * 31) + this.f235820b.hashCode()) * 31) + this.f235821c.hashCode()) * 31) + Integer.hashCode(this.f235822d)) * 31) + Integer.hashCode(this.f235823e)) * 31;
        Long l16 = this.f235824f;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f235825g;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        xm2 xm2Var = this.f235826h;
        return iHashCode3 + (xm2Var != null ? xm2Var.hashCode() : 0);
    }

    public String toString() {
        return "ThankCGIParams(thanked=" + this.f235819a + ", username=" + this.f235820b + ", wxUsername=" + this.f235821c + ", interactionType=" + this.f235822d + ", thankScene=" + this.f235823e + ", mentionId=" + this.f235824f + ", objectId=" + this.f235825g + ", shareUserInfo=" + this.f235826h + ')';
    }

    public /* synthetic */ y6(boolean z16, String str, String str2, int i16, int i17, Long l16, Long l17, xm2 xm2Var, int i18, kotlin.jvm.internal.i iVar) {
        this(z16, str, str2, i16, i17, (i18 & 32) != 0 ? null : l16, (i18 & 64) != 0 ? null : l17, (i18 & 128) != 0 ? null : xm2Var);
    }
}
