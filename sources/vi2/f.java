package vi2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import wq4.mj;

/* loaded from: classes2.dex */
public final class f extends UIComponent {

    /* renamed from: d */
    public String f382226d;

    /* renamed from: e */
    public b32.s1 f382227e;

    /* renamed from: f */
    public final ArrayList f382228f;

    /* renamed from: g */
    public ImageView f382229g;

    /* renamed from: h */
    public TextView f382230h;

    /* renamed from: i */
    public LinearLayout f382231i;

    /* renamed from: m */
    public FinderAccountSwitchDrawer f382232m;

    /* renamed from: n */
    public ArrayList f382233n;

    /* renamed from: o */
    public WxRecyclerAdapter f382234o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382226d = "";
        this.f382228f = new ArrayList();
    }

    public final void B3(String str, String str2) {
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(str, null, 2, null);
        ImageView imageView = this.f382229g;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("avatarIv");
            throw null;
        }
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        TextView textView = this.f382230h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("nickTv");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = getContext();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
    }

    public final void C3() {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        b32.s1 s1Var = this.f382227e;
        if (s1Var != null) {
            mj mjVarA = b32.d.a(s1Var, true);
            f0Var = oh5.f0.f319900a;
            if (mjVarA != null) {
                B3(mjVarA.getString(2), mjVarA.getString(1));
                View viewFindViewById = getActivity().findViewById(R.id.as3);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/post/FinderPostAccountUIC", "showContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/post/FinderPostAccountUIC", "showContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                B3(s1Var.field_avatarUrl, s1Var.G0());
                View viewFindViewById2 = getActivity().findViewById(R.id.as3);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/post/FinderPostAccountUIC", "showContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/post/FinderPostAccountUIC", "showContact", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            ImageView imageView = this.f382229g;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("avatarIv");
                throw null;
            }
            imageView.setVisibility(0);
            TextView textView = this.f382230h;
            if (textView == null) {
                kotlin.jvm.internal.o.o("nickTv");
                throw null;
            }
            textView.setVisibility(0);
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ImageView imageView2 = this.f382229g;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("avatarIv");
                throw null;
            }
            imageView2.setVisibility(8);
            TextView textView2 = this.f382230h;
            if (textView2 != null) {
                textView2.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("nickTv");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        q12.b bVarQ;
        String strE = np2.c.e(getActivity());
        this.f382226d = strE;
        if (!x8.K0(strE)) {
            this.f382227e = b32.h.f11556a.b(this.f382226d);
        }
        boolean booleanExtra = getIntent().getBooleanExtra("key_finder_post_can_switch_account", false);
        ArrayList arrayList = this.f382228f;
        if (booleanExtra) {
            k12.b bVar = k12.b.f285577e;
            q12.b bVarT = k12.a.T(bVar, this.f382226d, false, 2, null);
            if (bVarT != null) {
                arrayList.add(bVarT);
            } else {
                if (this.f382226d.length() > 0) {
                    q12.b bVar2 = new q12.b(this.f382226d);
                    b32.s1 s1VarB = b32.h.f11556a.b(this.f382226d);
                    if (s1VarB != null) {
                        bVar2.field_avatarUrl = s1VarB.getAvatarUrl();
                        bVar2.field_nickname = s1VarB.G0();
                    }
                    arrayList.add(bVar2);
                }
            }
            if (bVarT == null && (bVarQ = k12.a.q(bVar, false, 1, null)) != null) {
                arrayList.add(bVarQ);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderPostAccountUIC", "[initData] curUserName:" + this.f382226d + " account.size:" + arrayList.size(), null);
        }
        View viewFindViewById = getActivity().findViewById(R.id.l00);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f382229g = (ImageView) viewFindViewById;
        View viewFindViewById2 = getActivity().findViewById(R.id.l0t);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f382230h = (TextView) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.l1r);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f382231i = (LinearLayout) viewFindViewById3;
        C3();
        fk2.x1 x1Var = fk2.x1.f230685a;
        LinearLayout linearLayout = this.f382231i;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("switchLayout");
            throw null;
        }
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        fk2.x1.l(x1Var, linearLayout, "switch_account", 0, 0, ph5.b1.d(new oh5.l("enter_scene", finderFeedReportObject != null ? Integer.valueOf(finderFeedReportObject.getEnterScene()) : null)), null, 44, null);
        if (arrayList.size() < 2) {
            LinearLayout linearLayout2 = this.f382231i;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("switchLayout");
                throw null;
            }
        }
        LinearLayout linearLayout3 = this.f382231i;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("switchLayout");
            throw null;
        }
        linearLayout3.setVisibility(0);
        LinearLayout linearLayout4 = this.f382231i;
        if (linearLayout4 != null) {
            linearLayout4.setOnClickListener(new e(this));
        } else {
            kotlin.jvm.internal.o.o("switchLayout");
            throw null;
        }
    }
}
