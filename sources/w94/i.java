package w94;

import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f389986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity appCompatActivity) {
        super(0);
        this.f389986d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        LayoutInflater.Factory factory = this.f389986d;
        o.e(factory, "null cannot be cast to non-null type com.tencent.mm.plugin.topstory.ui.home.api.ITopStoryHome");
        return ((TopStoryHomeUI) ((q94.a) factory)).f164907e;
    }
}
