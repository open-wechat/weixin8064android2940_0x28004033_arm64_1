package lw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f301222d;

    /* renamed from: e */
    public Object f301223e;

    /* renamed from: f */
    public /* synthetic */ Object f301224f;

    /* renamed from: g */
    public final /* synthetic */ t f301225g;

    /* renamed from: h */
    public int f301226h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Continuation continuation) {
        super(continuation);
        this.f301225g = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsExportPlugin$exportVideo$1");
        this.f301224f = obj;
        this.f301226h |= Integer.MIN_VALUE;
        Object objZ = this.f301225g.z(this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsExportPlugin$exportVideo$1");
        return objZ;
    }
}
