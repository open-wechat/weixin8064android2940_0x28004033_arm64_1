package dz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f217589d;

    /* renamed from: e */
    public /* synthetic */ Object f217590e;

    /* renamed from: f */
    public final /* synthetic */ g0 f217591f;

    /* renamed from: g */
    public int f217592g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(g0 g0Var, Continuation continuation) {
        super(continuation);
        this.f217591f = g0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance$handleSelect$1");
        this.f217590e = obj;
        this.f217592g |= Integer.MIN_VALUE;
        Object objB = this.f217591f.b(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.RecordEntrance$handleSelect$1");
        return objB;
    }
}
