package ox0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f322858d = new d1();

    public d1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            m2.j("MicroMsg.OpenIMKefuLocationReqController", "reportLocation success=%s", Boolean.valueOf(zBooleanValue));
        } else {
            m2.e("MicroMsg.OpenIMKefuLocationReqController", "reportLocation success=%s", Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
