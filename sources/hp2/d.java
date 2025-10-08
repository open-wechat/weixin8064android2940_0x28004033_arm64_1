package hp2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f264160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(0);
        this.f264160d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f264160d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((PostMainUIC) zVar.a((AppCompatActivity) context).a(PostMainUIC.class)).N3();
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
