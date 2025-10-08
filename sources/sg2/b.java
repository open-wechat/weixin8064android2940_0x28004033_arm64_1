package sg2;

import android.content.Intent;
import bv4.m;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import s00.x0;
import sf2.j5;
import ug2.s;
import wk5.i0;

/* loaded from: classes9.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f356007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f356008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f356009f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Intent intent, e eVar, j5 j5Var) {
        super(1);
        this.f356007d = intent;
        this.f356008e = eVar;
        this.f356009f = j5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_page_type", "live_replay_card");
        jSONObject.put("is_lrfeed", "1");
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        Intent intent = this.f356007d;
        intent.putExtra("key_extra_info", strR);
        intent.putExtra("KEY_CHECK_FEED_VALID", true);
        m mVarC = n0.c(v4.class);
        o.f(mVarC, "getService(...)");
        x0.vf((x0) mVarC, this.f356008e.f356014b, ((s) this.f356009f).getFeedObject().getFeedObject(), false, this.f356007d, 4, null);
        return f0.f319900a;
    }
}
