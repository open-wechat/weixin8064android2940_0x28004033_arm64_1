package ss0;

import com.tencent.mm.mj_template.sns.backgroundwork.TemplateBackgroundWork;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public Object f358565d;

    /* renamed from: e */
    public Object f358566e;

    /* renamed from: f */
    public Object f358567f;

    /* renamed from: g */
    public Object f358568g;

    /* renamed from: h */
    public int f358569h;

    /* renamed from: i */
    public final /* synthetic */ TemplateBackgroundWork f358570i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TemplateBackgroundWork templateBackgroundWork, Continuation continuation) {
        super(2, continuation);
        this.f358570i = templateBackgroundWork;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f358570i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 775
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ss0.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
