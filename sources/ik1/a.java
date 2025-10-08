package ik1;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.TextView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import jk1.e;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44321ku;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) {
        e item = (e) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Context context = holder.f20431e;
        if (i16 == 0) {
            layoutParams.height = is4.a.b(context, 48);
        } else {
            layoutParams.height = is4.a.b(context, 68);
        }
        TextView textView = (TextView) holder.itemView.findViewById(R.id.alw);
        TextPaint paint = textView != null ? textView.getPaint() : null;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        TextPaint paint2 = textView != null ? textView.getPaint() : null;
        if (paint2 != null) {
            paint2.setStrokeWidth(0.8f);
        }
        textView.setText(item.f280499f);
        m2.j("MicroMsg.BizPCRecentReadDateConvert", "dateTv.text = " + ((Object) textView.getText()), null);
    }
}
