package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.io.IOException;
import java.util.ArrayList;
import pp2.f5;
import wq4.a72;
import wq4.rm2;
import wq4.wm2;
import wq4.z04;

/* loaded from: classes4.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f308454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ux4.a f308456f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wm2 f308457g;

    public h(i iVar, Context context, ux4.a aVar, wm2 wm2Var) {
        this.f308454d = iVar;
        this.f308455e = context;
        this.f308456f = aVar;
        this.f308457g = wm2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFinderActivityView$onUpdateViewModel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f308455e;
        kotlin.jvm.internal.o.f(context, "$context");
        ux4.a aVar = this.f308456f;
        String string = aVar.getString(aVar.f25376d + 1);
        this.f308454d.getClass();
        Intent intent = new Intent();
        wm2 wm2Var = this.f308457g;
        intent.putExtra("key_feed_id", ah0.v.Y(wm2Var.getString(7)));
        intent.putExtra("key_topic_title", wm2Var.getString(0));
        intent.putExtra("key_topic_type", wm2Var.getInteger(1));
        if (((z04) wm2Var.getCustom(8)) != null) {
            z04 z04Var = (z04) wm2Var.getCustom(8);
            kotlin.jvm.internal.o.d(z04Var);
            intent.putExtra("key_activity_id", ah0.v.Y(z04Var.getString(0)));
            intent.putExtra("key_activity_name", wm2Var.getString(0));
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
        intent.putExtra("key_finder_teen_mode_user_name", "");
        intent.putExtra("key_finder_teen_mode_user_id", "");
        intent.putExtra("key_entrance_type", 0);
        ((f5) bv4.n0.c(f5.class)).getClass();
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Yg(context, intent);
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFinderActivityView$onUpdateViewModel$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
