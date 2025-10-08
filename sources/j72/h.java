package j72;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.p7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.h2;
import oe2.p3;
import org.json.JSONException;
import pp2.f5;
import v52.d5;
import wq4.b34;
import wq4.jb4;
import wq4.jo1;
import wq4.nb4;
import wq4.ob4;
import wq4.qb4;
import wq4.tx1;
import wq4.ws1;
import wq4.yj1;
import wq4.za4;
import wq4.zs1;
import y62.ok;
import zd2.r4;

/* loaded from: classes3.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ws1 f278206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f278207f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ok f278208g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f278209h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ws1 ws1Var, q qVar, ok okVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f278206e = ws1Var;
        this.f278207f = qVar;
        this.f278208g = okVar;
        this.f278209h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f278206e, this.f278207f, this.f278208g, this.f278209h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        qb4 qb4Var;
        String str;
        nb4 nb4Var;
        Object next;
        Object next2;
        String str2;
        za4 za4Var;
        String str3;
        za4 za4Var2;
        za4 za4Var3;
        String str4;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278205d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ws1 ws1Var = this.f278206e;
            jb4 jb4Var = ws1Var.f413673f;
            boolean z16 = false;
            if (jb4Var != null && jb4Var.f402246g == 1) {
                r4 r4Var = (r4) this.f278207f.f278306e.business(r4.class);
                String str5 = this.f278206e.f413671d;
                if (str5 == null) {
                    str5 = "";
                }
                Object objB3 = r4Var.B3(str5);
                zs1 zs1Var = objB3 instanceof zs1 ? (zs1) objB3 : null;
                if (zs1Var != null && zs1Var.f416357d == 2) {
                    z16 = true;
                }
                if (z16) {
                    TextView textView = this.f278207f.f278313o;
                    if (textView != null) {
                        b34 b34Var = zs1Var.f416358e;
                        if (b34Var == null || (str4 = b34Var.f395276h) == null) {
                            str4 = "";
                        }
                        textView.setText(str4);
                    }
                    q qVar = this.f278207f;
                    g gVar = g.f278191h;
                    String string = a3.f181960a.getResources().getString(R.string.dwe);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    qVar.e(gVar, string, R.color.aew, 17.0f, 0, true, true);
                    String str6 = this.f278207f.f278307f;
                    StringBuilder sb6 = new StringBuilder("lotteryInfo coupon_info:");
                    ob4 ob4Var = this.f278206e.f413676i;
                    Object obj2 = ob4Var != null ? ob4Var.f406426n : null;
                    if (obj2 == null) {
                        obj2 = "";
                    }
                    sb6.append(ah0.b0.g(obj2));
                    sb6.append(";cache coupon_info:");
                    sb6.append(ah0.b0.g(zs1Var));
                    m2.j(str6, sb6.toString(), null);
                } else {
                    TextView textView2 = this.f278207f.f278313o;
                    if (textView2 != null) {
                        ob4 ob4Var2 = this.f278206e.f413676i;
                        if (ob4Var2 == null || (za4Var2 = ob4Var2.f406426n) == null || (str3 = za4Var2.f415894g) == null) {
                            str3 = "";
                        }
                        textView2.setText(str3);
                    }
                    q qVar2 = this.f278207f;
                    g gVar2 = g.f278190g;
                    ob4 ob4Var3 = this.f278206e.f413676i;
                    if (ob4Var3 == null || (za4Var = ob4Var3.f406426n) == null || (str2 = za4Var.f415893f) == null) {
                        str2 = "";
                    }
                    qVar2.e(gVar2, str2, R.color.UN_BW_100_Alpha_0_8, 17.0f, R.drawable.f38529a50, false, true);
                }
                if (this.f278208g == ok.f431423e) {
                    q qVar3 = this.f278207f;
                    ws1 ws1Var2 = this.f278206e;
                    this.f278205d = 1;
                    if (q.a(qVar3, ws1Var2, this) == aVar) {
                        return aVar;
                    }
                } else if (zs1Var == null) {
                    r4 r4Var2 = (r4) this.f278207f.f278306e.business(r4.class);
                    String str7 = this.f278206e.f413671d;
                    if (str7 == null) {
                        str7 = "";
                    }
                    zs1 zs1Var2 = new zs1();
                    ws1 ws1Var3 = this.f278206e;
                    zs1Var2.f416357d = 1;
                    ob4 ob4Var4 = ws1Var3.f413676i;
                    if (ob4Var4 != null && (za4Var3 = ob4Var4.f406426n) != null) {
                        b34 b34Var2 = new b34();
                        b34Var2.f395272d = za4Var3.f415891d;
                        b34Var2.f395273e = za4Var3.f415892e;
                        b34Var2.f395274f = za4Var3.f415893f;
                        b34Var2.f395275g = za4Var3.f415895h;
                        b34Var2.f395276h = za4Var3.f415894g;
                        zs1Var2.f416358e = b34Var2;
                    }
                    r4Var2.K3(str7, zs1Var2);
                }
            } else if (this.f278209h) {
                ob4 ob4Var5 = ws1Var.f413676i;
                if (ob4Var5 == null || (nb4Var = ob4Var5.f406428p) == null) {
                    nb4Var = null;
                } else {
                    q qVar4 = this.f278207f;
                    ImageView imageView = qVar4.A;
                    if (imageView != null) {
                        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((oe2.r4) d05.u.f207372a.e(f5.class).c(oe2.r4.class))).H).getValue());
                        d5 d5Var = (d5) bv4.n0.c(d5.class);
                        jo1 jo1Var = nb4Var.f405560f;
                        m1Var.a(((p7) d5Var).aa(jo1Var != null ? jo1Var.getString(2) : null, f40.f119622f)).c(imageView);
                    }
                    ImageView imageView2 = qVar4.B;
                    if (imageView2 != null) {
                        oe2.m1 m1Var2 = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((oe2.r4) d05.u.f207372a.e(f5.class).c(oe2.r4.class))).H).getValue());
                        d5 d5Var2 = (d5) bv4.n0.c(d5.class);
                        jo1 jo1Var2 = nb4Var.f405560f;
                        m1Var2.a(((p7) d5Var2).aa(jo1Var2 != null ? jo1Var2.getString(2) : null, f40.f119622f)).c(imageView2);
                    }
                    if (nb4Var.f405559e == 0) {
                        h62.t tVar = (h62.t) qVar4.f278306e.business(h62.t.class);
                        tVar.getClass();
                        synchronized (tVar) {
                            Iterator it = ((ArrayList) tVar.f259311s).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (kotlin.jvm.internal.o.b(((yj1) next).f415273d, nb4Var.f405558d)) {
                                    break;
                                }
                            }
                            if (next == null) {
                                z = false;
                            }
                            if (z) {
                                m2.j(tVar.f259301f, "tryAddLocalFreeGift failed gift " + nb4Var.f405558d + " is already cached", null);
                            } else {
                                yj1 yj1Var = new yj1();
                                yj1Var.f415273d = nb4Var.f405558d;
                                jo1 jo1Var3 = nb4Var.f405560f;
                                yj1Var.f415274e = jo1Var3 != null ? jo1Var3.getString(0) : null;
                                ((ArrayList) tVar.f259312t).add(yj1Var);
                                ((ArrayList) tVar.f259311s).add(0, yj1Var);
                                m2.j(tVar.f259301f, "add local free gift " + h62.u.a(yj1Var), null);
                                String str8 = tVar.f259301f;
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append("after addLocal free gift: ");
                                List list = tVar.f259311s;
                                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                                Iterator it5 = ((ArrayList) list).iterator();
                                while (it5.hasNext()) {
                                    arrayList.add(h62.u.a((yj1) it5.next()));
                                }
                                sb7.append(arrayList);
                                m2.j(str8, sb7.toString(), null);
                                kotlinx.coroutines.l.d(h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new h62.s(nb4Var, tVar, null), 2, null);
                            }
                        }
                        Iterator it6 = ((h62.t) qVar4.f278306e.business(h62.t.class)).C3().iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it6.next();
                            if (kotlin.jvm.internal.o.b(((yj1) next2).f415273d, nb4Var.f405558d)) {
                                break;
                            }
                        }
                        if (next2 != null) {
                            g gVar3 = g.f278192i;
                            String string2 = a3.f181960a.getResources().getString(R.string.m3k);
                            kotlin.jvm.internal.o.f(string2, "getString(...)");
                            qVar4.e(gVar3, string2, R.color.UN_BW_100_Alpha_0_8, 17.0f, R.drawable.a09, false, true);
                        } else {
                            g gVar4 = g.f278193m;
                            String string3 = a3.f181960a.getResources().getString(R.string.m3l);
                            kotlin.jvm.internal.o.f(string3, "getString(...)");
                            qVar4.e(gVar4, string3, R.color.f35913af2, 17.0f, 0, false, false);
                        }
                    } else {
                        g gVar5 = g.f278193m;
                        String string4 = a3.f181960a.getResources().getString(R.string.m3l);
                        kotlin.jvm.internal.o.f(string4, "getString(...)");
                        qVar4.e(gVar5, string4, R.color.f35913af2, 17.0f, 0, false, false);
                    }
                }
                if (nb4Var == null) {
                    m2.e(this.f278207f.f278307f, "prize type is free gift but gift info is null!!", null);
                }
            } else {
                if (jb4Var != null && jb4Var.f402246g == 3) {
                    TextView textView3 = this.f278207f.f278315q;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                    WeImageView weImageView = this.f278207f.f278316r;
                    if (weImageView != null) {
                        weImageView.setVisibility(8);
                    }
                    jb4 jb4Var2 = this.f278206e.f413673f;
                    if (jb4Var2 != null && (qb4Var = jb4Var2.f402249m) != null && (str = qb4Var.f408173d) != null) {
                        q qVar5 = this.f278207f;
                        TextView textView4 = qVar5.C;
                        if (textView4 != null) {
                            textView4.setVisibility(0);
                        }
                        TextView textView5 = qVar5.C;
                        if (textView5 != null) {
                            textView5.setText(str);
                        }
                    }
                } else {
                    if (jb4Var != null && jb4Var.f402246g == 4) {
                        q.b(this.f278207f, ws1Var.f413678n);
                    } else {
                        TextView textView6 = this.f278207f.f278313o;
                        if (textView6 != null) {
                            textView6.setText("");
                        }
                        r4 r4Var3 = (r4) this.f278207f.f278306e.business(r4.class);
                        String str9 = this.f278206e.f413671d;
                        if (str9 == null) {
                            str9 = "";
                        }
                        Object objB32 = r4Var3.B3(str9);
                        tx1 tx1Var = objB32 instanceof tx1 ? (tx1) objB32 : null;
                        if (tx1Var != null && tx1Var.getBoolean(0)) {
                            q qVar6 = this.f278207f;
                            g gVar6 = g.f278189f;
                            String string5 = a3.f181960a.getResources().getString(R.string.dwd);
                            kotlin.jvm.internal.o.f(string5, "getString(...)");
                            qVar6.e(gVar6, string5, R.color.aew, 17.0f, 0, false, false);
                        } else {
                            q qVar7 = this.f278207f;
                            g gVar7 = g.f278188e;
                            String string6 = a3.f181960a.getResources().getString(R.string.dwc);
                            kotlin.jvm.internal.o.f(string6, "getString(...)");
                            qVar7.e(gVar7, string6, R.color.UN_BW_100_Alpha_0_8, 17.0f, R.drawable.f38529a50, false, true);
                        }
                        if (this.f278208g == ok.f431423e) {
                            if (!(tx1Var != null && tx1Var.getBoolean(0))) {
                                q qVar8 = this.f278207f;
                                ws1 ws1Var4 = this.f278206e;
                                this.f278205d = 2;
                                if (q.c(qVar8, ws1Var4, this) == aVar) {
                                    return aVar;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
