package x94;

import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import java.util.List;

/* loaded from: classes14.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f421726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f421727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421728f;

    public n(TopStoryBaseVideoUI topStoryBaseVideoUI, List list, boolean z16) {
        this.f421728f = topStoryBaseVideoUI;
        this.f421726d = list;
        this.f421727e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421728f;
        boolean z16 = topStoryBaseVideoUI.V;
        boolean z17 = this.f421727e;
        List list = this.f421726d;
        if (z16) {
            topStoryBaseVideoUI.f165161w.v(list, z17);
            topStoryBaseVideoUI.f165157s.notifyDataSetChanged();
        } else {
            topStoryBaseVideoUI.f165157s.v(list, z17);
            topStoryBaseVideoUI.f165161w.notifyDataSetChanged();
        }
    }
}
