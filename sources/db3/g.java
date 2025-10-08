package db3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f209785d;

    public g(b0 b0Var) {
        this.f209785d = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatActivity activity = this.f209785d.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((MusicMvSongInfoUIC) d05.z.f207384a.a(activity).a(MusicMvSongInfoUIC.class)).E3();
    }
}
