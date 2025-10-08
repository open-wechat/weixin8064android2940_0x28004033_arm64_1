package uy0;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import py0.d;
import ty0.c;
import wy0.f;
import xy0.g;
import xy0.j;
import xy0.k;
import xy0.l;
import xy0.n;

/* loaded from: classes14.dex */
public class b {

    /* renamed from: a */
    public final vy0.a f376849a;

    public b(Context context, f fVar) {
        vy0.a aVar = new vy0.a(2);
        this.f376849a = aVar;
        aVar.f387164k = context;
        aVar.f387155b = fVar;
    }

    public void a(g gVar) throws Resources.NotFoundException {
        String string;
        String string2;
        String str;
        int i16;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        int i29;
        vy0.a aVar = this.f376849a;
        gVar.f428309g = aVar;
        Context context = aVar.f387164k;
        gVar.b();
        Context context2 = gVar.f428306d;
        gVar.f428312m = AnimationUtils.loadAnimation(context2, R.anim.cx);
        gVar.f428311i = AnimationUtils.loadAnimation(context2, R.anim.cy);
        LayoutInflater.from(context).inflate(R.layout.byu, gVar.f428307e);
        TextView textView = (TextView) gVar.f428307e.findViewById(R.id.okp);
        RelativeLayout relativeLayout = (RelativeLayout) gVar.f428307e.findViewById(R.id.m99);
        Button button = (Button) gVar.f428307e.findViewById(R.id.azv);
        Button button2 = (Button) gVar.f428307e.findViewById(R.id.azm);
        button.setTag("submit");
        button2.setTag("cancel");
        button.setOnClickListener(gVar);
        button2.setOnClickListener(gVar);
        gVar.f428309g.getClass();
        if (TextUtils.isEmpty(null)) {
            string = context.getResources().getString(R.string.hj0);
        } else {
            gVar.f428309g.getClass();
            string = null;
        }
        button.setText(string);
        gVar.f428309g.getClass();
        if (TextUtils.isEmpty(null)) {
            string2 = context.getResources().getString(R.string.hiu);
        } else {
            gVar.f428309g.getClass();
            string2 = null;
        }
        button2.setText(string2);
        gVar.f428309g.getClass();
        if (TextUtils.isEmpty(null)) {
            str = "";
        } else {
            gVar.f428309g.getClass();
            str = null;
        }
        textView.setText(str);
        gVar.f428309g.getClass();
        button.setTextColor(-15028967);
        gVar.f428309g.getClass();
        button2.setTextColor(-1979711488);
        gVar.f428309g.getClass();
        textView.setTextColor(-16777216);
        gVar.f428309g.getClass();
        relativeLayout.setBackgroundColor(-657931);
        gVar.f428309g.getClass();
        float f16 = 24;
        button.setTextSize(f16);
        gVar.f428309g.getClass();
        button2.setTextSize(f16);
        gVar.f428309g.getClass();
        textView.setTextSize(f16);
        vy0.a aVar2 = gVar.f428309g;
        boolean[] zArr = aVar2.f387160g;
        n nVar = gVar.f428318p;
        if (nVar.f428332a == null) {
            nVar.f428332a = null;
        }
        nVar.f428341j = zArr;
        nVar.f428339h = 17;
        if (aVar2.f387156c != null) {
            nVar.f428355x = new xy0.f(gVar);
        }
        Calendar calendar = aVar2.f387162i;
        String str2 = gVar.f428320r;
        if (calendar == null || aVar2.f387163j == null) {
            if (calendar == null) {
                Calendar calendar2 = aVar2.f387163j;
                if (calendar2 != null && calendar2.get(1) > 2100) {
                    kk.b(str2, "initWheelTime: The endDate should not be later than 2100, set endDate to null", new Object[0]);
                    gVar.f428309g.f387162i = null;
                }
            } else if (calendar.get(1) < 1900) {
                kk.b(str2, "initWheelTime: The startDate can not as early as 1900, set startDate to null", new Object[0]);
                gVar.f428309g.f387162i = null;
            }
        } else if (calendar.getTimeInMillis() > gVar.f428309g.f387163j.getTimeInMillis()) {
            kk.b(str2, "initWheelTime: startDate can't be later than endDate, set startDate to null", new Object[0]);
            gVar.f428309g.f387162i = null;
        }
        vy0.a aVar3 = gVar.f428309g;
        Calendar calendar3 = aVar3.f387162i;
        Calendar calendar4 = aVar3.f387163j;
        if (calendar3 == null && calendar4 != null) {
            int i36 = calendar4.get(1);
            int i37 = calendar4.get(2) + 1;
            int i38 = calendar4.get(5);
            int i39 = nVar.f428342k;
            if (i36 > i39) {
                nVar.f428343l = i36;
                nVar.f428345n = i37;
                nVar.f428347p = i38;
            } else if (i36 == i39) {
                int i46 = nVar.f428344m;
                if (i37 > i46) {
                    nVar.f428343l = i36;
                    nVar.f428345n = i37;
                    nVar.f428347p = i38;
                } else if (i37 == i46 && i38 > nVar.f428346o) {
                    nVar.f428343l = i36;
                    nVar.f428345n = i37;
                    nVar.f428347p = i38;
                }
            }
        } else if (calendar3 != null && calendar4 == null) {
            int i47 = calendar3.get(1);
            int i48 = calendar3.get(2) + 1;
            int i49 = calendar3.get(5);
            int i56 = nVar.f428343l;
            if (i47 < i56) {
                nVar.f428344m = i48;
                nVar.f428346o = i49;
                nVar.f428342k = i47;
            } else if (i47 == i56) {
                int i57 = nVar.f428345n;
                if (i48 < i57) {
                    nVar.f428344m = i48;
                    nVar.f428346o = i49;
                    nVar.f428342k = i47;
                } else if (i48 == i57 && i49 < nVar.f428347p) {
                    nVar.f428344m = i48;
                    nVar.f428346o = i49;
                    nVar.f428342k = i47;
                }
            }
        } else if (calendar3 != null && calendar4 != null) {
            nVar.f428342k = calendar3.get(1);
            nVar.f428343l = calendar4.get(1);
            nVar.f428344m = calendar3.get(2) + 1;
            nVar.f428345n = calendar4.get(2) + 1;
            nVar.f428346o = calendar3.get(5);
            nVar.f428347p = calendar4.get(5);
            nVar.f428348q = calendar3.get(11);
            nVar.f428349r = calendar3.get(12);
            nVar.f428350s = calendar4.get(11);
            nVar.f428351t = calendar4.get(12);
        }
        if (!gVar.f428321s) {
            vy0.a aVar4 = gVar.f428309g;
            Calendar calendar5 = aVar4.f387162i;
            if (calendar5 != null && aVar4.f387163j != null) {
                Calendar calendar6 = aVar4.f387161h;
                if (calendar6 == null || calendar6.getTimeInMillis() < gVar.f428309g.f387162i.getTimeInMillis()) {
                    vy0.a aVar5 = gVar.f428309g;
                    aVar5.f387161h = aVar5.f387162i;
                } else if (gVar.f428309g.f387161h.getTimeInMillis() > gVar.f428309g.f387163j.getTimeInMillis()) {
                    vy0.a aVar6 = gVar.f428309g;
                    aVar6.f387161h = aVar6.f387163j;
                }
            } else if (calendar5 != null) {
                aVar4.f387161h = calendar5;
            } else {
                Calendar calendar7 = aVar4.f387163j;
                if (calendar7 != null) {
                    aVar4.f387161h = calendar7;
                }
            }
        }
        Calendar calendar8 = gVar.f428309g.f387161h;
        if (calendar8 == null) {
            Calendar calendar9 = Calendar.getInstance();
            calendar9.setTimeInMillis(System.currentTimeMillis());
            i16 = calendar9.get(1);
            i17 = calendar9.get(2);
            i18 = calendar9.get(5);
            i19 = calendar9.get(11);
            i26 = calendar9.get(12);
            i27 = calendar9.get(13);
        } else {
            i16 = calendar8.get(1);
            i17 = gVar.f428309g.f387161h.get(2);
            i18 = gVar.f428309g.f387161h.get(5);
            i19 = gVar.f428309g.f387161h.get(11);
            i26 = gVar.f428309g.f387161h.get(12);
            i27 = gVar.f428309g.f387161h.get(13);
        }
        nVar.f428352u = i16;
        nVar.f428333b = (WheelView) nVar.f428332a.findViewById(R.id.pta);
        nVar.f428334c = (WheelView) nVar.f428332a.findViewById(R.id.jqd);
        nVar.f428335d = (WheelView) nVar.f428332a.findViewById(R.id.cqu);
        int i58 = nVar.f428342k;
        int i59 = nVar.f428343l;
        Context context3 = nVar.A;
        py0.f fVar = new py0.f(i58, i59, context3);
        nVar.f428340i = fVar;
        nVar.f428333b.setAdapter(fVar);
        nVar.f428333b.setCurrentItem(i16 - nVar.f428342k);
        nVar.f428333b.setGravity(nVar.f428339h);
        int i66 = nVar.f428342k;
        int i67 = nVar.f428343l;
        if (i66 == i67) {
            nVar.f428334c.setAdapter(new d(nVar.f428344m, nVar.f428345n, new py0.b(context3)));
            nVar.f428334c.setCurrentItem((i17 + 1) - nVar.f428344m);
        } else if (i16 == i66) {
            nVar.f428334c.setAdapter(new d(nVar.f428344m, 12, new py0.b(context3)));
            nVar.f428334c.setCurrentItem((i17 + 1) - nVar.f428344m);
        } else if (i16 == i67) {
            nVar.f428334c.setAdapter(new d(1, nVar.f428345n, new py0.b(context3)));
            nVar.f428334c.setCurrentItem(i17);
        } else if (nVar.f428354w && i16 - 1 == i66) {
            nVar.f428334c.setAdapter(new d(nVar.f428344m, 12, new py0.b(context3)));
            nVar.f428334c.setCurrentItem((i17 + 1) - nVar.f428344m);
        } else {
            nVar.f428334c.setAdapter(new d(1, 12, new py0.b(context3)));
            nVar.f428334c.setCurrentItem(i17);
        }
        nVar.f428334c.setGravity(nVar.f428339h);
        int i68 = nVar.f428354w ? i16 - 1 : i16;
        int i69 = nVar.f428342k;
        int i76 = nVar.f428343l;
        List list = nVar.f428357z;
        List list2 = nVar.f428356y;
        if (i69 == i76 && nVar.f428344m == nVar.f428345n) {
            int i77 = i17 + 1;
            if (list2.contains(String.valueOf(i77))) {
                if (nVar.f428347p > 31) {
                    nVar.f428347p = 31;
                }
                nVar.f428335d.setAdapter(new d(nVar.f428346o, nVar.f428347p));
            } else if (list.contains(String.valueOf(i77))) {
                if (nVar.f428347p > 30) {
                    nVar.f428347p = 30;
                }
                nVar.f428335d.setAdapter(new d(nVar.f428346o, nVar.f428347p));
            } else if ((i68 % 4 != 0 || i68 % 100 == 0) && i68 % 400 != 0) {
                if (nVar.f428347p > 28) {
                    nVar.f428347p = 28;
                }
                nVar.f428335d.setAdapter(new d(nVar.f428346o, nVar.f428347p));
            } else {
                if (nVar.f428347p > 29) {
                    nVar.f428347p = 29;
                }
                nVar.f428335d.setAdapter(new d(nVar.f428346o, nVar.f428347p));
            }
            nVar.f428335d.setCurrentItem(i18 - nVar.f428346o);
        } else if (i68 == i69 && (i29 = i17 + 1) == nVar.f428344m) {
            if (list2.contains(String.valueOf(i29))) {
                nVar.f428335d.setAdapter(new d(nVar.f428346o, 31));
            } else if (list.contains(String.valueOf(i29))) {
                nVar.f428335d.setAdapter(new d(nVar.f428346o, 30));
            } else if ((i68 % 4 != 0 || i68 % 100 == 0) && i68 % 400 != 0) {
                nVar.f428335d.setAdapter(new d(nVar.f428346o, 28));
            } else {
                nVar.f428335d.setAdapter(new d(nVar.f428346o, 29));
            }
            nVar.f428335d.setCurrentItem(i18 - nVar.f428346o);
        } else if (i68 == i76 && (i28 = i17 + 1) == nVar.f428345n) {
            if (list2.contains(String.valueOf(i28))) {
                if (nVar.f428347p > 31) {
                    nVar.f428347p = 31;
                }
                nVar.f428335d.setAdapter(new d(1, nVar.f428347p));
            } else if (list.contains(String.valueOf(i28))) {
                if (nVar.f428347p > 30) {
                    nVar.f428347p = 30;
                }
                nVar.f428335d.setAdapter(new d(1, nVar.f428347p));
            } else if ((i68 % 4 != 0 || i68 % 100 == 0) && i68 % 400 != 0) {
                if (nVar.f428347p > 28) {
                    nVar.f428347p = 28;
                }
                nVar.f428335d.setAdapter(new d(1, nVar.f428347p));
            } else {
                if (nVar.f428347p > 29) {
                    nVar.f428347p = 29;
                }
                nVar.f428335d.setAdapter(new d(1, nVar.f428347p));
            }
            nVar.f428335d.setCurrentItem(i18 - 1);
        } else {
            int i78 = i17 + 1;
            if (list2.contains(String.valueOf(i78))) {
                nVar.f428335d.setAdapter(new d(1, 31));
            } else if (list.contains(String.valueOf(i78))) {
                nVar.f428335d.setAdapter(new d(1, 30));
            } else if ((i68 % 4 != 0 || i68 % 100 == 0) && i68 % 400 != 0) {
                nVar.f428335d.setAdapter(new d(1, 28));
            } else {
                nVar.f428335d.setAdapter(new d(1, 29));
            }
            nVar.f428335d.setCurrentItem(i18 - 1);
        }
        nVar.f428335d.setGravity(nVar.f428339h);
        WheelView wheelView = (WheelView) nVar.f428332a.findViewById(R.id.h1w);
        nVar.f428336e = wheelView;
        wheelView.setAdapter(new d(nVar.f428348q, nVar.f428350s));
        nVar.f428336e.setCurrentItem(i19 - nVar.f428348q);
        nVar.f428336e.setGravity(nVar.f428339h);
        WheelView wheelView2 = (WheelView) nVar.f428332a.findViewById(R.id.jk7);
        nVar.f428337f = wheelView2;
        int i79 = nVar.f428348q;
        if (i19 == i79 && i79 == nVar.f428350s) {
            wheelView2.setAdapter(new d(nVar.f428349r, nVar.f428351t));
            if (i26 < nVar.f428349r) {
                nVar.f428337f.setCurrentItem(0);
            } else {
                int i86 = nVar.f428351t;
                if (i26 > i86) {
                    nVar.f428337f.setCurrentItem(i86);
                } else {
                    nVar.f428337f.setCurrentItem(i26);
                }
            }
        } else if (i19 == i79) {
            wheelView2.setAdapter(new d(nVar.f428349r, 59));
            int i87 = nVar.f428349r;
            if (i26 < i87) {
                nVar.f428337f.setCurrentItem(0);
            } else {
                nVar.f428337f.setCurrentItem(i26 - i87);
            }
        } else if (i19 == nVar.f428350s) {
            wheelView2.setAdapter(new d(0, nVar.f428351t));
            int i88 = nVar.f428351t;
            if (i26 >= i88) {
                nVar.f428337f.setCurrentItem(i88);
            } else {
                nVar.f428337f.setCurrentItem(i26);
            }
        } else {
            wheelView2.setAdapter(new d(0, 59));
            nVar.f428337f.setCurrentItem(i26);
        }
        nVar.f428337f.setGravity(nVar.f428339h);
        WheelView wheelView3 = (WheelView) nVar.f428332a.findViewById(R.id.mfv);
        nVar.f428338g = wheelView3;
        wheelView3.setAdapter(new d(0, 59));
        nVar.f428338g.setCurrentItem(i27);
        nVar.f428338g.setGravity(nVar.f428339h);
        nVar.f428336e.setOnItemSelectedListener(new l(nVar));
        nVar.f428333b.setOnItemSelectedListener(new k(nVar));
        nVar.f428334c.setOnItemSelectedListener(new j(nVar));
        nVar.b(nVar.f428335d);
        nVar.b(nVar.f428336e);
        nVar.b(nVar.f428337f);
        nVar.b(nVar.f428338g);
        if (nVar.f428341j.length != 6) {
            throw new IllegalArgumentException("type[] length is not 6");
        }
        Iterator it = ((ArrayList) nVar.e()).iterator();
        while (it.hasNext()) {
            ((WheelView) it.next()).setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        }
        if (nVar.f428354w && i16 == 2) {
            nVar.f428334c.e(0);
            nVar.f428335d.e(0);
            nVar.f428334c.invalidate();
            nVar.f428335d.invalidate();
        }
        if (gVar.f428319q.getResources().getConfiguration().locale.getLanguage().endsWith("zh")) {
            gVar.f428309g.getClass();
            gVar.f428309g.getClass();
            gVar.f428309g.getClass();
            gVar.f428309g.getClass();
            gVar.f428309g.getClass();
            gVar.f428309g.getClass();
            nVar.f428333b.setLabel(nVar.f428332a.getContext().getString(R.string.hj1));
            nVar.f428334c.setLabel(nVar.f428332a.getContext().getString(R.string.hiy));
            nVar.f428335d.setLabel(nVar.f428332a.getContext().getString(R.string.hiv));
            nVar.f428336e.setLabel(nVar.f428332a.getContext().getString(R.string.hiw));
            nVar.f428337f.setLabel(nVar.f428332a.getContext().getString(R.string.hix));
            nVar.f428338g.setLabel(nVar.f428332a.getContext().getString(R.string.hiz));
        }
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        ViewGroup viewGroup = gVar.f428308f;
        if (viewGroup != null) {
            viewGroup.findViewById(R.id.knb).setOnTouchListener(gVar.f428314o);
        }
        nVar.f(gVar.f428309g.f387165l);
        vy0.a aVar7 = gVar.f428309g;
        c cVar = aVar7.f387167n;
        boolean z16 = aVar7.f387159f;
        nVar.f428333b.setCyclic(z16);
        nVar.f428334c.setCyclic(z16);
        nVar.f428335d.setCyclic(z16);
        nVar.f428336e.setCyclic(z16);
        nVar.f428337f.setCyclic(z16);
        nVar.f428338g.setCyclic(z16);
        gVar.f428309g.getClass();
        gVar.f428309g.getClass();
        nVar.f428335d.f68208p = false;
        nVar.f428334c.f68208p = false;
        nVar.f428333b.f68208p = false;
        nVar.f428336e.f68208p = false;
        nVar.f428337f.f68208p = false;
        nVar.f428338g.f68208p = false;
        int i89 = gVar.f428309g.f387168o;
    }

    public b b(Calendar calendar, Calendar calendar2) {
        vy0.a aVar = this.f376849a;
        aVar.f387162i = calendar;
        aVar.f387163j = calendar2;
        return this;
    }
}
