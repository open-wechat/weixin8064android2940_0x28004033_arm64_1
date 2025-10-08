package cb3;

import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import db3.d0;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final void a(TextView textView, View view, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, int i16, int i17) {
        p pVar;
        if (textView == null || view == null || galleryItem$VideoMediaItem == null) {
            m2.e("Music.MusicMvAlbumAdapter", "Error input for duration fetcher", null);
            return;
        }
        HashMap map = p.f21775m;
        if (map.containsKey(textView) && (pVar = (p) map.get(textView)) != null) {
            if (kotlin.jvm.internal.o.b(pVar.f21778f, galleryItem$VideoMediaItem)) {
                return;
            }
            WeakReference weakReference = pVar.f21776d;
            kotlin.jvm.internal.o.d(weakReference);
            if (kotlin.jvm.internal.o.b(textView, weakReference.get())) {
                pVar.f21776d = new WeakReference(null);
                pVar.f21777e = new WeakReference(null);
                pVar.f21780h = true;
            }
        }
        int i18 = galleryItem$VideoMediaItem.f130059w;
        if (i18 >= 0) {
            m2.j("Music.MusicMvAlbumAdapter", "Directly attach durationMs %d to tv, path %s", Integer.valueOf(i18), galleryItem$VideoMediaItem);
            b(textView, view, galleryItem$VideoMediaItem.f130059w, i16, i17, galleryItem$VideoMediaItem.f130055s);
            map.remove(textView);
        } else {
            textView.setText("");
            p pVar2 = new p(textView, view, galleryItem$VideoMediaItem, new l(i16, i17), null);
            ((q0) ((h1) n0.c(h1.class))).getClass();
            p0.m().b(pVar2);
            map.put(textView, pVar2);
        }
    }

    public final void b(TextView textView, View view, int i16, int i17, int i18, boolean z16) {
        if (textView == null) {
            return;
        }
        if (i16 < 0) {
            textView.setText("--:--");
            return;
        }
        int iA = d0.a(i16);
        int iC = d0.c(i17);
        int iB = d0.b(i18);
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (iA < iC || iA > iB || z16) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.1f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$SimpleVideoAnalysisTask$Companion", "setResult", "(Landroid/widget/TextView;Landroid/view/View;IIIZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        String strValueOf = String.valueOf(iA % 60);
        if (strValueOf.length() < 2) {
            strValueOf = "0".concat(strValueOf);
        }
        textView.setText((iA / 60) + ':' + strValueOf);
    }
}
