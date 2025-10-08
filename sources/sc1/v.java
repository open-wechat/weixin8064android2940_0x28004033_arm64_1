package sc1;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import wq4.n37;

/* loaded from: classes4.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f354731d;

    /* renamed from: e */
    public final /* synthetic */ w f354732e;

    /* renamed from: f */
    public final /* synthetic */ y f354733f;

    public v(p pVar, w wVar, y yVar) {
        this.f354731d = pVar;
        this.f354732e = wVar;
        this.f354733f = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        TextView textView = this.f354731d.f354724f;
        List list = this.f354733f.f354739b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((n37) it.next()).f405360e);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f354732e.getClass();
        if (strArr.length == 0) {
            string = textView.getContext().getString(R.string.a3z);
        } else {
            TextPaint paint = textView.getPaint();
            int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
            String string2 = textView.getContext().getString(R.string.a41);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = textView.getContext().getString(R.string.a40);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            int length = strArr.length;
            int i16 = 0;
            String str = null;
            while (true) {
                if (i16 >= length) {
                    string = str;
                    break;
                }
                kotlin.jvm.internal.o.d(paint);
                StringBuilder sb6 = new StringBuilder();
                int length2 = strArr.length - 1;
                boolean z16 = length2 != i16;
                for (int i17 = 0; i17 < i16; i17++) {
                    sb6.append(strArr[i17]);
                    sb6.append(string3);
                }
                sb6.append(strArr[i16]);
                if (z16) {
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(length2 - i16)}, 1));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    sb6.append(str2);
                }
                String string4 = sb6.toString();
                kotlin.jvm.internal.o.f(string4, "toString(...)");
                int i18 = i16;
                int i19 = length;
                String str3 = string3;
                if (!(new StaticLayout(string4, paint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() <= 1)) {
                    string = string4;
                    break;
                }
                i16 = i18 + 1;
                length = i19;
                string3 = str3;
                str = string4;
            }
            if (str != null) {
                string = str;
            }
        }
        textView.setText(string);
    }
}
