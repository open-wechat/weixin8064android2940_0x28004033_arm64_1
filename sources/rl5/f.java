package rl5;

import bm5.f0;
import java.io.IOException;

/* loaded from: classes14.dex */
public class f extends l {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f346877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, f0 f0Var) {
        super(f0Var);
        this.f346877f = kVar;
    }

    @Override // rl5.l
    public void a(IOException iOException) {
        this.f346877f.f346907s = true;
    }
}
