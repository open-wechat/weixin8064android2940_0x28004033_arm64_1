package t91;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f362676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f362677f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f362678g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f362679h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f362680i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(z zVar, String str, int i16, String str2, int i17, int i18) {
        super(0);
        this.f362675d = zVar;
        this.f362676e = str;
        this.f362677f = i16;
        this.f362678g = str2;
        this.f362679h = i17;
        this.f362680i = i18;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        nk0.x xVar;
        m2.j(this.f362675d.f362730e, "onCreateFrameSet appId:" + this.f362676e + " frameId:" + this.f362677f + " name:" + this.f362678g + " width:" + this.f362679h + " height:" + this.f362680i, null);
        x0 x0VarA = this.f362675d.a();
        String frameSetName = this.f362678g;
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        pk0.f0 f0Var = x0VarA.B;
        if (f0Var == null) {
            m2.e(x0VarA.A, "frameSetRoot is null, create frameset:" + frameSetName + " fail", null);
            xVar = null;
        } else {
            xVar = (nk0.x) f0Var.d(frameSetName).f319907d;
            x0VarA.C.put(frameSetName, xVar);
        }
        if (xVar != null) {
            int i16 = this.f362679h;
            int i17 = this.f362680i;
            int i18 = this.f362677f;
            xVar.f312499f = i16;
            xVar.f312500g = i17;
            xVar.d();
            xVar.b();
            s0 s0Var = x0.I;
            String frameSetId = xVar.f312495b;
            kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
            m2.j("MicroMsg.MagicSclMBFrameBiz", "notifyFrameSetId2TextureId frameSetId:" + frameSetId + " textureId:" + i18, null);
            synchronized (s0Var) {
                x0.K.put(frameSetId, Integer.valueOf(i18));
            }
            s0Var.a();
            pk0.f0 f0Var2 = x0VarA.B;
            if (f0Var2 != null) {
                f0Var2.a("", "");
            }
        }
        return oh5.f0.f319900a;
    }
}
