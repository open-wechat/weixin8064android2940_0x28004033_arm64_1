package r62;

import android.content.Context;
import android.content.res.Resources;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.k4;
import od2.b2;
import qb2.fd;
import ud2.e1;
import ud2.i1;
import wq4.ku1;
import wq4.tf1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a */
    public final a f342825a;

    /* renamed from: b */
    public final String f342826b;

    /* renamed from: c */
    public final oh5.g f342827c;

    /* renamed from: d */
    public final oh5.g f342828d;

    /* renamed from: e */
    public final oh5.g f342829e;

    /* renamed from: f */
    public final ForegroundColorSpan f342830f;

    /* renamed from: g */
    public final oh5.g f342831g;

    /* renamed from: h */
    public final int f342832h;

    public h(a commentItemDependency) {
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f342825a = commentItemDependency;
        this.f342826b = "FinderLiveCommentItem";
        this.f342827c = oh5.h.a(e.f342822d);
        this.f342828d = oh5.h.a(d.f342821d);
        this.f342829e = oh5.h.a(f.f342823d);
        this.f342830f = new ForegroundColorSpan(a3.f181960a.getResources().getColor(R.color.ta));
        this.f342831g = oh5.h.a(g.f342824d);
        this.f342832h = k4.f304092a.A1() ? 17 : 14;
    }

    public final String a(String anchorTag, List list, String userTag, String str) {
        kotlin.jvm.internal.o.g(anchorTag, "anchorTag");
        kotlin.jvm.internal.o.g(userTag, "userTag");
        StringBuilder sb6 = new StringBuilder();
        if (anchorTag.length() > 0) {
            sb6.append(anchorTag);
            StringBuilder sb7 = new StringBuilder("anchorTag:");
            sb7.append(anchorTag);
            sb7.append(',');
        }
        int size = list != null ? list.size() : 0;
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append(" ");
        }
        StringBuilder sb8 = new StringBuilder("badgeSpanSize:");
        sb8.append(size);
        sb8.append(',');
        sb6.append(userTag);
        StringBuilder sb9 = new StringBuilder("userTag:");
        sb9.append(userTag);
        sb9.append(',');
        sb6.append(str == null ? "" : str);
        StringBuilder sb10 = new StringBuilder("content:");
        sb10.append(str);
        sb10.append('!');
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        k4.f304092a.M2(this.f342826b, "#createTextMsg result=".concat(string));
        return string;
    }

    public di5.l b(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return null;
    }

    public void c(Context context, b2 holder, fd msg, int i16) {
        LinkedList list;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        StringBuilder sb6 = new StringBuilder("#fillItem name=");
        sb6.append(msg.i());
        sb6.append(" content=");
        sb6.append(msg.j());
        sb6.append(" badge=");
        th1 th1VarP = msg.p();
        if (th1VarP != null && (list = th1VarP.getList(11)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb6.append(String.valueOf(((tf1) it.next()).getInteger(0)));
                sb6.append("|");
            }
        }
        m2.j(this.f342826b, sb6.toString(), null);
        holder.f318002e.setTextSize(this.f342832h);
    }

    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return null;
    }

    public fd e(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return null;
    }

    public final String f() {
        String string = a3.f181960a.getResources().getString(R.string.d5u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final i1 g() {
        int i16 = i1.f372279f;
        e1 e1Var = new e1();
        e1Var.f372224a.f372251m = a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3);
        e1Var.f372224a.f372241c = a3.f181960a.getResources().getColor(R.color.an);
        e1Var.g((int) a3.f181960a.getResources().getDimension(R.dimen.a1));
        e1Var.c((int) a3.f181960a.getResources().getDimension(R.dimen.bn));
        e1Var.f(h());
        return e1Var.a();
    }

    public final String h() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.d5o);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final a i() {
        return this.f342825a;
    }

    public final int j() {
        return this.f342832h;
    }

    public final y45.n k() {
        return (y45.n) ((oh5.n) this.f342831g).getValue();
    }

    public final int l() {
        return ((Number) ((oh5.n) this.f342829e).getValue()).intValue();
    }

    public abstract int m();

    public void n() {
    }

    public void o(Context context, b2 holder, fd msg, int i16, List payloads) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(payloads, "payloads");
    }
}
