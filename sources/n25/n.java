package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.a1;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dz0.w6;
import java.util.ArrayList;
import pp2.f5;
import s00.x0;
import wq4.o15;

/* loaded from: classes7.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f308488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dn4.d f308490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ux4.e f308491g;

    public n(o oVar, Context context, dn4.d dVar, ux4.e eVar) {
        this.f308488d = oVar;
        this.f308489e = context;
        this.f308490f = dVar;
        this.f308491g = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderNameCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f308489e;
        kotlin.jvm.internal.o.f(context, "$context");
        this.f308488d.getClass();
        Intent intent = new Intent();
        ux4.e eVar = this.f308491g;
        String string = eVar.getString(eVar.f25376d + 1);
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = eVar.f25376d;
        i8 i8VarK = f0Var.k(eVar.getString(i16 + 1), eVar.getLong(i16 + 0));
        if (d3.E4(string)) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
            intent.putExtra("report_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
            intent.putExtra("report_scene", 1);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(d3.E4(string) ? 3 : 2, 3, 32, intent);
        intent.putExtra("key_enter_profile_type", 4);
        intent.putExtra("key_entrance_type", 0);
        intent.putExtra("key_from_comment_scene", 11);
        intent.putExtra("from_user", string);
        dn4.d dVar = this.f308490f;
        intent.putExtra("key_ec_source", dVar.p());
        intent.putExtra("finder_username", dVar.getUsername());
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_user_name", dVar.getNickname());
        intent.putExtra("key_finder_teen_mode_user_id", dVar.getUsername());
        if (i8VarK != null) {
            intent.putExtra("key_from_user_name", xc0.a.a(i8VarK));
            intent.putExtra("key_to_user_name", xc0.a.b(i8VarK));
            ((v4) ((x0) bv4.n0.c(x0.class))).Rb(intent, i8VarK, new o15());
        }
        ((f5) bv4.n0.c(f5.class)).getClass();
        a1.f11528a.t(context, intent);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderNameCardView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
