package pl3;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.RepairerActionEvent;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import dl.vq;
import java.util.LinkedList;
import java.util.List;
import tw4.t4;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class z2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ad5 f328349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f328350e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ll3.d f328351f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f328352g;

    public z2(ad5 ad5Var, List list, ll3.d dVar, d3 d3Var) {
        this.f328349d = ad5Var;
        this.f328350e = list;
        this.f328351f = dVar;
        this.f328352g = d3Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ad5 ad5Var = this.f328349d;
        LinkedList values = ad5Var.f394672g;
        kotlin.jvm.internal.o.f(values, "values");
        String str = (String) ph5.n0.Y(values, menuItem.getItemId());
        if (str != null) {
            List list = this.f328350e;
            String str2 = (String) list.get(list.size() - 1);
            switch (str2.hashCode()) {
                case -1808118735:
                    if (str2.equals("String")) {
                        v55.c1 c1Var = v55.c1.f378898a;
                        String key = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key, "key");
                        c1Var.o(key, str);
                        break;
                    }
                    break;
                case 73679:
                    if (str2.equals("Int")) {
                        v55.c1 c1Var2 = v55.c1.f378898a;
                        String key2 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key2, "key");
                        c1Var2.o(key2, Integer.valueOf(Integer.parseInt(str)));
                        break;
                    }
                    break;
                case 2374300:
                    if (str2.equals("Long")) {
                        v55.c1 c1Var3 = v55.c1.f378898a;
                        String key3 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key3, "key");
                        c1Var3.o(key3, Long.valueOf(Long.parseLong(str)));
                        break;
                    }
                    break;
                case 67973692:
                    if (str2.equals("Float")) {
                        v55.c1 c1Var4 = v55.c1.f378898a;
                        String key4 = ad5Var.f394669d;
                        kotlin.jvm.internal.o.f(key4, "key");
                        c1Var4.o(key4, Float.valueOf(Float.parseFloat(str)));
                        break;
                    }
                    break;
            }
            ll3.d dVar = this.f328351f;
            ll3.d dVar2 = (ll3.d) dVar.F0();
            dVar2.f298703g = str;
            d3 d3Var = this.f328352g;
            MvvmList mvvmList = d3Var.f328179d;
            if (mvvmList != null) {
                MvvmList.z(mvvmList, dVar2, false, 2, null);
            }
            RepairerActionEvent repairerActionEvent = new RepairerActionEvent();
            vq vqVar = repairerActionEvent.f52026g;
            vqVar.f214394a = 1;
            vqVar.f214395b = ad5Var.f394669d;
            vqVar.f214396c = str;
            repairerActionEvent.e();
            AppCompatActivity activity = d3Var.getActivity();
            ad5 item = dVar.f298702f;
            kotlin.jvm.internal.o.g(item, "item");
            kotlin.jvm.internal.o.g(activity, "activity");
            if (item.f394673h == 1) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
                r1Var.g("\u8bbe\u7f6e\u7248\u672c\u53f7\u9700\u8981\u91cd\u542f\u5fae\u4fe1\u624d\u751f\u6548\uff01");
                r1Var.a(true);
                r1Var.b(new ll3.a(activity));
                r1Var.o();
            }
        }
    }
}
