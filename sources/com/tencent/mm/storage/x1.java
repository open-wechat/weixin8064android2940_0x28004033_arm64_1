package com.tencent.mm.storage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.ui.oj;
import java.util.Map;

/* loaded from: classes7.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f183884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f183885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f183886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.q f183887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f183888h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Map map, Context context, di5.l lVar, di5.q qVar, y0 y0Var) {
        super(1);
        this.f183884d = map;
        this.f183885e = context;
        this.f183886f = lVar;
        this.f183887g = qVar;
        this.f183888h = y0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String prefix = (String) obj;
        kotlin.jvm.internal.o.g(prefix, "prefix");
        String strConcat = prefix.concat(".content");
        Map map = this.f183884d;
        String str = (String) map.get(strConcat);
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(prefix.concat(".type")), 0);
        if (1 == iO) {
            Object obj2 = map.get(prefix.concat(".android_color_light"));
            if (oj.C()) {
                obj2 = map.get(prefix.concat(".android_color_dark"));
            }
            SpannableString spannableString = new SpannableString(str);
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0((String) obj2)) {
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor((String) obj2)), 0, str != null ? str.length() : 0, 33);
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "color error", null);
            }
            spannableString.setSpan(new AbsoluteSizeSpan(15, true), 0, str != null ? str.length() : 0, 33);
            return spannableString;
        }
        if (2 != iO) {
            return null;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = map.get(prefix.concat(".pic_url"));
        if (oj.C()) {
            h0Var.f292782d = map.get(prefix.concat(".night_pic_url"));
        }
        Context context = this.f183885e;
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        String str2 = (String) h0Var.f292782d;
        if (str2 == null) {
            str2 = "";
        }
        Bitmap bitmap = (Bitmap) this.f183886f.invoke(str2);
        StringBuilder sb6 = new StringBuilder("[fillDyeingTemplateHorizontalViewItem] loadFromCache bitmap is ok  ");
        sb6.append((bitmap == null || bitmap.isRecycled()) ? false : true);
        sb6.append(" picUrl=");
        sb6.append((String) h0Var.f292782d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", sb6.toString(), null);
        if (bitmap == null || bitmap.isRecycled()) {
            vu0.a.b().m((String) h0Var.f292782d, imageView, new w1(this.f183887g, this.f183888h, h0Var));
            return null;
        }
        SpannableString spannableString2 = new SpannableString("image");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
        int iB = fi5.d.b(js4.e.f() * 16);
        bitmapDrawable.setBounds(0, 0, iB, iB);
        spannableString2.setSpan(new y45.n(bitmapDrawable, 1), 0, 5, 33);
        return spannableString2;
    }
}
