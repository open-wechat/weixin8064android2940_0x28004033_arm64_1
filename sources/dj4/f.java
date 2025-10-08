package dj4;

import android.view.View;
import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212000d;

    public f(FtsWebVideoView ftsWebVideoView) {
        this.f212000d = ftsWebVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f212000d.h(!r7.d());
        ie0.a.h(this, "com/tencent/mm/plugin/webview/fts/ui/FtsWebVideoView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
