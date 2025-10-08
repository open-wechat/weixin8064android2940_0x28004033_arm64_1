package xp4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.pi;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f425956a = new f0();

    public final View a(Context context, Integer num, String str, String str2, String imageUrl, int i16, int i17, int i18, String isFinderContact, int i19) {
        int iB;
        int i26;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(imageUrl, "imageUrl");
        kotlin.jvm.internal.o.g(isFinderContact, "isFinderContact");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        View viewInflate = View.inflate(context, R.layout.dzv, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/applet/BizPicShareViewHelper", "initBizPicShareCustomViewDialog", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/pluginsdk/ui/applet/BizPicShareViewHelper", "initBizPicShareCustomViewDialog", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;I)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.sj_);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.sje);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.sjy);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.sjx);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.sjs);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.sju);
        TextView textView = (TextView) viewInflate.findViewById(R.id.sjv);
        ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.qhm);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.qhn);
        ImageView imageView5 = (ImageView) viewInflate.findViewById(R.id.f40357sk5);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.pth);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.sjt);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.sjo);
        g0 g0Var = g0.f425964d;
        g0 g0Var2 = rn0.f.f(num != null ? num.intValue() : 0) ? g0.f425965e : g0Var;
        textView.setText(str);
        textView.setBackgroundColor(is4.a.d(context, R.color.f35333d));
        viewGroup2.setBackgroundColor(is4.a.d(context, R.color.f35333d));
        wu0.f fVar = new wu0.f();
        imageView2.setImageDrawable(gk.e(context, R.raw.picture_filled, is4.a.d(context, R.color.FG_4)));
        imageView2.setVisibility(8);
        viewGroup.setBackgroundColor(is4.a.d(context, R.color.f35331b));
        fVar.f417294o = R.color.a9e;
        fVar.f417281b = true;
        fVar.f417280a = true;
        vu0.a.b().i(imageUrl, imageView, fVar.a(), new e0(imageUrl, imageView2));
        pi.e(context, str2, imageView4, textView2, true, isFinderContact.equals("1"), false);
        g0 g0Var3 = g0Var2;
        if (g0Var3 == g0.f425965e) {
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            if (textView4 != null) {
                int i27 = i19;
                if (i27 == -1) {
                    i27 = 0;
                }
                textView4.setText(rn0.f0.d(i27));
            }
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
        } else if (g0Var3 == g0Var) {
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            String str3 = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i18)}, 1));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            textView3.setText(str3);
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
        }
        String str4 = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i18)}, 1));
        kotlin.jvm.internal.o.f(str4, "format(...)");
        textView3.setText(str4);
        if (i16 <= 0 || i17 <= 0) {
            iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 144);
            i26 = iB;
        } else {
            float f16 = i16;
            float f17 = i17;
            double dA = pi.a(g0Var3.ordinal(), f16, f17);
            iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 144);
            if (dA > 1.0d) {
                i26 = (int) (iB * dA);
            } else {
                int i28 = (int) (iB / dA);
                i26 = iB;
                iB = i28;
            }
            if (f16 / f17 < 0.33f) {
                pi.i(imageView);
            } else {
                pi.f(imageView);
            }
        }
        if (viewGroup.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = i26;
            layoutParams2.height = iB;
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (linearLayout2.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.width = i26;
            linearLayout2.setLayoutParams(layoutParams4);
        }
        linearLayout.setVisibility(0);
        relativeLayout.addView(viewInflate, new RelativeLayout.LayoutParams(-2, -2));
        ViewGroup.LayoutParams layoutParams5 = viewInflate.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams5).addRule(14);
        return relativeLayout;
    }
}
