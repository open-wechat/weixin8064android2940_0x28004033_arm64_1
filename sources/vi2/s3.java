package vi2;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.LocalFinderAtContactParcel;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import js0.m7;
import wq4.k04;

/* loaded from: classes2.dex */
public final class s3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382377d;

    public s3(PostMainUIC postMainUIC) {
        this.f382377d = postMainUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostMainUIC$initDelMediaBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PostMainUIC postMainUIC = this.f382377d;
        u0 u0VarF4 = postMainUIC.f4();
        u0VarF4.getIntent().putExtra("saveDesc", u0VarF4.J3().getText().toString());
        Intent intent = u0VarF4.getIntent();
        io2.d dVarB = u0VarF4.Q3().b();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = dVarB.f271712a.entrySet().iterator();
        while (true) {
            byte[] byteArray = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            k04 k04Var = (k04) entry.getValue();
            LocalFinderAtContactParcel localFinderAtContactParcel = new LocalFinderAtContactParcel();
            localFinderAtContactParcel.f96496d = k04Var.getString(0);
            localFinderAtContactParcel.f96497e = k04Var.getString(1);
            localFinderAtContactParcel.f96498f = k04Var.getString(2);
            FinderAuthInfo finderAuthInfo = (FinderAuthInfo) k04Var.getCustom(3);
            if (finderAuthInfo != null) {
                byteArray = finderAuthInfo.toByteArray();
            }
            localFinderAtContactParcel.f96499g = byteArray;
            localFinderAtContactParcel.f96500h = k04Var.getLong(4);
            localFinderAtContactParcel.f96501i = k04Var.getInteger(5);
            localFinderAtContactParcel.f96502m = k04Var.getInteger(7);
            arrayList2.add(localFinderAtContactParcel);
        }
        intent.putExtra("saveDescAt", arrayList2);
        Intent intent2 = new Intent();
        intent2.putExtras(postMainUIC.getIntent());
        intent2.putExtra("album_from_finder_add_media", true);
        vm2.j0 j0Var = postMainUIC.d4().f382268f;
        FinderJumpInfo finderJumpInfo = j0Var != null ? ((vm2.b) j0Var).f384641f : null;
        intent2.putExtra("KEY_POST_SET_MEMBER_LINK", finderJumpInfo != null && finderJumpInfo.getBusiness_type() == 52);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ah(intent2, postMainUIC.getIntent());
        AppCompatActivity activity = postMainUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        intent2.putExtra("key_post_has_show_safe_dialog", ((zl2.j0) d05.z.f207384a.a(activity).a(zl2.j0.class)).f446120d > 0);
        if (postMainUIC.N3().p()) {
            intent2.putExtra("KEY_POST_WARM_GOODS_SELECT_MEDIA", true);
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        AppCompatActivity context = postMainUIC.getActivity();
        Boolean bool = Boolean.FALSE;
        kotlin.jvm.internal.o.g(context, "context");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Zd(context, intent2, 3, 9, bool, -1);
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.A(1);
        k2Var.F("andr_Post_Page_New_Select", null);
        ((m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ya("FinderPostingPageThumbnail", postMainUIC.getIntent().getIntExtra("key_ref_enter_scene", 0), 0, ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ka(), false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostMainUIC$initDelMediaBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
