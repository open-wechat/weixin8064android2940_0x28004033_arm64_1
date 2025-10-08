package wd2;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p62.m8;
import p62.n8;
import p62.o8;
import p62.pb;
import wq4.ey1;
import wq4.rv1;

/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390800d;

    public b1(x3 x3Var) {
        this.f390800d = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        View decorView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x3 x3Var = this.f390800d;
        if (x3Var.f391186z1 != null) {
            x62.h hVar = new x62.h(x3Var.getContext(), x3Var.getContext().getString(R.string.nlp), x3Var.getContext().getString(R.string.nls), x3Var.getContext().getString(R.string.nlq), x3Var.getContext().getString(R.string.nlr));
            hVar.R = new y0(x3Var, hVar);
            hVar.A();
        } else if (!x3Var.b4()) {
            rv1 rv1VarJ3 = x3Var.W1 ? x3Var.J3() : x3Var.I3(x3Var.I1);
            com.tencent.mm.sdk.platformtools.m2.j(x3Var.f391145d, "#previewData introduction:" + rv1VarJ3.getString(3) + " introduction_extend:" + rv1VarJ3.getString(23), null);
            Activity context = x3Var.getContext();
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity != null) {
                mMFragmentActivity.hideVKB();
            }
            Activity context2 = x3Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            o8 o8Var = (o8) zVar.a((AppCompatActivity) context2).a(o8.class);
            o8Var.getClass();
            if (o8Var.B1) {
                View viewFindViewById = o8Var.findViewById(R.id.tkh);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC", "loadPreviewData", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeWithPreviewUIC", "loadPreviewData", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View viewInflate = o8Var.getActivity().getLayoutInflater().inflate(R.layout.aw5, (ViewGroup) null);
                Window window = o8Var.getActivity().getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    s65.n6.b(decorView, viewInflate);
                }
                o8Var.B1 = true;
            }
            o8Var.f324936s1.f325028b = rv1VarJ3;
            o8Var.f324934r1 = b32.h.f11556a.b(np2.c.e(o8Var.getContext()));
            o8Var.Y3();
            o8Var.X3();
            pb pbVar = pb.f325059a;
            List list = pb.f325061c;
            ArrayList arrayList3 = (ArrayList) list;
            ey1 ey1Var = arrayList3.size() <= 0 ? (ey1) ph5.n0.X(list) : (ey1) arrayList3.get(0);
            if (ey1Var == null) {
                ey1Var = new ey1();
            }
            o8Var.j4(ey1Var);
            o8Var.i4();
            int size = ((ArrayList) list).size();
            oh5.g gVar = o8Var.V;
            if (size > 0) {
                ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
            }
            ((TextView) ((oh5.n) gVar).getValue()).setOnClickListener(new m8(o8Var));
            o8Var.f324947x1 = new n8(o8Var);
            Activity context3 = x3Var.getContext();
            kotlin.jvm.internal.o.g(context3, "context");
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((o8) zVar.a((AppCompatActivity) context3).a(o8.class)).f324950y1 = new a1(x3Var);
        } else if (x3Var.W1) {
            x3Var.G3("", -1);
        } else {
            x3Var.F3(x3Var.I1, "", -1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveNoticeUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
