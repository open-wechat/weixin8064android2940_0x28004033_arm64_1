package ck0;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.view.MMPAGView;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONObject;
import vh5.l;

/* loaded from: classes9.dex */
public final class i extends l implements p {

    /* renamed from: d */
    public Object f24408d;

    /* renamed from: e */
    public Object f24409e;

    /* renamed from: f */
    public Object f24410f;

    /* renamed from: g */
    public Object f24411g;

    /* renamed from: h */
    public Object f24412h;

    /* renamed from: i */
    public Object f24413i;

    /* renamed from: m */
    public Object f24414m;

    /* renamed from: n */
    public int f24415n;

    /* renamed from: o */
    public int f24416o;

    /* renamed from: p */
    public int f24417p;

    /* renamed from: q */
    public final /* synthetic */ MMPAGView f24418q;

    /* renamed from: r */
    public final /* synthetic */ JSONObject f24419r;

    /* renamed from: s */
    public final /* synthetic */ JSONArray f24420s;

    /* renamed from: t */
    public final /* synthetic */ t1 f24421t;

    /* renamed from: u */
    public final /* synthetic */ c0 f24422u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMPAGView mMPAGView, JSONObject jSONObject, JSONArray jSONArray, t1 t1Var, c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f24418q = mMPAGView;
        this.f24419r = jSONObject;
        this.f24420s = jSONArray;
        this.f24421t = t1Var;
        this.f24422u = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f24418q, this.f24419r, this.f24420s, this.f24421t, this.f24422u, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0231 -> B:130:0x0235). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x029a -> B:140:0x02b3). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ck0.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
