package vi2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(p2 p2Var) {
        super(0);
        this.f382375d = p2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        p2 p2Var = this.f382375d;
        AppCompatActivity activity = p2Var.getActivity();
        yt4.g0 business = yt4.g0.f439603n;
        r1 r1Var = new r1(p2Var);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(business, "business");
        String strE = np2.c.e(activity);
        if (j42.r.c(b32.h.f11556a.b(strE))) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiHelper", "[checkMaterialPoiSwitch] business:" + business + ", get material is enable", null);
            r1Var.invoke(Boolean.TRUE);
        } else {
            int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.V6).getValue()).p()).intValue();
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_MATERIAL_POI_SWITCH_DIALOG_CLOSE_TIME_INT_SYNC, 0);
            if (iR >= iIntValue) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiHelper", "[checkMaterialPoiSwitch] business:" + business + ", reach max time, closeMax:" + iIntValue, null);
                r1Var.invoke(Boolean.FALSE);
            } else {
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                String string = activity.getResources().getString(R.string.mga);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                bv4.m mVarC = bv4.n0.c(g90.e.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                if (!((Boolean) fu4.t.f233727a.h(activity, yt4.h0.IMAGE_LOCATION_DATA, business, null, new q22.b(business, f0Var, r1Var, iR, strE), string).f319907d).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiHelper", "[checkMaterialPoiSwitch] business:" + business + ", show dialog false", null);
                    r1Var.invoke(Boolean.FALSE);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
