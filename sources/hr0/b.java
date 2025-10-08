package hr0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f264413d;

    public b(f fVar) {
        this.f264413d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f264413d.f426200d;
        kotlin.jvm.internal.o.g(view2, "<this>");
        mr0.c cVar = mr0.c.f306290a;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Activity activityA = cVar.a(context);
        if (activityA == null) {
            m2.e("MicroMsg.BackgroundPlugin", "openAlbum: activity is null ", null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("max_select_count", 1);
            ((a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
            int iE1 = a20.f118939a.e1();
            bundle.putInt("album_video_max_duration", iE1);
            bundle.putInt("album_video_min_duration", 0);
            bundle.putInt("key_max_video_duration", iE1);
            bundle.putInt("key_min_video_duration", 0);
            Intent intent = new Intent();
            intent.setClassName(view2.getContext(), "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
            intent.putExtra("key_can_select_video_and_pic", false);
            intent.putExtra("show_header_view", false);
            intent.putExtra("query_source_type", 39);
            intent.putExtra("query_media_type", 1);
            intent.putExtra("is_hide_album_footer", false);
            intent.putExtras(bundle);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(672);
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.k(activityA, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin", "openAlbum", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/sidebar/BackgroundPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
