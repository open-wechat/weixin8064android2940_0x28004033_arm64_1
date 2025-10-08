package o32;

import android.app.Activity;
import di5.l;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h extends g {

    /* renamed from: s, reason: collision with root package name */
    public final l f316323s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String title, l onClick) {
        super("", title);
        o.g(title, "title");
        o.g(onClick, "onClick");
        this.f316323s = onClick;
    }

    @Override // o32.g
    public void k(int i16) {
        WeakReference weakReference = this.f316326f;
        this.f316323s.invoke(weakReference != null ? (Activity) weakReference.get() : null);
    }

    @Override // o32.g
    public void m() {
    }

    @Override // o32.g
    public /* bridge */ /* synthetic */ Object p() {
        return "";
    }
}
