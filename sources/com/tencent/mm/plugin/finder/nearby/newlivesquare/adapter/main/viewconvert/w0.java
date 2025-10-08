package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class w0 extends c75.r {

    /* renamed from: f */
    public static final int f115043f = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 80);

    /* renamed from: g */
    public static final int f115044g = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 108);

    /* renamed from: h */
    public static final Map f115045h = new HashMap();

    /* renamed from: e */
    public final boolean f115046e;

    public w0(boolean z16) {
        this.f115046e = z16;
    }

    @Override // c75.r
    public int e() {
        return this.f115046e ? R.layout.dv2 : R.layout.c6r;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00fe  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r24, c75.c r25, int r26, int r27, boolean r28, java.util.List r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 956
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.w0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        TextView textView;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!this.f115046e || (textView = (TextView) holder.n(R.id.rqu)) == null) {
            return;
        }
        sj.a(textView);
    }

    public final void n(int i16, ImageView imageView, ug2.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingConvert", "#renderToBlurBg nickName=" + nVar.getFeedObject().getNickName() + " load with url onProcessBitmap: color=" + i16, null);
        v0 v0Var = new v0(i16 | (-16777216));
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setShaderFactory(v0Var);
        imageView.setBackground(paintDrawable);
        imageView.setVisibility(0);
    }
}
