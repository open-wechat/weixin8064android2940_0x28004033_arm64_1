package com.tencent.mm.storage;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.tencent.mm.ui.oj;
import java.util.Map;

/* loaded from: classes7.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f183808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Map map) {
        super(1);
        this.f183808d = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        String prefix = (String) obj;
        kotlin.jvm.internal.o.g(prefix, "prefix");
        String strConcat = prefix.concat(".content");
        Map map = this.f183808d;
        String str = (String) map.get(strConcat);
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        Object obj2 = map.get(prefix.concat(".android_color_light"));
        if (oj.C()) {
            obj2 = map.get(prefix.concat(".android_color_dark"));
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(prefix.concat(".bold")), 0) == 1;
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(prefix.concat(".size")), 15);
        SpannableString spannableString = new SpannableString(string);
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0((String) obj2)) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor((String) obj2)), 0, string.length(), 33);
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "color error", null);
        }
        if (z16) {
            spannableString.setSpan(new StyleSpan(1), 0, string.length(), 33);
        }
        if (iO > 0) {
            spannableString.setSpan(new AbsoluteSizeSpan(iO, true), 0, string.length(), 33);
        }
        return spannableString;
    }
}
