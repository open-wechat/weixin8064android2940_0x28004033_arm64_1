package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f424805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(FinderLiveCardMediaLayout finderLiveCardMediaLayout) {
        super(0);
        this.f424805d = finderLiveCardMediaLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f424805d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (xo2.m) zVar.a((AppCompatActivity) context).a(xo2.m.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
