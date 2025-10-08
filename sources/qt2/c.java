package qt2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f339762d;

    public c(a aVar) {
        this.f339762d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        s sVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumAdapter$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        int iIntValue = tag instanceof Integer ? ((Integer) tag).intValue() : -1;
        Object tag2 = view.getTag(R.id.hju);
        int iIntValue2 = tag2 instanceof Integer ? ((Integer) tag2).intValue() : -1;
        if (iIntValue != -1 && iIntValue2 != -1 && (sVar = this.f339762d.I) != null) {
            AlbumPreviewUI albumPreviewUI = ((x0) sVar).f340079a;
            if (iIntValue2 == 0) {
                AlbumPreviewUI.Q6(albumPreviewUI, iIntValue, view, iIntValue2);
            } else if (iIntValue2 == 1) {
                albumPreviewUI.p7(iIntValue, view, iIntValue2);
            } else if (iIntValue2 == 4) {
                AppCompatActivity activity = albumPreviewUI.getContext();
                kotlin.jvm.internal.o.g(activity, "activity");
                d05.z zVar = d05.z.f207384a;
                ((rt2.e) zVar.a(activity).a(rt2.e.class)).M3("add_photo_button");
                AppCompatActivity activity2 = albumPreviewUI.getContext();
                kotlin.jvm.internal.o.g(activity2, "activity");
                rt2.q qVar = (rt2.q) zVar.a(activity2).a(rt2.q.class);
                int i16 = albumPreviewUI.f130146v1;
                qVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j(qVar.f349516f, "requestShowSystemSelectMediaUI: " + i16 + ", " + qVar.getActivity(), null);
                String[] strArr = i16 != 1 ? i16 != 2 ? new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES"};
                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                AppCompatActivity activity3 = qVar.getActivity();
                ((g70.f) jVar).getClass();
                pp4.u.l(activity3, strArr, 145);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
