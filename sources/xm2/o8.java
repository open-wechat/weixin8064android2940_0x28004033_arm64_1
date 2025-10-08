package xm2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(FinderVideoLayout finderVideoLayout) {
        super(0);
        this.f425109d = finderVideoLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f425109d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return (xo2.m) zVar.a((AppCompatActivity) context).a(xo2.m.class);
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
