package x94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import tw4.u7;
import wq4.ma6;

/* loaded from: classes14.dex */
public class z implements aa4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ma6 f421767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f421768b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421769c;

    public z(TopStoryBaseVideoUI topStoryBaseVideoUI, ma6 ma6Var, int i16) {
        this.f421769c = topStoryBaseVideoUI;
        this.f421767a = ma6Var;
        this.f421768b = i16;
    }

    @Override // aa4.g
    public void a(Set set) {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "popupWindow commit", null);
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421769c;
        u7.makeText(topStoryBaseVideoUI.getContext(), R.string.k06, 0).show();
        h94.d0.a(topStoryBaseVideoUI.f165154p, this.f421767a, set, topStoryBaseVideoUI.L.e());
        topStoryBaseVideoUI.K.m();
        z0 z0Var = topStoryBaseVideoUI.L;
        int i16 = this.f421768b;
        z0Var.o(i16);
        if (topStoryBaseVideoUI.L.e() == 0) {
            topStoryBaseVideoUI.finish();
            return;
        }
        if (!topStoryBaseVideoUI.V) {
            e eVar = topStoryBaseVideoUI.f165157s;
            eVar.notifyItemRemoved(i16 + eVar.x());
            topStoryBaseVideoUI.f165161w.notifyDataSetChanged();
        } else {
            e eVar2 = topStoryBaseVideoUI.f165161w;
            eVar2.notifyItemRemoved(i16 + eVar2.x());
            topStoryBaseVideoUI.f165157s.notifyDataSetChanged();
            topStoryBaseVideoUI.f165159u.smoothScrollBy(0, 3);
        }
    }

    @Override // aa4.g
    public void onDismiss() {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "popupWindow dismiss", null);
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421769c;
        if (topStoryBaseVideoUI.P) {
            topStoryBaseVideoUI.K.k();
            topStoryBaseVideoUI.P = false;
            if (topStoryBaseVideoUI.V) {
                try {
                    ((y94.c0) topStoryBaseVideoUI.K.f421713c.getControlBar()).B();
                } catch (Exception unused) {
                }
            }
        }
    }
}
