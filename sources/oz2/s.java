package oz2;

import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f323425d;

    /* renamed from: e */
    public Object f323426e;

    /* renamed from: f */
    public /* synthetic */ Object f323427f;

    /* renamed from: g */
    public final /* synthetic */ AbsLabelUserDialog f323428g;

    /* renamed from: h */
    public int f323429h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AbsLabelUserDialog absLabelUserDialog, Continuation continuation) {
        super(continuation);
        this.f323428g = absLabelUserDialog;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f323427f = obj;
        this.f323429h |= Integer.MIN_VALUE;
        int i16 = AbsLabelUserDialog.K;
        return this.f323428g.G(0, this);
    }
}
