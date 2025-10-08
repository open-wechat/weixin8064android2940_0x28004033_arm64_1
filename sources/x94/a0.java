package x94;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class a0 extends androidx.recyclerview.widget.z {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421612t;

    public a0(TopStoryBaseVideoUI topStoryBaseVideoUI, r rVar) {
        this.f421612t = topStoryBaseVideoUI;
    }

    @Override // androidx.recyclerview.widget.l3
    public void B(h3 h3Var) {
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421612t;
        topStoryBaseVideoUI.X6();
        topStoryBaseVideoUI.f165158t.c(topStoryBaseVideoUI);
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "onRemoveFinished %d", Integer.valueOf(h3Var.getAdapterPosition()));
    }
}
