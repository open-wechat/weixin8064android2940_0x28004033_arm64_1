package qb4;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;

/* loaded from: classes13.dex */
public final class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335311d;

    public j1(MultiVideoPluginLayout multiVideoPluginLayout) {
        this.f335311d = multiVideoPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335311d;
        ViewParent parent = multiVideoPluginLayout.f165811r.f433642f.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.removeView(multiVideoPluginLayout.f165811r.f433642f);
        TimeEditorItemContainer timeEditorItemContainer = multiVideoPluginLayout.f165811r.f433642f;
        tb4.k0 multiPreviewPlugin = multiVideoPluginLayout.getMultiPreviewPlugin();
        viewGroup.addView(timeEditorItemContainer, multiPreviewPlugin.f363151i.indexOfChild(multiPreviewPlugin.f363148f) + 1);
    }
}
