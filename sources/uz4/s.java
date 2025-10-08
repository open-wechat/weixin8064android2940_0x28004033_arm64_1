package uz4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import dz0.p7;
import java.util.ArrayList;
import java.util.Map;
import oe2.o1;
import oe2.p1;
import oe2.q3;
import pz4.l0;
import v52.d5;

/* loaded from: classes9.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f377282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f377284g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f377285h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f377286i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f377287m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f377288n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f377289o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f377290p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f377291q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f377292r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f377293s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f377294t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f377295u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f377296v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i f377297w;

    public s(f0 f0Var, String str, nx4.c cVar, i8 i8Var, Map map, int i16, String str2, String str3, String str4, boolean z16, String str5, String str6, long j16, String str7, long j17, boolean z17, int i17, i iVar) {
        this.f377281d = f0Var;
        this.f377282e = str;
        this.f377283f = cVar;
        this.f377284g = i8Var;
        this.f377285h = map;
        this.f377286i = i16;
        this.f377287m = str2;
        this.f377288n = str3;
        this.f377289o = z16;
        this.f377290p = str5;
        this.f377291q = str6;
        this.f377292r = j16;
        this.f377293s = str7;
        this.f377294t = j17;
        this.f377295u = z17;
        this.f377296v = i17;
        this.f377297w = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f377281d;
        rw0.e.b(4, f0Var.f377212e, f0Var.f377213f, this.f377282e);
        boolean zA = l0.f331997a.a();
        nx4.c cVar = this.f377283f;
        Map map = this.f377285h;
        if (zA) {
            ix4.l0.b(cVar, this.f377284g, map, 4);
        }
        f0Var.f377208a = new i1((Context) cVar.g(), 1, false);
        r4 r4Var = f0.f377207g;
        boolean z16 = this.f377286i < 9 ? r4Var.getBoolean(this.f377287m, false) : r4Var.getBoolean(this.f377288n, false);
        View viewInflate = ad.b(view.getContext()).inflate(R.layout.awb, (ViewGroup) null);
        String str = (String) map.get(".msg.appmsg.extinfo.notifymsg.title.nickname");
        TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
        if (textView != null) {
            textView.setText(str);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a6j);
        p1 p1Var = p1.f319052a;
        fj0.d dVarA = p1Var.a();
        d5 d5Var = (d5) n0.c(d5.class);
        String str2 = (String) map.get(".msg.appmsg.extinfo.notifymsg.title.avatar");
        if (str2 == null) {
            str2 = "";
        }
        q3 q3VarAa = ((p7) d5Var).aa(str2, f40.f119622f);
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(q3VarAa, imageView, p1Var.h(o1.f319034p));
        i1 i1Var = f0Var.f377208a;
        if (i1Var != null) {
            i1Var.r(viewInflate, false);
        }
        i1 i1Var2 = f0Var.f377208a;
        kotlin.jvm.internal.o.d(i1Var2);
        boolean z17 = this.f377289o;
        f0 f0Var2 = this.f377281d;
        i1Var2.f198461i = new j(z17, z16, f0Var2, this.f377290p, this.f377291q);
        i1 i1Var3 = f0Var2.f377208a;
        kotlin.jvm.internal.o.d(i1Var3);
        f0 f0Var3 = this.f377281d;
        String str3 = this.f377287m;
        nx4.c cVar2 = this.f377283f;
        i8 i8Var = this.f377284g;
        Map map2 = this.f377285h;
        String str4 = this.f377282e;
        i1Var3.f198469q = new q(f0Var3, str3, cVar2, i8Var, map2, str4, this.f377292r, this.f377293s, this.f377294t, this.f377295u, this.f377296v, this.f377297w, this.f377288n);
        i1 i1Var4 = f0Var3.f377208a;
        if (i1Var4 != null) {
            i1Var4.A = new r(f0Var3, str4, cVar2, i8Var, map2);
        }
        if (i1Var4 != null) {
            i1Var4.u();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/fnderlivenotifytmpl/FinderLiveNotifyTmplV1$filling$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
