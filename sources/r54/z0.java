package r54;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.TextStatusOtherTopicFriendsActivity;
import com.tencent.mm.plugin.textstatus.ui.dd;
import com.tencent.mm.storage.y2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import org.json.JSONException;
import s44.q1;
import s44.r1;

/* loaded from: classes10.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342614d;

    public z0(e1 e1Var) {
        this.f342614d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f342614d;
        e1Var.getClass();
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        int i16 = kotlin.jvm.internal.o.b(tf1.a.a(), e1Var.f342490h) ? 6 : 4;
        f64.b bVar = f64.b.f226103a;
        String strA = bVar.a(e1Var.u(i16), r1.d().f351854a, false);
        f64.o oVar = f64.o.f226133a;
        f64.o.g(oVar, e1Var.s(), 28L, strA, e1Var.Q, 0L, 0L, 0L, e1Var.u(i16), null, null, 0L, 1904, null);
        Context contextS = e1Var.s();
        if (e1Var.f342486d.f351826g == 5) {
            q1 q1VarD = r1.d();
            int i17 = q1VarD.f351854a;
            if (i17 != 0) {
                rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_FRIENDS_BUTTON_STYLE_CLICK_TAG_STRING, r1.c(String.valueOf(i17), q1VarD.f351855b));
            }
            p64.s sVar = e1Var.f342506t1;
            if (sVar != null && sVar.f325426a) {
                rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_SQUARE_RED_DOT_TAG_STRING, r1.c("squrered", sVar.f325427b));
            }
        }
        dd.a(TextStatusOtherTopicFriendsActivity.f163719y, contextS, null, 6, e1Var.u(6), r1.d().f351854a, false, 34, null);
        f64.o.f(oVar, 52L, bVar.a(e1Var.u(kotlin.jvm.internal.o.b(tf1.a.a(), e1Var.f342490h) ? 6 : 4), r1.d().f351854a, false), com.tencent.mm.plugin.finder.gallery.b0.f105517b, 0L, null, 0L, 56, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogic$update$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
