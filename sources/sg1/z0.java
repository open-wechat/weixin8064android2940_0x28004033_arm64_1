package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(m1 m1Var, long j16) {
        super(1);
        this.f355992d = m1Var;
        this.f355993e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m1 m1Var = this.f355992d;
        m2.j(m1Var.f355884a, "[filterRestoreMediaAsync] Task is cancelled, taskId=" + this.f355993e, null);
        com.tencent.wechat.aff.migration.a aVar = m1Var.f355887d;
        if (aVar != null) {
            aVar.a(this.f355993e, 0L, new ArrayList());
        }
        return oh5.f0.f319900a;
    }
}
