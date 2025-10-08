package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355821e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(m1 m1Var, long j16) {
        super(1);
        this.f355820d = m1Var;
        this.f355821e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m1 m1Var = this.f355820d;
        String str = m1Var.f355884a;
        StringBuilder sb6 = new StringBuilder("[insertChatPackageAsync] Task is cancelled, taskId=");
        long j16 = this.f355821e;
        sb6.append(j16);
        m2.j(str, sb6.toString(), null);
        com.tencent.wechat.aff.migration.a aVar = m1Var.f355887d;
        if (aVar != null) {
            aVar.b(j16);
        }
        return oh5.f0.f319900a;
    }
}
