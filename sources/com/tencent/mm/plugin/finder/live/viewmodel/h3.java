package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.widget.re;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class h3 extends UIComponent {

    /* renamed from: d */
    public final ArrayList f110678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110678d = new ArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        Iterator it = this.f110678d.iterator();
        while (it.hasNext()) {
            re reVar = (re) ((g3) it.next());
            reVar.getClass();
            if (i16 == 20010 && intent != null) {
                Context context = reVar.f111732d;
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                if (mMActivity == null) {
                    continue;
                } else {
                    Uri data = intent.getData();
                    String path = data != null ? data.getPath() : null;
                    Uri data2 = intent.getData();
                    if (com.tencent.mm.sdk.platformtools.x8.K0(data2 != null ? data2.getPath() : null)) {
                        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
                        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
                        String str = com.tencent.mm.plugin.finder.assist.j9.f96809j;
                        ((i70.e) oVar).getClass();
                        path = com.tencent.mm.pluginsdk.ui.tools.g7.b(mMActivity, intent, str);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansClubAnnouncementEditWidget", "filePath[" + path + "] " + intent, null);
                    if (path == null) {
                        continue;
                    } else {
                        reVar.f113042w = path;
                        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(path);
                        String str2 = z7VarA.f199965f;
                        if (str2 != null) {
                            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                            if (!str2.equals(strK)) {
                                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        InputStream inputStreamE = com.tencent.mm.vfs.w6.E(z7VarA, com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null));
                        kotlin.jvm.internal.o.f(inputStreamE, "openRead(...)");
                        Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.K(inputStreamE);
                        ImageView imageView = reVar.f113033n;
                        if (imageView == null) {
                            kotlin.jvm.internal.o.o("currentCoverView");
                            throw null;
                        }
                        imageView.setImageDrawable(new BitmapDrawable(context.getResources(), bitmapK));
                        View view = reVar.f113032m;
                        if (view == null) {
                            kotlin.jvm.internal.o.o("coverContainer");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View view2 = reVar.f113031i;
                        if (view2 == null) {
                            kotlin.jvm.internal.o.o("goSelectPhotoView");
                            throw null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansClubAnnouncementEditPanel", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        reVar.z();
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f110678d.clear();
    }
}
