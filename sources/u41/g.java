package u41;

import android.content.Context;
import android.os.Bundle;
import bw.d0;
import bw.i1;
import bw.l1;
import bw.m1;
import com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import kotlin.jvm.internal.h0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class g implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JsApiGenRedPackageCover f369867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f369868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f369869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f369870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f369871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f369872f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f369873g;

    public g(JsApiGenRedPackageCover jsApiGenRedPackageCover, l lVar, int i16, String str, m1 m1Var, h0 h0Var, String str2) {
        this.f369867a = jsApiGenRedPackageCover;
        this.f369868b = lVar;
        this.f369869c = i16;
        this.f369870d = str;
        this.f369871e = m1Var;
        this.f369872f = h0Var;
        this.f369873g = str2;
    }

    @Override // bw.i1
    public void onResult(Object obj) throws JSONException {
        if (!((Boolean) obj).booleanValue()) {
            JsApiGenRedPackageCover.H(this.f369867a, this.f369868b, this.f369869c, JsApiGenRedPackageCover.f75746g, null, 8, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence("override_session_id", this.f369870d);
        if (((d0) this.f369871e).Ca((Context) this.f369872f.f292782d, 12, this.f369873g, true, new f(this.f369867a, this.f369868b, this.f369869c), bundle) == l1.NOT_A_CHATBOT) {
            JsApiGenRedPackageCover.H(this.f369867a, this.f369868b, this.f369869c, JsApiGenRedPackageCover.f75749m, null, 8, null);
        }
    }
}
