package gh3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f247184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247186f;

    public n(ReaderAppUI readerAppUI, JSONObject jSONObject, String str) {
        this.f247186f = readerAppUI;
        this.f247184d = jSONObject;
        this.f247185e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ReaderAppUI readerAppUI = this.f247186f;
        readerAppUI.f145845m = 22;
        g0.INSTANCE.c(15413, 22, "", "", "", "", "", 0, 0, readerAppUI.f145846n, this.f247184d.toString().replaceAll(",", ";"));
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f247185e);
        intent.putExtra("geta8key_scene", 79);
        oq4.l.j(readerAppUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/readerapp/ui/ReaderAppUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
