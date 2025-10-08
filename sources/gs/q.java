package gs;

import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class q implements ct4.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f255566a;

    public q(ImageView imageView) {
        this.f255566a = imageView;
    }

    @Override // ct4.s
    public void a(ct4.x result) {
        kotlin.jvm.internal.o.g(result, "result");
        ImageView imageView = this.f255566a;
        Boolean boolValueOf = Boolean.valueOf(result.f206004a == -1);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/feature/appmsg/AppMsgRecordLoaderFeatureService$attachRecordMsgItemThumb$1", "onResult", "(Lcom/tencent/mm/sdk/pipeline/PipelineResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/feature/appmsg/AppMsgRecordLoaderFeatureService$attachRecordMsgItemThumb$1", "onResult", "(Lcom/tencent/mm/sdk/pipeline/PipelineResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(imageView, "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (((View) ah0.v.D(boolValueOf, imageView)) == null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(imageView, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(imageView, arrayList4.toArray(), "com/tencent/mm/feature/appmsg/AppMsgRecordLoaderFeatureService$attachRecordMsgItemThumb$1", "onResult", "(Lcom/tencent/mm/sdk/pipeline/PipelineResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(imageView, "com/tencent/mm/feature/appmsg/AppMsgRecordLoaderFeatureService$attachRecordMsgItemThumb$1", "onResult", "(Lcom/tencent/mm/sdk/pipeline/PipelineResult;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(imageView, "com/tencent/mm/kt/CommonKt", "invisibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
