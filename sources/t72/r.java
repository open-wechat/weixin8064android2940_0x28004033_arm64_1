package t72;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.StrokeTextView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import qb2.fd;
import s65.x;

/* loaded from: classes2.dex */
public final class r extends wo.o {

    /* renamed from: a */
    public final Context f362027a;

    /* renamed from: b */
    public di5.l f362028b;

    public r(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f362027a = context;
    }

    @Override // wo.o
    public int g(Object obj) {
        return 4;
    }

    @Override // wo.o
    public void i(int i16, wo.n viewHolder, uo.h danmaku) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        Object obj = danmaku.f374547y;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.model.IFinderLiveMsg");
        fd fdVar = (fd) obj;
        a aVar = (a) viewHolder;
        a20 a20Var = a20.f118939a;
        int color = ((Number) ((o32.g) ((oh5.n) a20.f119019f4).getValue()).p()).intValue() == 1 ? Color.parseColor("#4d000000") : Color.parseColor("#99000000");
        StrokeTextView strokeTextView = aVar.f361993e;
        strokeTextView.setStrokeColor(color);
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119034g4).getValue()).p()).intValue();
        if (iIntValue <= 0) {
            iIntValue = 17;
        }
        Context context = this.f362027a;
        strokeTextView.setTextSize(0, x.a(context, iIntValue));
        m2.j("LiveFeedTextDanmakuRender", "onBindViewHolder: bulletTextSize=" + iIntValue, null);
        String strJ = fdVar.j();
        strokeTextView.setTextColor(-1);
        ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
        aVar.f361993e.setText(a0.i(context, strJ));
        aVar.g(fdVar);
        di5.l lVar = this.f362028b;
        if (lVar != null) {
            lVar.invoke(fdVar);
        }
    }

    @Override // wo.o
    public wo.n j(int i16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View viewInflate = LayoutInflater.from(this.f362027a).inflate(R.layout.e4c, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        a aVar = new a(viewInflate);
        oj.o0(aVar.f361993e.getPaint(), 0.8f);
        m2.j("LiveFeedTextDanmakuRender", "onCreateViewHolder: cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        return aVar;
    }
}
