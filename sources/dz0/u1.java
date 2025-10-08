package dz0;

import android.content.Context;
import android.text.Spannable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.rj;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Spannable f217407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f217409f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f217410g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d2 f217411h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Spannable spannable, long j16, long j17, Context context, d2 d2Var) {
        super(3);
        this.f217407d = spannable;
        this.f217408e = j16;
        this.f217409f = j17;
        this.f217410g = context;
        this.f217411h = d2Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String nickname = (String) obj3;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        this.f217407d.setSpan(new rj(nickname, com.tencent.mm.sdk.platformtools.a3.a(R.color.f35954qk), com.tencent.mm.sdk.platformtools.a3.a(R.color.BW_0_Alpha_0_2), false, false, new t1(this.f217408e, this.f217409f, this.f217410g, this.f217411h), 16, null), iIntValue, iIntValue2, 17);
        return oh5.f0.f319900a;
    }
}
