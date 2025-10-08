package xp4;

import android.content.Context;
import android.content.res.Resources;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class u1 extends BaseAdapter {
    public static int K = 19;
    public static int L = 19;
    public static int M = 5;
    public String C;
    public String D;

    /* renamed from: d */
    public zw.g f426133d;

    /* renamed from: e */
    public d2 f426134e;

    /* renamed from: h */
    public final Context f426137h;

    /* renamed from: m */
    public boolean f426139m;

    /* renamed from: q */
    public com.tencent.mm.storage.e2 f426143q;

    /* renamed from: v */
    public com.tencent.mm.pluginsdk.ui.b0 f426148v;

    /* renamed from: f */
    public List f426135f = new ArrayList();

    /* renamed from: g */
    public ArrayList f426136g = new ArrayList();

    /* renamed from: n */
    public boolean f426140n = false;

    /* renamed from: o */
    public boolean f426141o = false;

    /* renamed from: p */
    public boolean f426142p = false;

    /* renamed from: r */
    public final List f426144r = new ArrayList();

    /* renamed from: s */
    public final List f426145s = new ArrayList();

    /* renamed from: t */
    public int f426146t = 0;

    /* renamed from: u */
    public int f426147u = 0;

    /* renamed from: w */
    public boolean f426149w = false;

    /* renamed from: x */
    public boolean f426150x = false;

    /* renamed from: y */
    public boolean f426151y = false;

    /* renamed from: z */
    public boolean f426152z = true;
    public boolean A = false;
    public final int B = 12;
    public wu0.g E = null;
    public boolean F = false;
    public boolean G = false;
    public final boolean H = true;
    public boolean I = false;

    /* renamed from: J */
    public final HashMap f426132J = new HashMap();

    /* renamed from: i */
    public boolean f426138i = false;

    public u1(Context context) throws Resources.NotFoundException {
        this.f426137h = context;
        context.getResources().getDimensionPixelSize(R.dimen.f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsListArchAdapter", "init, wrapColNum: %d", Integer.valueOf(f(context)));
    }

    public boolean a(int i16) {
        com.tencent.mm.ui.base.preference.r rVar;
        if (this.f426138i) {
            return false;
        }
        if (i16 < this.f426147u) {
            this.f426138i = true;
            zw.g gVar = this.f426133d;
            if (gVar != null && (rVar = ((s1) gVar).f426106a.f426115b) != null) {
                ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
            }
        }
        return true;
    }

    public final a2 c(View view) {
        a2 a2Var = new a2(this);
        a2Var.f425893g = (ImageView) view.findViewById(R.id.m6y);
        a2Var.f425887a = (AvatarPatTipImageView) view.findViewById(R.id.m7e);
        a2Var.f425888b = (ImageView) view.findViewById(R.id.m6x);
        a2Var.f425889c = (TextView) view.findViewById(R.id.m7a);
        a2Var.f425890d = (TextView) view.findViewById(R.id.m7b);
        a2Var.f425891e = (TextView) view.findViewById(R.id.m7d);
        a2Var.f425892f = (ImageView) view.findViewById(R.id.m6z);
        a2Var.f425894h = (WeImageView) view.findViewById(R.id.sj1);
        view.setTag(a2Var);
        return a2Var;
    }

    public final int d() {
        int size;
        int i16;
        int i17;
        int i18;
        if (this.f426140n) {
            size = ((ArrayList) this.f426145s).size();
        } else {
            boolean z16 = this.f426139m;
            List list = this.f426144r;
            if (z16) {
                com.tencent.mm.storage.e2 e2Var = this.f426143q;
                if (e2Var == null || e2Var.S0()) {
                    int size2 = ((ArrayList) list).size();
                    int i19 = K;
                    if (size2 >= i19 - 1) {
                        i16 = i19 - 1;
                    } else {
                        size = ((ArrayList) list).size();
                    }
                } else {
                    int size3 = ((ArrayList) list).size();
                    i16 = K;
                    size = size3 >= i16 ? i16 : ((ArrayList) list).size();
                }
            } else {
                size = ((ArrayList) list).size();
            }
        }
        if (size == 0) {
            return M;
        }
        boolean z17 = this.f426150x;
        if (z17 && this.f426149w && this.f426151y) {
            i17 = M;
            i18 = (size + 2) / i17;
        } else if ((z17 && this.f426149w && !this.f426151y) || ((z17 && !this.f426149w && this.f426151y) || (!z17 && this.f426149w && this.f426151y))) {
            i17 = M;
            i18 = (size + 1) / i17;
        } else if ((z17 && !this.f426149w && !this.f426151y) || ((!z17 && this.f426149w && !this.f426151y) || (!z17 && !this.f426149w && this.f426151y))) {
            i17 = M;
            i18 = size / i17;
        } else if (z17 || this.f426149w || this.f426151y) {
            i17 = M;
            i18 = size / i17;
        } else {
            i17 = M;
            i18 = (size - 1) / i17;
        }
        return (i18 + 1) * i17;
    }

    public int f(Context context) {
        if (context == null) {
            return 0;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        if (width / (context.getResources().getDimension(R.dimen.i5) + (context.getResources().getDimension(R.dimen.hx) * 2.0f)) < 5.0f || height <= width) {
            this.I = false;
        } else {
            this.I = true;
        }
        float dimension = context.getResources().getDimension(R.dimen.hx) * 2.0f;
        boolean z16 = this.I;
        Resources resources = context.getResources();
        int dimension2 = width / ((int) (dimension + (z16 ? resources.getDimension(R.dimen.i5) : resources.getDimension(R.dimen.i3))));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsListArchAdapter", "[getWrapColNum] :%s", Integer.valueOf(dimension2));
        M = dimension2;
        if (dimension2 == 4 && !this.F) {
            K = 15;
            L = 15;
        }
        return dimension2;
    }

    public boolean g(int i16) {
        return i16 < this.f426147u;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A ? Math.min(this.B, this.f426146t) : this.f426146t;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (i16 < this.f426147u) {
            return this.f426140n ? ((ArrayList) this.f426145s).get(i16) : ((ArrayList) this.f426144r).get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:367:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x04ad A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x065f  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r23, android.view.View r24, android.view.ViewGroup r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xp4.u1.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public void h() {
        com.tencent.mm.ui.base.preference.r rVar;
        List list = this.f426135f;
        if (list == null && this.f426136g == null) {
            return;
        }
        boolean z16 = this.f426152z;
        List list2 = this.f426144r;
        if (!z16) {
            ArrayList arrayList = this.f426136g;
            if (arrayList != null) {
                arrayList.size();
                ArrayList arrayList2 = (ArrayList) list2;
                arrayList2.clear();
                if (this.f426136g.size() > 0) {
                    Iterator it = this.f426136g.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((com.tencent.mm.storage.d3) it.next());
                    }
                }
                this.f426147u = arrayList2.size();
            }
        } else if (list != null) {
            list.size();
            ArrayList arrayList3 = (ArrayList) list2;
            arrayList3.clear();
            ArrayList arrayList4 = (ArrayList) this.f426145s;
            arrayList4.clear();
            LinkedList linkedList = new LinkedList();
            if (this.f426135f.size() > 0) {
                int i16 = 1;
                for (String str : this.f426135f) {
                    if (this.f426140n) {
                        ((s) ((o3) bv4.n0.c(o3.class))).getClass();
                        cu0.a0 a0VarX0 = bu0.x2.Ba().x0(str);
                        if (a0VarX0 == null || x8.K0(a0VarX0.field_userId) || !a0VarX0.field_userId.equals(str)) {
                            a0VarX0 = new cu0.a0();
                            a0VarX0.field_userId = str;
                        }
                        arrayList4.add(a0VarX0);
                    } else {
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
                        com.tencent.mm.storage.e2 e2Var = this.f426143q;
                        if (e2Var == null || !str.equals(e2Var.field_roomowner)) {
                            com.tencent.mm.storage.e2 e2Var2 = this.f426143q;
                            if (e2Var2 == null || !e2Var2.O0(d3VarN.h1())) {
                                linkedList.add(new z1(this, d3VarN, 100));
                            } else {
                                linkedList.add(new z1(this, d3VarN, i16));
                                i16++;
                            }
                        } else {
                            linkedList.add(new z1(this, d3VarN, 0));
                        }
                    }
                    j(str);
                }
                j("add_more_user");
                j("del_more_user");
                this.G = !this.F;
                if (this.H) {
                    Collections.sort(linkedList, new v1(this));
                }
                if (!this.f426140n) {
                    Iterator it5 = linkedList.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add((com.tencent.mm.storage.d3) ((z1) it5.next()).f426187a);
                    }
                }
            }
            if (this.f426140n) {
                this.f426147u = arrayList4.size();
            } else if (this.f426139m) {
                com.tencent.mm.storage.e2 e2Var3 = this.f426143q;
                if (e2Var3 == null || e2Var3.S0()) {
                    int size = arrayList3.size();
                    int i17 = L;
                    this.f426147u = size >= i17 + (-1) ? i17 - 1 : arrayList3.size();
                } else {
                    int size2 = arrayList3.size();
                    int size3 = L;
                    if (size2 < size3) {
                        size3 = arrayList3.size();
                    }
                    this.f426147u = size3;
                }
            } else {
                this.f426147u = arrayList3.size();
            }
        }
        int i18 = this.f426147u;
        if (i18 == 0) {
            this.f426146t = M;
        } else {
            boolean z17 = this.f426150x;
            if (z17 && this.f426149w && this.f426151y) {
                int i19 = M;
                this.f426146t = (((i18 + 2) / i19) + 1) * i19;
            } else if ((z17 && this.f426149w && !this.f426151y) || ((z17 && !this.f426149w && this.f426151y) || (!z17 && this.f426149w && this.f426151y))) {
                int i26 = M;
                this.f426146t = (((i18 + 1) / i26) + 1) * i26;
            } else if ((z17 && !this.f426149w && !this.f426151y) || ((!z17 && this.f426149w && !this.f426151y) || (!z17 && !this.f426149w && this.f426151y))) {
                int i27 = M;
                this.f426146t = ((i18 / i27) + 1) * i27;
            } else if (!z17 && !this.f426149w && !this.f426151y) {
                int i28 = M;
                this.f426146t = (((i18 - 1) / i28) + 1) * i28;
            }
        }
        zw.g gVar = this.f426133d;
        if (gVar == null || (rVar = ((s1) gVar).f426106a.f426115b) == null) {
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
    }

    public final void j(String str) {
        HashMap map = this.f426132J;
        w1 w1Var = (w1) map.get(str);
        if (w1Var == null || this.F != w1Var.f426167a) {
            map.put(str, new w1(this.F, false));
        }
    }
}
