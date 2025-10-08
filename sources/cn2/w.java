package cn2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import ki3.s3;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class w extends s3 {

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f25496g;

    /* renamed from: h, reason: collision with root package name */
    public final ui3.z f25497h;

    /* renamed from: i, reason: collision with root package name */
    public final View f25498i;

    /* renamed from: m, reason: collision with root package name */
    public final Context f25499m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(WeImageView closeImg, ui3.z finderRecordStatus, View view) {
        super(closeImg, finderRecordStatus);
        kotlin.jvm.internal.o.g(closeImg, "closeImg");
        kotlin.jvm.internal.o.g(finderRecordStatus, "finderRecordStatus");
        this.f25496g = closeImg;
        this.f25497h = finderRecordStatus;
        this.f25498i = view;
        Context context = closeImg.getContext();
        this.f25499m = context;
        closeImg.setContentDescription(is4.a.r(context, R.string.f45982ib));
    }

    @Override // ki3.s3, android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/FinderRecordClosePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RecordClosePlugin", "RecordClosePlugin close", null);
        yi3.h hVar = yi3.h.f437076a;
        hVar.d(3);
        hVar.b(3);
        hVar.i(this.f290266f);
        ui3.z.p(this.f25497h, ui3.y.I2, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordClosePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.s3, ki3.r2
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        View view = this.f25498i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/FinderRecordClosePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/FinderRecordClosePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f25496g.setVisibility(i16);
    }
}
