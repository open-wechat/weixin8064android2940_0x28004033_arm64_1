package qb4;

import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;

/* loaded from: classes13.dex */
public final class v implements j55.h {

    /* renamed from: a */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335386a;

    public v(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        this.f335386a = multiVideoFullScreenPluginLayout;
    }

    @Override // j55.h
    public void onChange() {
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335386a;
        RectF rectF = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().f363154o;
        Rect rect = xh3.n.f423883d;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        yb4.j jVar = multiVideoFullScreenPluginLayout.f165779r;
        jVar.getClass();
        jVar.f433642f.x(rect);
    }
}
