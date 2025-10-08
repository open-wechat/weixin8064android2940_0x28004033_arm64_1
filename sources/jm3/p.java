package jm3;

import android.content.Context;
import com.tencent.mm.plugin.ringtone.uic.y1;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlinx.coroutines.y0;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f281328d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cm3.i f281329e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f281330f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f281331g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f281332h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y1 f281333i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f281334m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f281335n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f281336o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, cm3.i iVar, di5.p pVar, long j16, int i16, y1 y1Var, String str, boolean z16, int i17) {
        super(3);
        this.f281328d = context;
        this.f281329e = iVar;
        this.f281330f = pVar;
        this.f281331g = j16;
        this.f281332h = i16;
        this.f281333i = y1Var;
        this.f281334m = str;
        this.f281335n = z16;
        this.f281336o = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String toFriend = (String) obj2;
        o3 dialog = (o3) obj3;
        kotlin.jvm.internal.o.g(toFriend, "toFriend");
        kotlin.jvm.internal.o.g(dialog, "dialog");
        return kotlinx.coroutines.l.d(y0.b(), null, null, new o(toFriend, this.f281328d, this.f281329e, zBooleanValue, dialog, this.f281330f, this.f281331g, this.f281332h, this.f281333i, this.f281334m, this.f281335n, this.f281336o, null), 3, null);
    }
}
