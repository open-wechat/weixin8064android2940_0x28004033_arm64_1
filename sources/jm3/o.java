package jm3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ringtone.uic.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nt0.w1;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import tl3.i0;
import tw4.u7;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f281311d;

    /* renamed from: e, reason: collision with root package name */
    public int f281312e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f281313f;

    /* renamed from: g, reason: collision with root package name */
    public Object f281314g;

    /* renamed from: h, reason: collision with root package name */
    public int f281315h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f281316i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f281317m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ cm3.i f281318n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f281319o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ o3 f281320p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.p f281321q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f281322r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f281323s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ y1 f281324t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f281325u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f281326v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f281327w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, Context context, cm3.i iVar, boolean z16, o3 o3Var, di5.p pVar, long j16, int i16, y1 y1Var, String str2, boolean z17, int i17, Continuation continuation) {
        super(2, continuation);
        this.f281316i = str;
        this.f281317m = context;
        this.f281318n = iVar;
        this.f281319o = z16;
        this.f281320p = o3Var;
        this.f281321q = pVar;
        this.f281322r = j16;
        this.f281323s = i16;
        this.f281324t = y1Var;
        this.f281325u = str2;
        this.f281326v = z17;
        this.f281327w = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f281316i, this.f281317m, this.f281318n, this.f281319o, this.f281320p, this.f281321q, this.f281322r, this.f281323s, this.f281324t, this.f281325u, this.f281326v, this.f281327w, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i16;
        Object objE;
        int i17;
        boolean z16;
        r3 r3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i18 = this.f281315h;
        boolean z17 = this.f281319o;
        Context context = this.f281317m;
        if (i18 == 0) {
            ResultKt.throwOnFailure(obj);
            String strS = w1.s();
            String str = this.f281316i;
            int i19 = kotlin.jvm.internal.o.b(str, strS) ? 1 : 2;
            boolean zB = kotlin.jvm.internal.o.b(str, w1.s());
            i16 = i0.i(str) != null ? 1 : 0;
            r3 r3VarG = r3.g(context, context.getResources().getString(R.string.f48777ik1), false, 3, null);
            r3VarG.show();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16 == 0 ? 1 : 2);
            jSONObject.put("channel", this.f281323s);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f281322r);
            jSONObject.put("choose_scene", this.f281327w);
            jSONObject.put("rec_request_id", this.f281325u);
            jSONObject.put("is_video_stream", this.f281326v ? 2 : 1);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            tl3.s sVar = tl3.u.f365573f;
            cm3.i iVar = this.f281318n;
            String str2 = this.f281316i;
            boolean z18 = i19 == 1 ? z17 : false;
            this.f281314g = r3VarG;
            this.f281311d = i19;
            this.f281313f = zB;
            this.f281312e = i16;
            this.f281315h = 1;
            objE = sVar.e(iVar, str2, z18, strR, this);
            if (objE == aVar) {
                return aVar;
            }
            i17 = i19;
            z16 = zB;
            r3Var = r3VarG;
        } else {
            if (i18 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i26 = this.f281312e;
            boolean z19 = this.f281313f;
            i17 = this.f281311d;
            r3Var = (r3) this.f281314g;
            ResultKt.throwOnFailure(obj);
            i16 = i26;
            z16 = z19;
            objE = obj;
        }
        boolean zBooleanValue = ((Boolean) objE).booleanValue();
        di5.p pVar = this.f281321q;
        if (zBooleanValue) {
            this.f281320p.z();
            if (r3Var != null) {
                r3Var.dismiss();
            }
            u7.h(a3.f181960a, context.getResources().getString((i17 == 1 && z17) ? R.string.i2l : R.string.f48640i34));
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, new Integer(i17));
            }
        } else {
            if (r3Var != null) {
                r3Var.dismiss();
            }
            u7.g(a3.f181960a, context.getResources().getString(R.string.in9));
            if (pVar != null) {
                pVar.invoke(Boolean.FALSE, new Integer(i17));
            }
        }
        cm3.i iVar2 = this.f281318n;
        String strD = iVar2.d();
        long jC = iVar2.c();
        long j16 = this.f281322r;
        int i27 = this.f281323s;
        String str3 = this.f281316i;
        boolean z26 = this.f281319o;
        boolean z27 = i16 != 0;
        y1 y1Var = this.f281324t;
        dm3.a.d(strD, jC, j16, 2L, i27, str3, z16, z26, str3, z27, y1Var != null && y1Var.f149217b.f424743s, this.f281325u, this.f281326v);
        return f0.f319900a;
    }
}
