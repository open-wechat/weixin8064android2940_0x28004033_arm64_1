package ki3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class s3 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f290264d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290265e;

    /* renamed from: f, reason: collision with root package name */
    public int f290266f;

    public s3(WeImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290264d = view;
        this.f290265e = status;
        view.setOnClickListener(this);
        view.setIconColor(-1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordClosePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordClosePlugin", "RecordClosePlugin close", null);
        WeImageView weImageView = this.f290264d;
        if (weImageView.getContext() instanceof MMRecordUI) {
            Context context = weImageView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            ((MMRecordUI) context).Q6();
        }
        ui3.z.p(this.f290265e, ui3.y.f373227n, null, 2, null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.d(3);
        hVar.b(3);
        hVar.i(this.f290266f);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordClosePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public void setVisibility(int i16) {
        this.f290264d.setVisibility(i16);
    }
}
