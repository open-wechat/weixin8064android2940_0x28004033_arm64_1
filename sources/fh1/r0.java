package fh1;

import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r0 extends vh5.d {

    /* renamed from: d */
    public Object f229292d;

    /* renamed from: e */
    public /* synthetic */ Object f229293e;

    /* renamed from: f */
    public final /* synthetic */ RoamLiteTaskDetailUI f229294f;

    /* renamed from: g */
    public int f229295g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(RoamLiteTaskDetailUI roamLiteTaskDetailUI, Continuation continuation) {
        super(continuation);
        this.f229294f = roamLiteTaskDetailUI;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f229293e = obj;
        this.f229295g |= Integer.MIN_VALUE;
        return RoamLiteTaskDetailUI.L6(this.f229294f, null, null, null, this);
    }
}
