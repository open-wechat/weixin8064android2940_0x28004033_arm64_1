package md2;

import android.view.ViewGroup;
import com.tencent.mm.accessibility.base.MapExpandKt;

/* loaded from: classes.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f304156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f304157e;

    public p3(ViewGroup viewGroup, boolean z16) {
        this.f304156d = viewGroup;
        this.f304157e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MapExpandKt.visitChild(this.f304156d, new o3(this.f304157e));
    }
}
