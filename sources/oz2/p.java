package oz2;

import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f323393d;

    /* renamed from: e */
    public int f323394e;

    /* renamed from: f */
    public /* synthetic */ Object f323395f;

    /* renamed from: g */
    public final /* synthetic */ AbsLabelUserDialog f323396g;

    /* renamed from: h */
    public int f323397h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AbsLabelUserDialog absLabelUserDialog, Continuation continuation) {
        super(continuation);
        this.f323396g = absLabelUserDialog;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f323395f = obj;
        this.f323397h |= Integer.MIN_VALUE;
        return this.f323396g.E(this);
    }
}
