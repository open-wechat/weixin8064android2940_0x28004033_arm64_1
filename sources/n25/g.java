package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import b32.a1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import dz0.w6;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.f5;
import wq4.a72;
import wq4.po0;
import wq4.rm2;
import wq4.wm2;

/* loaded from: classes4.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f308447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ux4.a f308449f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wm2 f308450g;

    public g(i iVar, Context context, ux4.a aVar, wm2 wm2Var) {
        this.f308447d = iVar;
        this.f308448e = context;
        this.f308449f = aVar;
        this.f308450g = wm2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderActivityView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f308448e;
        kotlin.jvm.internal.o.f(context, "$context");
        ux4.a aVar = this.f308449f;
        String string = aVar.getString(aVar.f25376d + 1);
        this.f308447d.getClass();
        Intent intent = new Intent();
        wm2 wm2Var = this.f308450g;
        intent.putExtra("key_topic_title", wm2Var.getString(0));
        intent.putExtra("key_topic_type", wm2Var.getInteger(1));
        if (wm2Var.getInteger(1) == 4) {
            intent.putExtra("KEY_FOLLOW_ID", wm2Var.getString(5));
        } else if (wm2Var.getInteger(1) == 7 || (wm2Var.getInteger(1) == 15 && ((po0) wm2Var.getCustom(6)) != null)) {
            po0 po0Var = (po0) wm2Var.getCustom(6);
            kotlin.jvm.internal.o.d(po0Var);
            intent.putExtra("key_activity_name", po0Var.getString(1));
            po0 po0Var2 = (po0) wm2Var.getCustom(6);
            kotlin.jvm.internal.o.d(po0Var2);
            intent.putExtra("key_activity_id", ah0.v.Y(po0Var2.getString(0)));
            po0 po0Var3 = (po0) wm2Var.getCustom(6);
            kotlin.jvm.internal.o.d(po0Var3);
            intent.putExtra("key_nick_name", po0Var3.getString(2));
            po0 po0Var4 = (po0) wm2Var.getCustom(6);
            kotlin.jvm.internal.o.d(po0Var4);
            intent.putExtra("key_display_mask", po0Var4.getLong(4));
            intent.putExtra("key_cover_url", wm2Var.getString(2));
        }
        a72 a72Var = new a72();
        if (((rm2) wm2Var.getCustom(4)) != null) {
            rm2 rm2Var = (rm2) wm2Var.getCustom(4);
            kotlin.jvm.internal.o.d(rm2Var);
            a72Var.set(5, rm2Var.getString(0));
            rm2 rm2Var2 = (rm2) wm2Var.getCustom(4);
            kotlin.jvm.internal.o.d(rm2Var2);
            a72Var.set(0, Float.valueOf(rm2Var2.getFloat(1)));
            rm2 rm2Var3 = (rm2) wm2Var.getCustom(4);
            kotlin.jvm.internal.o.d(rm2Var3);
            a72Var.set(1, Float.valueOf(rm2Var3.getFloat(2)));
            try {
                intent.putExtra("key_topic_poi_location", a72Var.toByteArray());
            } catch (IOException unused) {
                m2.e("ChattingFinderActivityView", "location toByteArray exception", null);
            }
        }
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_from_user", string);
        intent.putExtra("key_report_scene", d3.E4(string) ? 2 : 1);
        intent.putExtra("KEY_TAB_TYPE", 6);
        if (d3.E4(string)) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
        }
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        int i16 = wm2Var.getInteger(1) == 7 ? 59 : 22;
        intent.putExtra("key_activity_profile_src_type", "3");
        intent.putExtra("key_entrance_type", 0);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(d3.E4(string) ? 3 : 2, 2, i16, intent);
        if (wm2Var.getInteger(1) == 15) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            if (((w6) ((f5) bv4.n0.c(f5.class))).xg()) {
                bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                com.tencent.mm.plugin.finder.assist.j0.og((com.tencent.mm.plugin.finder.assist.j0) mVarC, context, intent, false, 4, null);
            } else {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).qh(context);
            }
        } else {
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1.f11528a.k(context, intent, 4);
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderActivityView$onUpdateViewModel$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
