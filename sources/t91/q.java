package t91;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f362682e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f362683f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f362684g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f362685h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar, int i16, String str, int i17, int i18) {
        super(0);
        this.f362681d = zVar;
        this.f362682e = i16;
        this.f362683f = str;
        this.f362684g = i17;
        this.f362685h = i18;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        z zVar = this.f362681d;
        String str = zVar.f362730e;
        StringBuilder sb6 = new StringBuilder("onInsertFrame frameId:");
        int i16 = this.f362682e;
        sb6.append(i16);
        sb6.append(" extraData:");
        String str2 = this.f362683f;
        sb6.append(str2);
        sb6.append(" width:");
        sb6.append(this.f362684g);
        sb6.append(" height:");
        sb6.append(this.f362685h);
        m2.j(str, sb6.toString(), null);
        x0 x0VarA = zVar.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("frameId", i16);
        jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, str2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        x0VarA.d0("onInsertFrame", string);
        return oh5.f0.f319900a;
    }
}
