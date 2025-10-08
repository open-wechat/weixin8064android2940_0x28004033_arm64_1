package pq;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.u5;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes7.dex */
public final class g implements wj.e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f329746a;

    /* renamed from: b, reason: collision with root package name */
    public final MMWebView f329747b;

    /* renamed from: c, reason: collision with root package name */
    public final ChatFooterPanel f329748c;

    /* renamed from: d, reason: collision with root package name */
    public final u5 f329749d;

    /* renamed from: e, reason: collision with root package name */
    public final k0 f329750e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f329751f;

    public g(Context context, MMWebView mMWebView, ChatFooterPanel emoticonPanel, u5 u5Var, k0 k0Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(emoticonPanel, "emoticonPanel");
        this.f329746a = context;
        this.f329747b = mMWebView;
        this.f329748c = emoticonPanel;
        this.f329749d = u5Var;
        this.f329750e = k0Var;
    }

    public static final float a(g gVar) {
        MMWebView mMWebView;
        Context context = gVar.f329746a;
        if ((context instanceof Activity ? (Activity) context : null) != null && (mMWebView = gVar.f329747b) != null) {
            return mMWebView.getMMDensity();
        }
        return js4.e.f();
    }
}
