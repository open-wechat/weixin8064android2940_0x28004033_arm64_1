package xy0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.tav.coremedia.TimeUtil;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes14.dex */
public class n {
    public static final DateFormat C = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.ENGLISH);
    public final Context A;
    public final boolean B;

    /* renamed from: a */
    public View f428332a;

    /* renamed from: b */
    public WheelView f428333b;

    /* renamed from: c */
    public WheelView f428334c;

    /* renamed from: d */
    public WheelView f428335d;

    /* renamed from: e */
    public WheelView f428336e;

    /* renamed from: f */
    public WheelView f428337f;

    /* renamed from: g */
    public WheelView f428338g;

    /* renamed from: h */
    public int f428339h;

    /* renamed from: i */
    public py0.f f428340i;

    /* renamed from: j */
    public boolean[] f428341j;

    /* renamed from: k */
    public int f428342k;

    /* renamed from: l */
    public int f428343l;

    /* renamed from: m */
    public int f428344m;

    /* renamed from: n */
    public int f428345n;

    /* renamed from: o */
    public int f428346o;

    /* renamed from: p */
    public int f428347p;

    /* renamed from: q */
    public int f428348q;

    /* renamed from: r */
    public int f428349r;

    /* renamed from: s */
    public int f428350s;

    /* renamed from: t */
    public int f428351t;

    /* renamed from: u */
    public int f428352u;

    /* renamed from: v */
    public int f428353v;

    /* renamed from: w */
    public boolean f428354w;

    /* renamed from: x */
    public wy0.a f428355x;

    /* renamed from: y */
    public final List f428356y;

    /* renamed from: z */
    public final List f428357z;

    public n(Context context) {
        this.f428342k = 1900;
        this.f428343l = 2100;
        this.f428344m = 1;
        this.f428345n = 12;
        this.f428346o = 1;
        this.f428347p = 31;
        this.f428348q = 0;
        this.f428349r = 0;
        this.f428350s = 23;
        this.f428351t = 59;
        this.f428354w = false;
        this.f428356y = Arrays.asList("1", "3", "5", "7", "8", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "12");
        this.f428357z = Arrays.asList("4", "6", "9", "11");
        this.B = true;
        this.A = context;
    }

    public static void a(n nVar, int i16, int i17, int i18, int i19, List list, List list2) {
        int iC = nVar.c(nVar.f428335d);
        int currentItem = nVar.f428335d.getCurrentItem();
        if (list.contains(String.valueOf(i17))) {
            if (i19 > 31) {
                i19 = 31;
            }
            nVar.f428335d.setAdapter(new py0.d(i18, i19));
        } else if (list2.contains(String.valueOf(i17))) {
            if (i19 > 30) {
                i19 = 30;
            }
            nVar.f428335d.setAdapter(new py0.d(i18, i19));
        } else if ((i16 % 4 != 0 || i16 % 100 == 0) && i16 % 400 != 0) {
            if (i19 > 28) {
                i19 = 28;
            }
            nVar.f428335d.setAdapter(new py0.d(i18, i19));
        } else {
            if (i19 > 29) {
                i19 = 29;
            }
            nVar.f428335d.setAdapter(new py0.d(i18, i19));
        }
        if (currentItem > nVar.f428335d.getAdapter().getItemsCount() - 1) {
            nVar.f428335d.setCurrentItem(nVar.f428335d.getAdapter().getItemsCount() - 1);
        }
        if (nVar.c(nVar.f428335d) != iC) {
            int iC2 = ((py0.d) nVar.f428335d.getAdapter()).c();
            int iD = ((py0.d) nVar.f428335d.getAdapter()).d();
            if (iC <= iD) {
                nVar.f428335d.setCurrentItem(0);
            } else if (iC >= iC2) {
                nVar.f428335d.setCurrentItem(r3.getAdapter().getItemsCount() - 1);
            } else {
                nVar.f428335d.setCurrentItem(iC - iD);
            }
        }
    }

    public final void b(WheelView wheelView) {
        if (this.f428355x != null) {
            wheelView.setOnItemSelectedListener(new m(this));
        }
    }

    public int c(WheelView wheelView) {
        Object item;
        if (!(wheelView.getAdapter() instanceof py0.d) || (item = wheelView.getAdapter().getItem(wheelView.getCurrentItem())) == null) {
            return 0;
        }
        return ((Integer) item).intValue();
    }

    public String d() {
        return String.valueOf(c(this.f428333b) + "-" + c(this.f428334c) + "-" + c(this.f428335d) + " " + c(this.f428336e) + ":" + c(this.f428337f) + ":" + c(this.f428338g));
    }

    public List e() {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < 6; i16++) {
            if (i16 == 0) {
                this.f428333b.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428333b);
                }
            } else if (i16 == 1) {
                this.f428334c.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428334c);
                }
            } else if (i16 == 2) {
                this.f428335d.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428335d);
                }
            } else if (i16 == 3) {
                this.f428336e.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428336e);
                }
            } else if (i16 == 4) {
                this.f428337f.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428337f);
                }
            } else if (i16 == 5) {
                this.f428338g.setVisibility(this.f428341j[i16] ? 0 : 8);
                if (this.f428341j[i16]) {
                    arrayList.add(this.f428338g);
                }
            }
        }
        return arrayList;
    }

    public void f(int i16) {
        this.f428353v = i16;
        this.f428335d.setDividerColor(i16);
        this.f428334c.setDividerColor(this.f428353v);
        this.f428333b.setDividerColor(this.f428353v);
        this.f428336e.setDividerColor(this.f428353v);
        this.f428337f.setDividerColor(this.f428353v);
        this.f428338g.setDividerColor(this.f428353v);
    }

    public void g(boolean z16, int i16) {
        if (i16 <= 0) {
            i16 = R.string.hih;
        }
        this.f428354w = z16;
        py0.f fVar = this.f428340i;
        fVar.f331812g = z16;
        fVar.f331813h = i16;
        WheelView wheelView = this.f428333b;
        wheelView.B = z16;
        wheelView.C = i16;
        this.f428334c.setLongTermMonthDay(z16);
        this.f428335d.setLongTermMonthDay(z16);
    }

    public n(Context context, boolean z16) {
        this.f428342k = 1900;
        this.f428343l = 2100;
        this.f428344m = 1;
        this.f428345n = 12;
        this.f428346o = 1;
        this.f428347p = 31;
        this.f428348q = 0;
        this.f428349r = 0;
        this.f428350s = 23;
        this.f428351t = 59;
        this.f428354w = false;
        this.f428356y = Arrays.asList("1", "3", "5", "7", "8", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "12");
        this.f428357z = Arrays.asList("4", "6", "9", "11");
        this.B = true;
        this.A = context;
        this.B = z16;
    }
}
