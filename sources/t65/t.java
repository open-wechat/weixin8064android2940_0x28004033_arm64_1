package t65;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import mh4.l2;
import sb0.e3;

/* loaded from: classes3.dex */
public final class t extends UIComponent implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f361901d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f361902e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f361903f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f361904g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f361905h;

    /* renamed from: i, reason: collision with root package name */
    public q2 f361906i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f361901d = oh5.h.a(new o(activity));
        this.f361902e = oh5.h.a(new m(activity));
        this.f361903f = oh5.h.a(new s(activity));
        this.f361904g = oh5.h.a(new r(activity));
        this.f361905h = oh5.h.a(new n(activity));
    }

    public final View B3() {
        Object value = ((oh5.n) this.f361901d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void C3() {
        q2 q2Var = this.f361906i;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        View viewB3 = B3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "resetVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB3, "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "resetVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f361906i = kotlinx.coroutines.l.d(getMainScope(), p1.f293216c, null, new q(this, null), 2, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        long j16 = ((l) zVar.a(activity).a(l.class)).f361872i;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        String str = ((l) zVar.a(activity2).a(l.class)).f361873m;
        int id6 = v16.getId();
        if (id6 == R.id.h__) {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageDownload: " + j16 + ' ' + str, null);
                i8 i8VarN = sn0.g0.U0.n(str, j16);
                if (i8VarN == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageDownload msgInfo is null", null);
                } else {
                    com.tencent.mm.ui.chatting.gallery.n0.k(activity3, i8VarN, true, null);
                }
            }
        } else if (id6 == R.id.h_j) {
            yo.p.f438032a.a(j16, str, getActivity(), 0);
        } else if (id6 == R.id.h_n) {
            AppCompatActivity activity4 = getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            f0 f0Var = (f0) zVar.a(activity4).a(f0.class);
            x0 x0Var = f0Var.f361850r;
            x0 x0Var2 = x0.f361921e;
            if ((x0Var == x0Var2 || f0Var.f361847o == x0Var2) ? false : true) {
                AppCompatActivity activity5 = getActivity();
                kotlin.jvm.internal.o.g(activity5, "activity");
                if (((l) zVar.a(activity5).a(l.class)).B3() != null) {
                    AppCompatActivity activity6 = getActivity();
                    kotlin.jvm.internal.o.g(activity6, "activity");
                    ((f0) zVar.a(activity6).a(f0.class)).F3(j16, str);
                }
            }
        } else if (id6 == R.id.h9g) {
            AppCompatActivity activity7 = getActivity();
            kotlin.jvm.internal.o.g(activity7, "activity");
            if (yo.p.f438033b != null) {
                m2.j("MicroMsg.ImageQueryComposeOp", "dealImageToJumpGalley >> " + j16, null);
                i8 i8VarN2 = sn0.g0.U0.n(str, j16);
                if (i8VarN2 == null) {
                    m2.e("MicroMsg.ImageQueryComposeOp", "dealImageToJumpGalley msgInfo is null", null);
                } else {
                    Intent intent = new Intent();
                    intent.setClass(activity7, MediaHistoryGalleryUI.class);
                    intent.addFlags(67108864);
                    intent.putExtra("key_media_type", 1);
                    intent.putExtra("kintent_talker", i8VarN2.V0());
                    intent.putExtra("key_gallery_enter_scene", 3);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(activity7, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToJumpGalley", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity7.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(activity7, "com/tencent/mm/ui/chatting/gallery/query/ImageQueryComposeOp", "dealImageToJumpGalley", "(Landroid/app/Activity;JLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        boolean z16;
        if (yo.p.f438033b != null) {
            ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            z16 = !l2.l();
            m2.j("MicroMsg.ImageQueryComposeOp", "getWebSearchIsToShow: " + z16, null);
        } else {
            z16 = false;
        }
        oh5.g gVar = this.f361903f;
        if (z16) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z17 = yo.o.f438023a;
        oh5.g gVar2 = this.f361905h;
        if (!z17) {
            Object value2 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            View view2 = (View) value2;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/view/activity/ImageQueryGalleryBottomFunUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup.LayoutParams layoutParams = B3().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin += is4.a.b(getActivity(), yo.p.f438033b != null ? yx4.b.f440279d : 0);
        B3().setLayoutParams(layoutParams2);
        Object value3 = ((oh5.n) this.f361902e).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((View) value3).setOnClickListener(this);
        Object value4 = ((oh5.n) this.f361904g).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        ((View) value4).setOnClickListener(this);
        Object value5 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((View) value5).setOnClickListener(this);
        Object value6 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((View) value6).setOnClickListener(this);
        C3();
    }
}
