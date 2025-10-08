package r82;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveKTVReportStruct;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f343221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f343223f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TXChorusMusicPlayer.TXChorusRole f343224g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(o2 o2Var, sq1 sq1Var, TXChorusMusicPlayer.TXChorusRole tXChorusRole, Continuation continuation) {
        super(2, continuation);
        this.f343222e = o2Var;
        this.f343223f = sq1Var;
        this.f343224g = tXChorusRole;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i2 i2Var = new i2(this.f343222e, this.f343223f, this.f343224g, continuation);
        i2Var.f343221d = obj;
        return i2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        i2 i2Var = (i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f343221d;
        v82.f fVarY3 = this.f343222e.Y3();
        sq1 sq1Var = this.f343223f;
        String unique_id = sq1Var.f410093e;
        kotlin.jvm.internal.o.f(unique_id, "unique_id");
        String song_mid = sq1Var.f410092d;
        kotlin.jvm.internal.o.f(song_mid, "song_mid");
        fVarY3.getClass();
        ConcurrentHashMap concurrentHashMap = fVarY3.f380218f;
        v82.d dVar = new v82.d(fVarY3, unique_id, song_mid);
        v82.c[] cVarArr = v82.c.f380214d;
        FinderLiveKTVReportStruct finderLiveKTVReportStruct = dVar.f380215a;
        boolean z16 = true;
        finderLiveKTVReportStruct.f54343t = 1;
        finderLiveKTVReportStruct.f54341r = ((ae2.j) fVarY3.business(ae2.j.class)).C3();
        finderLiveKTVReportStruct.f54342s = ((ae2.j) fVarY3.business(ae2.j.class)).B3();
        concurrentHashMap.put(unique_id, dVar);
        com.tencent.mm.sdk.platformtools.m2.j("LiveKTVReportSlice", "bindReportData: " + unique_id + ", " + song_mid, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        JSONObject jSONObject = new JSONObject();
        ld2.l2[] l2VarArr = ld2.l2.f297702d;
        jSONObject.put("LoadSo", 0);
        ld2.l2[] l2VarArr2 = ld2.l2.f297702d;
        jSONObject.put("GetPlayResource", 0);
        ld2.l2[] l2VarArr3 = ld2.l2.f297702d;
        jSONObject.put("ParsePlayResource", 0);
        ld2.l2[] l2VarArr4 = ld2.l2.f297702d;
        jSONObject.put("ConvertAccompanyResource", 0);
        ld2.l2[] l2VarArr5 = ld2.l2.f297702d;
        jSONObject.put("RequestSing", 0);
        h0Var.f292782d = jSONObject;
        h2 h2Var = new h2(h0Var);
        TXChorusMusicPlayer.TXChorusRole tXChorusRole = this.f343224g;
        if (!(tXChorusRole == null) && tXChorusRole != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger) {
            z16 = false;
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = kotlinx.coroutines.l.b(x0Var, null, null, new e2(this.f343223f, z16, this.f343222e, h0Var, kotlinx.coroutines.l.b(x0Var, null, null, new g2(h0Var2, z16, this.f343222e, this.f343223f, h0Var, null), 3, null), h2Var, this.f343224g, null), 3, null);
        return oh5.f0.f319900a;
    }
}
