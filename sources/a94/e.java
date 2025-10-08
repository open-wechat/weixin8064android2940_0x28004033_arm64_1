package a94;

import android.content.Context;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppUI;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class e extends f03.d {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f1801a;

    public e(TingPostLiteAppUI tingPostLiteAppUI, WeakReference weakReference) {
        this.f1801a = weakReference;
    }

    @Override // f03.d
    public Context a() {
        return (Context) this.f1801a.get();
    }
}
