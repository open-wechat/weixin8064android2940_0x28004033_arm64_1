package e32;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.StrokeTextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class d1 extends wo.o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f218155a;

    public d1(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f218155a = context;
    }

    @Override // wo.o
    public int g(Object obj) {
        return 0;
    }

    @Override // wo.o
    public void i(int i16, wo.n viewHolder, uo.h danmaku) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        Object obj = danmaku.f374547y;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.bullet.FinderBulletInfo");
        c cVar = (c) obj;
        b bVar = (b) viewHolder;
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119019f4).getValue()).p()).intValue();
        Context context = this.f218155a;
        int color = iIntValue == 1 ? context.getResources().getColor(R.color.f36073tv) : context.getResources().getColor(R.color.f36075ty);
        StrokeTextView strokeTextView = bVar.f218139f;
        strokeTextView.setStrokeColor(color);
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) a20.f119034g4).getValue()).p()).intValue();
        if (iIntValue2 <= 0) {
            iIntValue2 = 17;
        }
        strokeTextView.setTextSize(0, s65.x.a(context, iIntValue2));
        m2.j("TextDanmakuRender", "onBindViewHolder: bulletTextSize=" + iIntValue2, null);
        String string = cVar.f218146a.getString(2);
        int integer = cVar.f218146a.getInteger(6);
        ImageView imageView = bVar.f218138e;
        StrokeTextView strokeTextView2 = bVar.f218139f;
        if (integer == 1) {
            imageView.setVisibility(8);
            strokeTextView2.setTextColor(context.getResources().getColor(R.color.f35342m));
        } else if (integer != 2) {
            imageView.setVisibility(8);
            strokeTextView2.setTextColor(-1);
        } else {
            imageView.setVisibility(0);
            imageView.setImageResource(R.drawable.c3x);
            imageView.getLayoutParams().width = context.getResources().getDimensionPixelOffset(R.dimen.f36520d1);
            strokeTextView2.setTextColor(-1);
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        strokeTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        bVar.g(cVar);
    }

    @Override // wo.o
    public wo.n j(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View viewInflate = LayoutInflater.from(this.f218155a).inflate(R.layout.bxe, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        b bVar = new b(viewInflate);
        oj.o0(bVar.f218139f.getPaint(), 0.8f);
        m2.j("TextDanmakuRender", "onCreateViewHolder: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return bVar;
    }
}
