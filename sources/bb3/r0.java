package bb3;

import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;
import com.tencent.mm.plugin.mv.ui.uic.v4;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMakerUI f14052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f14053e;

    public r0(MusicMvMakerUI musicMvMakerUI, LinkedList linkedList) {
        this.f14052d = musicMvMakerUI;
        this.f14053e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvMakerUI activity = this.f14052d;
        kotlin.jvm.internal.o.g(activity, "activity");
        MusicMvFlexLiveList musicMvFlexLiveList = ((v4) d05.z.f207384a.a(activity).a(v4.class)).f142676h;
        musicMvFlexLiveList.d(new q0(this.f14053e, musicMvFlexLiveList));
    }
}
