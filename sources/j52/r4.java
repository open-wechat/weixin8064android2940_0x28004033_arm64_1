package j52;

import android.content.res.Resources;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import org.json.JSONException;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f277211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(d5 d5Var) {
        super(3);
        this.f277211d = d5Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, Resources.NotFoundException {
        kf1 kf1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String id6 = (String) obj2;
        String url = (String) obj3;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRemindRestric", "checkRestrictConsume: " + zBooleanValue + " id: " + id6 + " url: " + url, null);
        if (zBooleanValue) {
            if (!(url.length() == 0)) {
                d5 d5Var = this.f277211d;
                MMSwitchBtn mMSwitchBtn = d5Var.f276961d;
                if (mMSwitchBtn == null) {
                    kotlin.jvm.internal.o.o("switchBtn");
                    throw null;
                }
                mMSwitchBtn.setCheck(true);
                d5.B3(d5Var, true);
                q02 q02Var = d5Var.f276967m;
                d5Var.f276969o.w(id6, url, (q02Var == null || (kf1Var = (kf1) q02Var.getCustom(2)) == null) ? 0L : kf1Var.getLong(1));
            }
        }
        return oh5.f0.f319900a;
    }
}
