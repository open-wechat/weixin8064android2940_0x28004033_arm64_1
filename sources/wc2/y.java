package wc2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import oh5.f0;
import org.json.JSONException;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f390531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(e0 e0Var) {
        super(3);
        this.f390531d = e0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, Resources.NotFoundException {
        kf1 kf1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String id6 = (String) obj2;
        String url = (String) obj3;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("RestrictConsumeSettingHelper", "checkRestrictConsume: " + zBooleanValue + " id: " + id6 + " url: " + url, null);
        if (zBooleanValue) {
            if (!(url.length() == 0)) {
                e0 e0Var = this.f390531d;
                MMSwitchBtn mMSwitchBtn = e0Var.f390468g;
                if (mMSwitchBtn == null) {
                    kotlin.jvm.internal.o.o("switchBtn");
                    throw null;
                }
                mMSwitchBtn.setCheck(true);
                e0.a(e0Var, true);
                e0Var.f390466e.invoke(Boolean.FALSE);
                q02 q02Var = e0Var.f390470i;
                e0Var.f390471j.w(id6, url, (q02Var == null || (kf1Var = (kf1) q02Var.getCustom(2)) == null) ? 0L : kf1Var.getLong(1));
            }
        }
        return f0.f319900a;
    }
}
