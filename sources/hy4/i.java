package hy4;

import android.util.LruCache;
import com.tencent.mm.repairer.config.chatting.RepairerConfigChattingTextFilter;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes7.dex */
public final class i implements l {

    /* renamed from: h */
    public static final oh5.g f265724h;

    /* renamed from: a */
    public final nx4.p f265725a;

    /* renamed from: b */
    public final List f265726b;

    /* renamed from: c */
    public final nx4.c f265727c;

    /* renamed from: d */
    public final oh5.g f265728d;

    /* renamed from: e */
    public final LruCache f265729e;

    /* renamed from: f */
    public final boolean f265730f;

    /* renamed from: g */
    public final Runnable f265731g;

    static {
        new b(null);
        f265724h = oh5.h.a(a.f265706d);
    }

    public i(nx4.c chattingContext, List list) {
        kotlin.jvm.internal.o.g(chattingContext, "chattingContext");
        kotlin.jvm.internal.o.g(list, "list");
        this.f265725a = chattingContext.t();
        this.f265728d = oh5.h.a(h.f265723d);
        this.f265729e = new LruCache(800);
        boolean z16 = qy1.d.g().c(new RepairerConfigChattingTextFilter()) == 1;
        this.f265730f = z16;
        m2.j("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "init isFilterSpecialTextNew:%s", Boolean.valueOf(z16));
        this.f265726b = list;
        this.f265727c = chattingContext;
        this.f265731g = new g(this);
    }

    public void a() {
        m2.j("MicroMsg.ChattingLoader.ChattingDataCallbackV2", "removeOverTimeTask() called", null);
        this.f265727c.p().removeCallbacks(this.f265731g);
    }
}
