package d15;

import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f207526d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207527e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Window f207528f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f207529g;

    public n(v vVar, View view, Window window, FrameLayout frameLayout) {
        this.f207526d = vVar;
        this.f207527e = view;
        this.f207528f = window;
        this.f207529g = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("do Animation start, params: ");
        v vVar = this.f207526d;
        sb6.append(vVar.f207550a);
        m2.j("ViewFluentPerformer", sb6.toString(), null);
        this.f207527e.postDelayed(new m(vVar, this.f207528f, this.f207529g), 60L);
    }
}
