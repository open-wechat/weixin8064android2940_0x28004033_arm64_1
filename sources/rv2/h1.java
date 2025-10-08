package rv2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.f6;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i1 f349830d;

    public h1(i1 i1Var) {
        this.f349830d = i1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        boolean z17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag(R.id.jdi) instanceof Integer)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Integer num = (Integer) view.getTag(R.id.jdi);
        if (num == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLocalMediaView", "[onClick] null == position!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        i1 i1Var = this.f349830d;
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) i1Var.f349835d.get(num.intValue());
        if (galleryItem$MediaItem == null || x8.K0(galleryItem$MediaItem.f130043d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLocalMediaView", "[onClick] null == item!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameLocalMediaView", "click Image path:" + galleryItem$MediaItem.f130043d, null);
        if (i1Var.f349836e.contains(galleryItem$MediaItem)) {
            i1Var.f349836e.remove(galleryItem$MediaItem);
            z17 = true;
            z16 = false;
        } else {
            ((x10.y) ((y10.k0) bv4.n0.c(y10.k0.class))).getClass();
            if (ft2.p0.j().f233543f == 3 && galleryItem$MediaItem.f130051o.equalsIgnoreCase("image/gif")) {
                w6.l(galleryItem$MediaItem.f130043d);
                if (!((com.tencent.mm.feature.emoji.p1) ((f6) bv4.n0.c(f6.class))).aa(galleryItem$MediaItem.f130043d)) {
                    Context context = i1Var.f349837f;
                    tw4.e1.S(context, context.getString(R.string.fjh));
                    ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            }
            if (i1Var.f349836e.size() < i1Var.f349839h) {
                i1Var.f349836e.add(galleryItem$MediaItem);
                z16 = false;
            } else {
                z16 = true;
            }
            z17 = z16;
        }
        if (z16) {
            int i16 = i1Var.f349838g;
            if (i16 == 1) {
                Context context2 = i1Var.f349837f;
                Resources resources = context2.getResources();
                int i17 = i1Var.f349839h;
                tw4.e1.S(context2, resources.getQuantityString(R.plurals.o, i17, Integer.valueOf(i17)));
            } else if (i16 == 2) {
                Context context3 = i1Var.f349837f;
                Resources resources2 = context3.getResources();
                int i18 = i1Var.f349839h;
                tw4.e1.S(context3, resources2.getQuantityString(R.plurals.r, i18, Integer.valueOf(i18)));
            } else {
                Context context4 = i1Var.f349837f;
                Resources resources3 = context4.getResources();
                int i19 = i1Var.f349839h;
                tw4.e1.S(context4, resources3.getQuantityString(R.plurals.p, i19, Integer.valueOf(i19)));
            }
        }
        if (true == z17) {
            ((CheckBox) view.getTag(R.id.jdh)).setChecked(false);
            View view2 = (View) view.getTag(R.id.je0);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((View) view.getTag(R.id.je0)).setBackgroundResource(R.color.uj);
        } else {
            ((CheckBox) view.getTag(R.id.jdh)).setChecked(true);
            View view3 = (View) view.getTag(R.id.je0);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((View) view.getTag(R.id.je0)).setBackgroundResource(R.color.UN_BW_0_Alpha_0_5);
            GameLocalGalleryView gameLocalGalleryView = i1Var.f349842n;
            int i26 = GameLocalGalleryView.f131615q;
            gameLocalGalleryView.c(1, 2, null);
        }
        b1 b1Var = i1Var.f349840i;
        if (b1Var != null) {
            ((z0) b1Var).a(i1Var.f349836e.size());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
