package ki3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes13.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f289973d;

    public c0(d0 d0Var) {
        this.f289973d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditJumpThirdPlugin$showFinderBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f289973d;
        d0Var.getClass();
        yi3.j jVar = yi3.j.f437087a;
        jVar.m(3);
        jVar.j(3, 1L);
        Intent intent = new Intent();
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(4, 5, 44, intent);
        ((f5) bv4.n0.c(f5.class)).getClass();
        Context context = d0Var.f289994d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        intent.putExtra("key_finder_sns_post_type", 3);
        intent.putExtra("key_finder_sns_post_within_30s", true);
        intent.putExtra("key_finder_post_video_source", d0Var.a());
        intent.putExtra("key_finder_post_router", 6);
        intent.putExtra("key_finder_post_from", 6);
        intent.putExtra("key_form_sns", true);
        intent.putExtra("KEY_POST_DIRECTLY_FROM_SNS", true);
        fn0.b bVar = d0Var.f289996f;
        if (bVar == null || (str = bVar.f231923a) == null) {
            str = bVar != null ? bVar.f231928f : null;
        }
        intent.putExtra("key_finder_post_sns_video_path", str);
        fn0.b bVar2 = d0Var.f289996f;
        intent.putExtra("key_finder_post_sns_video_duration_ms", bVar2 != null ? bVar2.f231927e : 0);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditJumpThirdPlugin$showFinderBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
