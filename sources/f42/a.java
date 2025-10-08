package f42;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.finder.edit.FinderFixPhotoEditPluginLayout;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderFixPhotoEditPluginLayout f225854d;

    public a(FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout) {
        this.f225854d = finderFixPhotoEditPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderFixPhotoEditPluginLayout finderFixPhotoEditPluginLayout = this.f225854d;
        Context context = finderFixPhotoEditPluginLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.setResult(10013);
        }
        Context context2 = finderFixPhotoEditPluginLayout.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity2 != null) {
            activity2.finish();
        }
    }
}
