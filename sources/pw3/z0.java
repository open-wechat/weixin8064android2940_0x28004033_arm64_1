package pw3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import vr.v1;

/* loaded from: classes4.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f331608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(String str) {
        super(2);
        this.f331608d = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getWithTaText$clickCb$1");
        Context context = (Context) obj;
        String username = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getWithTaText$clickCb$1");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        if (context instanceof SnsTimeLineUI) {
            lp1.g.f299044a.q("MomentsTogetherTailActionTimeline", this.f331608d, "ClickCount", 1, jp1.u.f281697e);
        } else {
            lp1.g.f299044a.q("MomentsTogetherTailActionFeed", this.f331608d, "ClickCount", 1, jp1.u.f281697e);
        }
        SnsMethodCalculate.markStartTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        Intent intent = new Intent();
        intent.putExtra("Contact_User", username);
        intent.putExtra("Contact_Scene", 0);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 61);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, context);
        SnsMethodCalculate.markEndTimeMs("startProfile", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getWithTaText$clickCb$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion$getWithTaText$clickCb$1");
        return f0Var;
    }
}
