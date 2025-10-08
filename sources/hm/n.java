package hm;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import r53.v2;
import r53.w2;
import rd5.t0;
import wq4.ig;
import wq4.kd;
import wq4.o7;
import wq4.oh5;
import wq4.tw;

/* loaded from: classes4.dex */
public final class n implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w2 f263283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f263284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f263285c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f263286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f263287e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f263288f;

    public n(w2 w2Var, MMFragmentActivity mMFragmentActivity, Context context, v2 v2Var, kotlin.jvm.internal.h0 h0Var, s sVar) {
        this.f263283a = w2Var;
        this.f263284b = mMFragmentActivity;
        this.f263285c = context;
        this.f263286d = v2Var;
        this.f263287e = h0Var;
        this.f263288f = sVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) throws ClassNotFoundException {
        o7 o7Var;
        String str2;
        kd baseResponse;
        oh5 oh5Var;
        o7 o7Var2;
        o7 o7Var3;
        String str3;
        m2.j("MicroMsg.ChatRoomOpenService", "GetCheckAppBindResp: errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
        ah0.v.V(new k(this.f263287e));
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66621b.f66604a : null;
        tw twVar = fVar instanceof tw ? (tw) fVar : null;
        boolean z16 = true;
        if (i16 != 0 || i17 != 0 || twVar == null) {
            String str4 = (twVar == null || (o7Var3 = twVar.f411111f) == null) ? null : o7Var3.f406351d;
            if (str4 != null && str4.length() != 0) {
                z16 = false;
            }
            String string = z16 ? this.f263285c.getString(R.string.f46802ay2) : (twVar == null || (o7Var = twVar.f411111f) == null) ? null : o7Var.f406351d;
            if (twVar == null || (o7Var2 = twVar.f411111f) == null || (str2 = o7Var2.f406352e) == null) {
                str2 = (twVar == null || (baseResponse = twVar.getBaseResponse()) == null || (oh5Var = baseResponse.f403045e) == null) ? null : oh5Var.f406577d;
                if (str2 == null) {
                    str2 = string;
                }
            }
            v2 v2Var = this.f263286d;
            if (v2Var != null) {
                v2Var.a(false, str2, null);
            }
            ((t0) t0.f344539d).B(new m(this.f263284b, string, str2));
            return;
        }
        m2.j("MicroMsg.ChatRoomOpenService", "GetCheckAppBindResp Success", null);
        w2 w2Var = this.f263283a;
        w2Var.f342450i = twVar.f411109d;
        ig igVar = twVar.f411110e;
        if (igVar == null || (str3 = igVar.f401558e) == null) {
            str3 = "";
        }
        w2Var.f342449h = str3;
        Intent intent = new Intent();
        MMFragmentActivity mMFragmentActivity = this.f263284b;
        w2 w2Var2 = this.f263283a;
        intent.setClassName(mMFragmentActivity, "com.tencent.mm.ui.contact.GroupCardSelectUI");
        intent.putExtra("group_select_type", true);
        intent.putExtra("group_select_only_need_self_owner", true);
        intent.putExtra("group_select_need_result", true);
        intent.putExtra("group_select_show_create_new_group", true);
        intent.putExtra("group_select_should_intercept", true);
        intent.putExtra("key_bind_param", w2Var2);
        this.f263284b.setMMOnFragmentActivityResult(new l(this.f263283a, this.f263288f, this.f263285c, this.f263286d));
        this.f263284b.startActivityForResult(intent, 15001);
    }
}
