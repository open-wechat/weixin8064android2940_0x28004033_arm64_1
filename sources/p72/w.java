package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f325643d;

    /* renamed from: e, reason: collision with root package name */
    public Object f325644e;

    /* renamed from: f, reason: collision with root package name */
    public Object f325645f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f325646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ShellView f325647h;

    /* renamed from: i, reason: collision with root package name */
    public int f325648i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ShellView shellView, Continuation continuation) {
        super(continuation);
        this.f325647h = shellView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325646g = obj;
        this.f325648i |= Integer.MIN_VALUE;
        return ShellView.b(this.f325647h, this);
    }
}
