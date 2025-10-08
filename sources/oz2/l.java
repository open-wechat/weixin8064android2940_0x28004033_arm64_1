package oz2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f40.e f323356d;

    /* renamed from: e */
    public final /* synthetic */ AbsLabelUserDialog f323357e;

    /* renamed from: f */
    public final /* synthetic */ int f323358f;

    public l(f40.e eVar, AbsLabelUserDialog absLabelUserDialog, int i16) {
        this.f323356d = eVar;
        this.f323357e = absLabelUserDialog;
        this.f323358f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        e64.k2 k2VarA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/AbsLabelUserDialog$handleDataResult$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f40.e eVar = this.f323356d;
        boolean z16 = eVar.f225789e;
        AbsLabelUserDialog absLabelUserDialog = this.f323357e;
        if (z16) {
            absLabelUserDialog.cancel();
        }
        f40.a aVar = eVar.f225790f;
        if (aVar != null) {
            ArrayList<String> arrayList2 = absLabelUserDialog.f134711v;
            ArrayList arrayList3 = absLabelUserDialog.f134710u;
            p64.l0 l0Var = (p64.l0) aVar;
            if (l0Var.f325376a.f225788d) {
                p64.q0 q0Var = p64.q0.f325403a;
                Context context = l0Var.f325377b;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                b64.f statusItem = l0Var.f325378c;
                kotlin.jvm.internal.o.g(statusItem, "statusItem");
                String str = statusItem.field_StatusID;
                if (activity == null || x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusGroupVisibilityHelper", "jumpEditGroupVisibility: failed context, " + str, null);
                } else {
                    Intent className = new Intent().setClassName(activity, "com.tencent.mm.plugin.textstatus.ui.TextStatusNewLabelUI");
                    kotlin.jvm.internal.o.f(className, "setClassName(...)");
                    className.putExtra("KEY_EDIT_VISIBILITY_FEED_ID", str);
                    e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(activity, 9, e64.p0.class);
                    className.putExtra("KEY_EDIT_VISIBILITY_FROM_SCENE", p0Var != null ? Integer.valueOf(p0Var.f219292m) : 0L);
                    if (arrayList2 != null) {
                        if ((arrayList2.isEmpty() ^ true ? arrayList2 : null) != null) {
                            className.putStringArrayListExtra("label_id", arrayList2);
                        }
                    }
                    int i16 = this.f323358f;
                    className.putExtra("KLabel_range_index", i16);
                    className.putExtra("Kother_user_name_list", x8.c1(arrayList3, ","));
                    if (i16 == 0 && (k2VarA = q0Var.a()) != null) {
                        className.putExtra("k_last_range_visible_state", k2VarA.f219209d);
                        className.putExtra("k_last_range_label_list", k2VarA.f219211f);
                        className.putExtra("k_last_range_user_list", k2VarA.f219210e);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(className);
                    Collections.reverse(arrayList4);
                    Activity activity2 = activity;
                    ie0.a.d(activity2, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "jumpEditGroupVisibility", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;ILjava/util/ArrayList;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList4.get(0));
                    ie0.a.f(activity2, "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper", "jumpEditGroupVisibility", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;ILjava/util/ArrayList;Ljava/util/ArrayList;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    f64.o.g(f64.o.f226133a, activity, 97L, null, statusItem, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/AbsLabelUserDialog$handleDataResult$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
