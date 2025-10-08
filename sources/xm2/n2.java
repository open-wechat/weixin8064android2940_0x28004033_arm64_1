package xm2;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.p60;

/* loaded from: classes2.dex */
public final class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425078d;

    public n2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f425078d = finderFullSeekBarLayout;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425078d;
        Context context = finderFullSeekBarLayout.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p60) zVar.a((AppCompatActivity) context).a(p60.class)).C3(finderFullSeekBarLayout.S);
    }
}
