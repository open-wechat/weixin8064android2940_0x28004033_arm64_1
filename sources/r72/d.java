package r72;

import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import c75.q0;
import c75.r0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import r62.i;

/* loaded from: classes3.dex */
public final class d extends q0 {

    /* renamed from: h, reason: collision with root package name */
    public final i f342947h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f342948i;

    /* renamed from: m, reason: collision with root package name */
    public final l f342949m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f342950n;

    /* renamed from: o, reason: collision with root package name */
    public final ForegroundColorSpan f342951o;

    /* renamed from: p, reason: collision with root package name */
    public final g f342952p;

    public d(i config, di5.a onItemClick, l onItemBind) {
        o.g(config, "config");
        o.g(onItemClick, "onItemClick");
        o.g(onItemBind, "onItemBind");
        this.f342947h = config;
        this.f342948i = onItemClick;
        this.f342949m = onItemBind;
        this.f342950n = new LinkedList();
        this.f342951o = new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.f36052ta));
        this.f342952p = h.a(c.f342946d);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f342950n.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    @Override // c75.q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(c75.r0 r18, int r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r72.d.v(c75.r0, int):void");
    }

    @Override // c75.q0
    public void w(r0 r0Var, int i16, List payloads) {
        a holder = (a) r0Var;
        o.g(holder, "holder");
        o.g(payloads, "payloads");
    }

    @Override // c75.q0
    public r0 x(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.e4a, null);
        o.d(viewInflate);
        return new a(viewInflate);
    }
}
