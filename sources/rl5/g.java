package rl5;

import bm5.f0;
import java.io.IOException;

/* loaded from: classes14.dex */
public class g extends l {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f346878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, f0 f0Var) {
        super(f0Var);
        this.f346878f = hVar;
    }

    @Override // rl5.l
    public void a(IOException iOException) {
        synchronized (this.f346878f.f346882d) {
            this.f346878f.c();
        }
    }
}
