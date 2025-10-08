package ww0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f417750a = new i();

    public final View a(Context context, ArrayList keyWordList, int i16) {
        o.g(context, "context");
        o.g(keyWordList, "keyWordList");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i17 = 0;
        for (Object obj : keyWordList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            oh5.l lVar = (oh5.l) obj;
            String str = (String) lVar.f319907d;
            String str2 = (String) lVar.f319908e;
            int size = keyWordList.size();
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.cxb, (ViewGroup) null, false);
            viewInflate.setContentDescription(str + ' ' + str2);
            ((TextView) viewInflate.findViewById(R.id.hq7)).setText(str);
            ((TextView) viewInflate.findViewById(R.id.owj)).setText(str2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i17 != size - 1) {
                layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36677hf);
            }
            if (i17 == 0) {
                layoutParams.topMargin = i16;
            }
            viewInflate.setLayoutParams(layoutParams);
            linearLayout.addView(viewInflate);
            i17 = i18;
        }
        return linearLayout;
    }
}
