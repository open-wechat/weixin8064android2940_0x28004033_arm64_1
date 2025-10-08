package g54;

import android.view.View;
import b64.f;
import com.tencent.mm.plugin.textstatus.convert.topic.error.TopicErrorLayout;
import d64.j;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopicErrorLayout f236156d;

    public b(TopicErrorLayout topicErrorLayout) {
        this.f236156d = topicErrorLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/error/TopicErrorLayout$update$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = (f) view.getTag();
        Integer numValueOf = fVar != null ? Integer.valueOf(fVar.field_state) : null;
        if (numValueOf != null && numValueOf.intValue() == 5) {
            j.f208434a.d(fVar);
        }
        this.f236156d.removeView(view);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/error/TopicErrorLayout$update$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
