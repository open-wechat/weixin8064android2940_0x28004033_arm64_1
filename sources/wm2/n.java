package wm2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingView;
import com.tencent.mm.plugin.finder.view.n8;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g32.m4;
import g32.n4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import tw4.e1;
import vi2.g1;
import wq4.al2;
import wq4.ex0;

/* loaded from: classes2.dex */
public final class n implements k1 {

    /* renamed from: d */
    public final MMActivity f393626d;

    /* renamed from: e */
    public final z3 f393627e;

    /* renamed from: f */
    public final String f393628f;

    /* renamed from: g */
    public final io2.p f393629g;

    /* renamed from: h */
    public Bundle f393630h;

    /* renamed from: i */
    public Intent f393631i;

    /* renamed from: m */
    public int f393632m;

    /* renamed from: n */
    public final FinderExtendReadingView f393633n;

    /* renamed from: o */
    public r3 f393634o;

    public n(MMActivity activity, z3 keyboardHeightProvider) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(keyboardHeightProvider, "keyboardHeightProvider");
        this.f393626d = activity;
        this.f393627e = keyboardHeightProvider;
        this.f393628f = "Finder.FinderExtendReadingWidget";
        this.f393633n = (FinderExtendReadingView) activity.findViewById(R.id.dlj);
        this.f393629g = new io2.p(activity, new b(this), new c(this));
    }

    public static void b(n nVar, String link, String title, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        nVar.getClass();
        kotlin.jvm.internal.o.g(link, "link");
        kotlin.jvm.internal.o.g(title, "title");
        if (!z16) {
            ex0 ex0Var = new ex0();
            ex0Var.set(0, link);
            ex0Var.set(1, title);
            ex0Var.set(3, Integer.valueOf(i16));
            Bundle bundle = nVar.f393630h;
            if (bundle != null) {
                bundle.putByteArray("post_extend_reading", ex0Var.toByteArray());
            }
        }
        Intent intent = nVar.f393631i;
        if (intent != null) {
            intent.putExtra("saveExtendReadingLink", link);
        }
        Intent intent2 = nVar.f393631i;
        if (intent2 != null) {
            intent2.putExtra("saveExtendReadingTitle", title);
        }
        Intent intent3 = nVar.f393631i;
        if (intent3 != null) {
            intent3.putExtra("saveExtendReadingStyle", i16);
        }
    }

    public static /* synthetic */ void e(n nVar, String str, String str2, int i16, int i17, FinderJumpInfo finderJumpInfo, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        int i19 = i17;
        if ((i18 & 16) != 0) {
            finderJumpInfo = null;
        }
        nVar.d(str, str2, i16, i19, finderJumpInfo);
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        io2.p pVar = this.f393629g;
        pVar.getClass();
        b32.h.f11556a.b(np2.c.e(pVar.f271730d));
    }

    public final void a(String link, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(link, "link");
        if (z16) {
            return;
        }
        this.f393633n.setVerifyingState(link);
        r3 r3Var = this.f393634o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        String string = this.f393626d.getResources().getString(R.string.cuc);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        r3 r3VarP = e1.P(this.f393626d, "", string, true, false, null);
        this.f393634o = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
        Map map = n4.f235582a;
        al2 al2VarD = np2.c.d(this.f393626d);
        e eVar = new e(this);
        String string2 = wk5.n0.q0(link).toString();
        Map map2 = n4.f235582a;
        if (map2.containsKey(string2)) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
            if (!x8.K0((String) linkedHashMap.get(string2))) {
                Object obj = linkedHashMap.get(string2);
                kotlin.jvm.internal.o.d(obj);
                eVar.K(0, "", string2, obj, 0, 2, null);
                StringBuilder sb6 = new StringBuilder("verify in cache ");
                sb6.append(string2);
                sb6.append(", ");
                Object obj2 = linkedHashMap.get(string2);
                kotlin.jvm.internal.o.d(obj2);
                sb6.append((String) obj2);
                m2.j("Finder.FinderExtendReadingVerifier", sb6.toString(), null);
                return;
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(new m4(string2, al2VarD, eVar));
    }

    public final void c() {
        FinderExtendReadingView finderExtendReadingView = this.f393633n;
        TextView textView = (TextView) finderExtendReadingView.f123268p.findViewById(R.id.dla);
        Context context = finderExtendReadingView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        g1 g1Var = (g1) zVar.a((AppCompatActivity) context).a(g1.class);
        boolean z16 = g1Var.F3() && !g1Var.D3();
        im2.m mVar = im2.m.f271005a;
        if (z16) {
            Context context2 = finderExtendReadingView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            if (mVar.c(np2.c.e(context2))) {
                textView.setText(finderExtendReadingView.getContext().getString(R.string.lhy));
                return;
            } else {
                textView.setText(finderExtendReadingView.getContext().getString(R.string.lhz));
                return;
            }
        }
        Context context3 = finderExtendReadingView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        if (mVar.c(np2.c.e(context3))) {
            textView.setText(finderExtendReadingView.getContext().getString(R.string.li1));
        } else {
            textView.setText(finderExtendReadingView.getContext().getString(R.string.li2));
        }
    }

    public final void d(String link, String title, int i16, int i17, FinderJumpInfo finderJumpInfo) {
        kotlin.jvm.internal.o.g(link, "link");
        kotlin.jvm.internal.o.g(title, "title");
        if (x8.K0(link) || x8.K0(title)) {
            return;
        }
        this.f393632m = i16;
        if (i16 != 2) {
            b(this, link, title, i16, false, 8, null);
            FinderExtendReadingView finderExtendReadingView = this.f393633n;
            finderExtendReadingView.getClass();
            finderExtendReadingView.isVerifyState = false;
            finderExtendReadingView.hasSet = true;
            View view = finderExtendReadingView.f123268p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = finderExtendReadingView.f123269q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = finderExtendReadingView.f123270r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = finderExtendReadingView.f123271s;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = finderExtendReadingView.f123272t;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView", "setSuccState", "(Ljava/lang/String;Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderExtendReadingView.setTitle(title);
            finderExtendReadingView.setLink(link);
            finderExtendReadingView.setStyle(Integer.valueOf(i16));
            finderExtendReadingView.f123274v.setText(title);
            WeImageView weImageView = finderExtendReadingView.f123275w;
            if (i16 == 0) {
                weImageView.setImageResource(R.raw.icons_outlined_link);
                weImageView.setIconColor(is4.a.d(finderExtendReadingView.getContext(), R.color.m));
            } else if (i16 == 1) {
                weImageView.setImageResource(R.raw.icons_filled_finder_red_envelope);
                weImageView.setIconColor(is4.a.d(finderExtendReadingView.getContext(), R.color.n1));
            }
            finderExtendReadingView.f123271s.setOnClickListener(new n8(finderExtendReadingView, link));
            MMActivity activity = this.f393626d;
            if (i16 == 1) {
                kotlin.jvm.internal.o.g(activity, "activity");
                ((zl2.f0) d05.z.f207384a.a(activity).a(zl2.f0.class)).f446069g = finderJumpInfo;
            }
            kotlin.jvm.internal.o.g(activity, "activity");
            ((g1) d05.z.f207384a.a(activity).a(g1.class)).J3();
        }
    }
}
