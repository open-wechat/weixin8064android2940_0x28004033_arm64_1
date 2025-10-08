package oz2;

import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r extends vh5.d {

    /* renamed from: d */
    public Object f323412d;

    /* renamed from: e */
    public Object f323413e;

    /* renamed from: f */
    public /* synthetic */ Object f323414f;

    /* renamed from: g */
    public final /* synthetic */ AbsLabelUserDialog f323415g;

    /* renamed from: h */
    public int f323416h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbsLabelUserDialog absLabelUserDialog, Continuation continuation) {
        super(continuation);
        this.f323415g = absLabelUserDialog;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f323414f = obj;
        this.f323416h |= Integer.MIN_VALUE;
        int i16 = AbsLabelUserDialog.K;
        return this.f323415g.F(0, this);
    }
}
