package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.layout.NeatLayout;
import x61.b0;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f89200a = new f();

    public final boolean a(MMNeat7extView mMNeat7extView, String str) throws Exception {
        mMNeat7extView.b(str);
        return ((NeatLayout) mMNeat7extView.i(is4.a.b(mMNeat7extView.getContext(), b0.CTRL_INDEX), Integer.MAX_VALUE)).L > 1;
    }

    public final String b(String[] strArr, int i16) {
        int length = strArr.length;
        String string = "";
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            String str = strArr[i17];
            int i19 = i18 + 1;
            if (i18 <= i16) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                if (i18 != i16) {
                    str = str + '\u3001';
                }
                sb6.append(str);
                string = sb6.toString();
            }
            i17++;
            i18 = i19;
        }
        return string;
    }
}
