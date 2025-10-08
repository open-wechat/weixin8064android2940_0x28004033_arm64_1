package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f325633d;

    /* renamed from: e, reason: collision with root package name */
    public Object f325634e;

    /* renamed from: f, reason: collision with root package name */
    public Object f325635f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f325636g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ShellView f325637h;

    /* renamed from: i, reason: collision with root package name */
    public int f325638i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ShellView shellView, Continuation continuation) {
        super(continuation);
        this.f325637h = shellView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325636g = obj;
        this.f325638i |= Integer.MIN_VALUE;
        return ShellView.a(this.f325637h, this);
    }
}
