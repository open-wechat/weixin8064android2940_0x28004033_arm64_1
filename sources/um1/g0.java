package um1;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class g0 {
    public static String a(int i16, String str, boolean z16) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.CardViewUtil", "toApply is null", null);
            return "";
        }
        if (i16 <= 0) {
            m2.e("MicroMsg.CardViewUtil", "unitSpace is 0", null);
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        int i17 = 0;
        while (i17 < str.length()) {
            sb6.append(str.charAt(i17));
            i17++;
            if (i17 % i16 == 0) {
                if (z16) {
                    sb6.append(" ");
                } else if (i17 != str.length()) {
                    sb6.append("-");
                }
            }
        }
        return sb6.toString();
    }

    public static void b(ImageView imageView, String str, int i16, int i17, boolean z16) {
        if (imageView == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(i17);
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = gm1.q.m(str);
        fVar.f417281b = true;
        fVar.f417299t = z16;
        fVar.f417280a = true;
        fVar.f417290k = i16;
        fVar.f417289j = i16;
        fVar.f417294o = i17;
        vu0.a.b().h(str, imageView, fVar.a());
    }

    public static void c(Context context, ImageView imageView, String str, int i16, int i17, boolean z16, int i18) {
        if (imageView == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            d(context, imageView, i17, i18);
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = vj0.b.D();
        fVar.f417285f = gm1.q.m(str);
        fVar.f417281b = true;
        fVar.f417299t = z16;
        fVar.f417280a = true;
        fVar.f417290k = i16;
        fVar.f417289j = i16;
        fVar.f417294o = i17;
        vu0.a.b().i(str, imageView, fVar.a(), new d0(imageView, i18, context, i17));
    }

    public static void d(Context context, ImageView imageView, int i16, int i17) {
        x3.h(new e0(imageView, i16, i17));
    }

    public static void e(TextView textView, int i16) {
        switch (i16) {
            case 0:
                textView.setText(R.string.avs);
                break;
            case 1:
                textView.setText(R.string.avn);
                break;
            case 2:
                textView.setText(R.string.avq);
                break;
            case 3:
                textView.setText(R.string.avp);
                break;
            case 4:
                textView.setText(R.string.avt);
                break;
            case 5:
                textView.setText(R.string.avu);
                break;
            case 6:
                textView.setText(R.string.avo);
                break;
            case 7:
                textView.setText(R.string.avr);
                break;
        }
    }
}
