package xq0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f426572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f426573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f426574f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f426575g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(String str, List list, q2 q2Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426572d = str;
        this.f426573e = list;
        this.f426574f = q2Var;
        this.f426575g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f426572d, this.f426573e, this.f426574f, this.f426575g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n2 n2Var = (n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("setMusicList: templateId ");
        String str = this.f426572d;
        sb6.append(str);
        sb6.append(" musicListSize: ");
        List list = this.f426573e;
        sb6.append(list != null ? new Integer(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicEntranceV2Plugin", sb6.toString(), null);
        s3 s3VarC = this.f426574f.c();
        s3VarC.getClass();
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        x3 x3Var = s3VarC.f426697a;
        x3Var.getClass();
        x3Var.e().r(list, this.f426575g, false);
        s3VarC.a().putString("KEY_TEMPLATE_ID", str);
        x3Var.e().setTemplateId(str);
        return oh5.f0.f319900a;
    }
}
