package x94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ka6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class y implements aa4.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f421761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f421762b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421763c;

    public y(TopStoryBaseVideoUI topStoryBaseVideoUI, View view, int i16) {
        this.f421763c = topStoryBaseVideoUI;
        this.f421761a = view;
        this.f421762b = i16;
    }

    @Override // aa4.p
    public void a(ma6 ma6Var) {
        ka6 ka6Var = ma6Var.T;
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421763c;
        if (ka6Var != null) {
            topStoryBaseVideoUI.P = true;
            z0 z0Var = topStoryBaseVideoUI.L;
            int i16 = this.f421762b;
            ma6 ma6VarD = z0Var.d(i16);
            aa4.h hVar = new aa4.h(topStoryBaseVideoUI.getContext(), ma6VarD, new z(topStoryBaseVideoUI, ma6VarD, i16));
            topStoryBaseVideoUI.Q = hVar;
            boolean z16 = topStoryBaseVideoUI.V;
            View view = this.f421761a;
            if (z16) {
                hVar.d(view, true, 0 - is4.a.b(topStoryBaseVideoUI.getContext(), 40), is4.a.b(topStoryBaseVideoUI.getContext(), 16));
                try {
                    ((y94.c0) topStoryBaseVideoUI.K.f421713c.getControlBar()).C();
                } catch (Exception unused) {
                }
            } else {
                hVar.d(view, false, 0, 0 - is4.a.b(topStoryBaseVideoUI.getContext(), 10));
            }
        }
        topStoryBaseVideoUI.N.dismiss();
    }

    @Override // aa4.p
    public void b(ma6 ma6Var) {
    }

    @Override // aa4.p
    public void c(ma6 ma6Var) {
        b1 b1Var = b1.f421620b;
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421763c;
        topStoryBaseVideoUI.getClass();
        b1Var.a(topStoryBaseVideoUI, topStoryBaseVideoUI.f165154p, ma6Var);
        topStoryBaseVideoUI.N.dismiss();
        ql3.f.INSTANCE.c(17080, 65, 2);
    }

    @Override // aa4.p
    public void onDismiss() {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "more popupWindow dismiss", null);
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421763c;
        if (topStoryBaseVideoUI.M) {
            topStoryBaseVideoUI.M = false;
            if (topStoryBaseVideoUI.P) {
                return;
            }
            topStoryBaseVideoUI.K.k();
            if (topStoryBaseVideoUI.V) {
                try {
                    ((y94.c0) topStoryBaseVideoUI.K.f421713c.getControlBar()).B();
                } catch (Exception unused) {
                }
            }
        }
    }
}
