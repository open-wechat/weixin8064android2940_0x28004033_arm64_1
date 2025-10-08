package f24;

import bv4.n0;
import com.tencent.mm.plugin.story.ui.StoryBrowseUI;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h0;
import p14.e;
import ph5.c0;
import q14.f;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryBrowseUI f225737d;

    /* renamed from: e */
    public final /* synthetic */ h0 f225738e;

    /* renamed from: f */
    public final /* synthetic */ String f225739f;

    /* renamed from: g */
    public final /* synthetic */ h0 f225740g;

    public d(StoryBrowseUI storyBrowseUI, h0 h0Var, String str, h0 h0Var2) {
        this.f225737d = storyBrowseUI;
        this.f225738e = h0Var;
        this.f225739f = str;
        this.f225740g = h0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryBrowseUI storyBrowseUI = this.f225737d;
        StoryGalleryView storyGalleryView = storyBrowseUI.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.o(false, true);
            storyGalleryView.setCurrentHItem(storyBrowseUI.f161976f);
        }
        h0 h0Var = this.f225738e;
        if (h0Var.f292782d == null) {
            h0Var.f292782d = new ArrayList();
        }
        d24.d dVar = d24.d.f207627a;
        long j16 = d24.d.f207630d.f57998e;
        if (j16 == 4 || j16 == 6) {
            ((e) ((f) n0.c(f.class))).ga((List) h0Var.f292782d, d24.d.f207630d.f57998e);
        } else if (j16 == 5) {
            ((e) ((f) n0.c(f.class))).ga(c0.d(this.f225739f), d24.d.f207630d.f57998e);
        } else if (j16 == 12 || j16 == 13) {
            Object obj = this.f225740g.f292782d;
        }
    }
}
