package us0;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f375345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, AppCompatActivity appCompatActivity) {
        super(1);
        this.f375344d = maasFakeVideoPlayUIC;
        this.f375345e = appCompatActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375344d;
        if (!zBooleanValue) {
            maasFakeVideoPlayUIC.f("start play error");
        } else if (!maasFakeVideoPlayUIC.f65721p) {
            maasFakeVideoPlayUIC.f65721p = true;
            AppCompatActivity activity = this.f375345e;
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            boolean z16 = ((k) zVar.a(activity).a(k.class)).f375306r;
            String str = maasFakeVideoPlayUIC.f65712d;
            if (z16) {
                m2.j(str, "first frame >> ani is end", null);
                k kVar = (k) zVar.a(activity).a(k.class);
                kVar.getClass();
                m2.j("MicroMsg.Maas.FakeVideoAniUIC", "setThumbViewVisible >> 8, " + kVar.f375306r, null);
                if (kVar.f375306r) {
                    Object value = ((oh5.n) kVar.f375298g).getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    ((ImageView) value).setVisibility(8);
                }
            } else {
                m2.j(str, "first frame >> but ani is no end", null);
                maasFakeVideoPlayUIC.E3();
            }
        }
        gs4.a aVar = (gs4.a) n0.c(gs4.a.class);
        int i16 = maasFakeVideoPlayUIC.f65715g ? 2 : 1;
        kotlin.jvm.internal.o.d(aVar);
        gs4.a.mh(aVar, 34, i16, "", 0, 0, 0, 0L, 0L, 0L, 0L, 0, null, Boolean.valueOf(zBooleanValue), null, null, 28664, null);
        return oh5.f0.f319900a;
    }
}
