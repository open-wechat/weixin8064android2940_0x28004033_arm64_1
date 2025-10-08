package o62;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a */
    public final xb f316811a;

    /* renamed from: b */
    public final String f316812b;

    /* renamed from: c */
    public final oh5.g f316813c;

    /* renamed from: d */
    public final oh5.g f316814d;

    public c0(xb plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f316811a = plugin;
        this.f316812b = "BoxCommentViewCallback";
        oh5.g gVarA = oh5.h.a(new a0(this));
        this.f316813c = gVarA;
        this.f316814d = oh5.h.a(new b0(this));
        Object value = ((oh5.n) gVarA).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ViewGroup) value).setOnClickListener(new z(this));
    }

    public final c1 a(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return this.f316811a.S0().a(bu5);
    }

    public final void b(long j16) throws Resources.NotFoundException {
        String string;
        oh5.g gVar = this.f316813c;
        if (j16 <= 0) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ViewGroup) value).setVisibility(8);
            return;
        }
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((ViewGroup) value2).setVisibility(0);
        int i16 = ((zd2.e0) a(zd2.e0.class)).f443739r;
        oh5.g gVar2 = this.f316814d;
        xb xbVar = this.f316811a;
        if (i16 > 0) {
            Object value3 = ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            String string2 = xbVar.f3734d.getContext().getResources().getString(R.string.d_j);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            ((TextView) value3).setText(str);
            return;
        }
        if (j16 <= 99) {
            string = String.valueOf(j16);
        } else {
            string = xbVar.f3734d.getContext().getResources().getString(R.string.dyj);
            kotlin.jvm.internal.o.d(string);
        }
        Object value4 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        String string3 = xbVar.f3734d.getContext().getResources().getString(R.string.dzs);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String str2 = String.format(string3, Arrays.copyOf(new Object[]{string}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        ((TextView) value4).setText(str2);
    }
}
