package fj4;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f229831d;

    public a(Continuation continuation) {
        this.f229831d = continuation;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        this.f229831d.resumeWith(Result.m311constructorimpl((IPCString) obj));
    }
}
