package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final /* synthetic */ class o5 extends kotlin.jvm.internal.m implements di5.l {
    public o5(Object obj) {
        super(1, obj, ScreenCastBigView.class, "showOriDialog", "showOriDialog(I)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ScreenCastBigView screenCastBigView = (ScreenCastBigView) this.receiver;
        int i16 = ScreenCastBigView.f141546m;
        screenCastBigView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "showOriDialog: " + iIntValue, null);
        if (screenCastBigView.f141551h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "showOriDialog: already have showing view", null);
        } else {
            if (1 <= iIntValue && iIntValue < 6) {
                boolean z16 = iIntValue == 1 || iIntValue == 3;
                if (z16 != screenCastBigView.f141552i) {
                    screenCastBigView.f141552i = z16;
                    ah0.v.V(new m5(screenCastBigView));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
