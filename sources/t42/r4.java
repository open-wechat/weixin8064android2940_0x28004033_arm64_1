package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class r4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f361201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t4 f361202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f361203c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f361205e;

    public r4(int i16, t4 t4Var, BaseFinderFeed baseFinderFeed, View view, String str) {
        this.f361201a = i16;
        this.f361202b = t4Var;
        this.f361203c = baseFinderFeed;
        this.f361204d = view;
        this.f361205e = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            View view = this.f361204d;
            BaseFinderFeed baseFinderFeed = this.f361203c;
            t4 t4Var = this.f361202b;
            int i16 = this.f361201a;
            if (i16 == 1) {
                t4.F(t4Var, baseFinderFeed, true);
                t4Var.H(view, t4Var.G(baseFinderFeed));
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.m(context, context.getString(R.string.f47258nf4));
                t4Var.f361254w = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new q4(t4Var, null), 3, null);
                bv4.m mVarC = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y00.w0 w0Var = (y00.w0) mVarC;
                yc2.n4 n4Var = yc2.n4.f434173f;
                String str = this.f361205e;
                Context context2 = view.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strValueOf = String.valueOf(((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).f126830m);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("notice_type", 2);
                y00.w0.f4(w0Var, n4Var, str, 0L, 0, strValueOf, null, null, null, null, null, null, null, jSONObject.toString(), 0L, 0, null, 61408, null);
            } else if (i16 == 2) {
                t4.F(t4Var, baseFinderFeed, false);
                t4Var.H(view, t4Var.G(baseFinderFeed));
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                tw4.u7.h(context3, context3.getString(R.string.cn8));
                bv4.m mVarC2 = bv4.n0.c(y00.w0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                y00.w0 w0Var2 = (y00.w0) mVarC2;
                yc2.n4 n4Var2 = yc2.n4.f434174g;
                String str2 = this.f361205e;
                Context context4 = view.getContext();
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context4 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strValueOf2 = String.valueOf(((jz) zVar2.a((AppCompatActivity) context4).a(jz.class)).f126830m);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("notice_type", 2);
                y00.w0.f4(w0Var2, n4Var2, str2, 0L, 0, strValueOf2, null, null, null, null, null, null, null, jSONObject2.toString(), 0L, 0, null, 61408, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
