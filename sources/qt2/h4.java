package qt2;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class h4 implements ft2.p2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f339854a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339855b;

    public h4(ImagePreviewUI imagePreviewUI, GalleryItem$MediaItem galleryItem$MediaItem) {
        this.f339855b = imagePreviewUI;
        this.f339854a = galleryItem$MediaItem;
    }

    @Override // ft2.p2
    public void a(ft2.q2 q2Var) {
        ImagePreviewUI imagePreviewUI = this.f339855b;
        if (q2Var.equals(imagePreviewUI.W.getTag())) {
            imagePreviewUI.W.setTag(null);
        }
        if (q2Var.f233501e != imagePreviewUI.f130184p.intValue()) {
            return;
        }
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = q2Var.f233504h;
        boolean zIsEmpty = TextUtils.isEmpty(galleryItem$VideoMediaItem.f130057u);
        int i16 = R.color.f36367ab1;
        if (zIsEmpty) {
            String string = imagePreviewUI.getString(R.string.f48037fj5);
            View view = imagePreviewUI.U;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imagePreviewUI.T.setText(string);
            imagePreviewUI.G.setEnabled(false);
            imagePreviewUI.E.setEnabled(false);
            imagePreviewUI.G.setTextColor(imagePreviewUI.getResources().getColor(R.color.f36367ab1));
            if (imagePreviewUI.f130182n.size() == 0) {
                imagePreviewUI.O6(false);
                return;
            }
            return;
        }
        int i17 = galleryItem$VideoMediaItem.f130059w;
        if (i17 >= imagePreviewUI.O1 || (i17 > 0 && i17 < imagePreviewUI.Q1)) {
            View view2 = imagePreviewUI.U;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imagePreviewUI.T.setText(galleryItem$VideoMediaItem.f130059w >= imagePreviewUI.O1 ? imagePreviewUI.P1 : imagePreviewUI.R1);
            imagePreviewUI.G.setEnabled(false);
            imagePreviewUI.E.setEnabled(false);
            imagePreviewUI.G.setTextColor(imagePreviewUI.getResources().getColor(R.color.f36367ab1));
            if (imagePreviewUI.f130182n.size() == 0) {
                imagePreviewUI.O6(false);
            }
        } else {
            imagePreviewUI.G.setEnabled(true);
            imagePreviewUI.E.setEnabled(true);
            imagePreviewUI.G.setTextColor(imagePreviewUI.getResources().getColor(R.color.f36366ab0));
            View view3 = imagePreviewUI.U;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (aw0.b3.s() && imagePreviewUI.M == 3 && imagePreviewUI.f130189r) {
            GalleryItem$MediaItem galleryItem$MediaItem = this.f339854a;
            if (w6.l(galleryItem$MediaItem.f130043d) > st2.a0.h()) {
                boolean zContains = imagePreviewUI.f130183o.contains(galleryItem$MediaItem);
                imagePreviewUI.G.setEnabled(zContains);
                imagePreviewUI.E.setEnabled(zContains);
                TextView textView = imagePreviewUI.G;
                Resources resources = imagePreviewUI.getResources();
                if (zContains) {
                    i16 = R.color.f36366ab0;
                }
                textView.setTextColor(resources.getColor(i16));
                View view4 = imagePreviewUI.U;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$27", "get", "(Lcom/tencent/mm/plugin/gallery/model/VideoAnalysisTask;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (imagePreviewUI.f130182n.size() == 0) {
                    imagePreviewUI.O6(false);
                }
            }
        }
    }
}
