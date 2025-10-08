package qb2;

import java.util.concurrent.ConcurrentHashMap;
import wq4.ar2;

/* loaded from: classes9.dex */
public final class xc {

    /* renamed from: j */
    public static final wc f335132j = new wc(null);

    /* renamed from: k */
    public static final ConcurrentHashMap f335133k = new ConcurrentHashMap();

    /* renamed from: a */
    public final String f335134a;

    /* renamed from: b */
    public final String f335135b;

    /* renamed from: c */
    public final ar2 f335136c;

    /* renamed from: d */
    public final com.tencent.mm.protobuf.g f335137d;

    /* renamed from: e */
    public final com.tencent.mm.protobuf.g f335138e;

    /* renamed from: f */
    public final boolean f335139f;

    /* renamed from: g */
    public final int f335140g;

    /* renamed from: h */
    public final int f335141h;

    /* renamed from: i */
    public final boolean f335142i;

    public xc(String themeId, String themeTag, String cardId, ar2 ar2Var, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, boolean z16, int i16, int i17, boolean z17) {
        kotlin.jvm.internal.o.g(themeId, "themeId");
        kotlin.jvm.internal.o.g(themeTag, "themeTag");
        kotlin.jvm.internal.o.g(cardId, "cardId");
        this.f335134a = themeId;
        this.f335135b = cardId;
        this.f335136c = ar2Var;
        this.f335137d = gVar;
        this.f335138e = gVar2;
        this.f335139f = z16;
        this.f335140g = i16;
        this.f335141h = i17;
        this.f335142i = z17;
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("FinderLiveThemeSpecialBundle[themeId=");
        sb6.append(this.f335134a);
        sb6.append(", cardId=");
        sb6.append(this.f335135b);
        sb6.append(", themeAppearance=");
        ar2 ar2Var = this.f335136c;
        if (ar2Var != null) {
            str = "title:" + ar2Var.f395032e + " subTitle: " + ar2Var.f395034g + " containerType: " + ar2Var.f395040p;
        } else {
            str = null;
        }
        sb6.append(str);
        sb6.append(", cardBuffer=");
        sb6.append(this.f335137d);
        sb6.append(", cardType=");
        sb6.append(this.f335140g);
        sb6.append(", playTogetherLiveType=");
        sb6.append(this.f335141h);
        sb6.append(", enterCheckCache=");
        sb6.append(this.f335142i);
        sb6.append(']');
        return sb6.toString();
    }
}
