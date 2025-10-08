package qb4;

import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;

/* loaded from: classes13.dex */
public final class x0 implements j55.h {

    /* renamed from: a */
    public final /* synthetic */ MultiVideoPluginLayout f335406a;

    public x0(MultiVideoPluginLayout multiVideoPluginLayout) {
        this.f335406a = multiVideoPluginLayout;
    }

    @Override // j55.h
    public void onChange() {
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335406a;
        RectF visibilityRect = multiVideoPluginLayout.getMultiPreviewPlugin().f363149g.getVisibilityRect();
        Rect rect = xh3.n.f423883d;
        rect.set((int) visibilityRect.left, (int) visibilityRect.top, (int) visibilityRect.right, (int) visibilityRect.bottom);
        yb4.j jVar = multiVideoPluginLayout.f165811r;
        jVar.getClass();
        jVar.f433642f.x(rect);
        multiVideoPluginLayout.f165808p1.z(multiVideoPluginLayout.getMultiPreviewPlugin().f363149g.getVisibilityRect());
    }
}
