package rz0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.uw3;

/* loaded from: classes13.dex */
public class m0 extends BaseAdapter {

    /* renamed from: d */
    public final Context f350961d;

    /* renamed from: e */
    public final LinkedList f350962e;

    /* renamed from: f */
    public final LinkedList f350963f;

    /* renamed from: g */
    public List f350964g;

    /* renamed from: h */
    public final List f350965h;

    /* renamed from: i */
    public int[] f350966i;

    /* renamed from: m */
    public final int f350967m;

    /* renamed from: n */
    public final k0 f350968n;

    /* renamed from: o */
    public rw4.g f350969o;

    /* renamed from: p */
    public rw4.e f350970p;

    public m0(Context context, k0 k0Var, int i16) {
        LinkedList linkedList = new LinkedList();
        this.f350962e = linkedList;
        this.f350963f = new LinkedList();
        this.f350965h = new LinkedList();
        this.f350967m = 1;
        this.f350969o = new rw4.g(15, new f0(this));
        this.f350970p = null;
        this.f350961d = context;
        this.f350967m = i16;
        this.f350968n = k0Var;
        this.f350966i = new int[linkedList.size()];
    }

    public final void a(uw3 uw3Var, String[] strArr) {
        String str;
        LinkedList linkedList = this.f350963f;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str2 = ((uw3) it.next()).f412035d;
            if (str2 != null && (str = uw3Var.f412035d) != null && str2.equals(str)) {
                return;
            }
        }
        linkedList.add(uw3Var);
        ((LinkedList) this.f350965h).add(new String[]{strArr[2], strArr[1]});
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c() {
        /*
            r7 = this;
            int[] r0 = r7.f350966i
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L1c
            r4 = r0[r2]
            r5 = 1
            int r6 = r7.f350967m
            if (r6 != r5) goto L13
            if (r4 != r5) goto L19
        L10:
            int r3 = r3 + 1
            goto L19
        L13:
            r5 = 2
            if (r6 != r5) goto L19
            if (r4 != r5) goto L19
            goto L10
        L19:
            int r2 = r2 + 1
            goto L5
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: rz0.m0.c():int");
    }

    public boolean d() {
        int[] iArr = this.f350966i;
        if (iArr == null || iArr.length == 0) {
            return false;
        }
        int i16 = 0;
        while (true) {
            int[] iArr2 = this.f350966i;
            if (i16 >= iArr2.length) {
                return true;
            }
            int i17 = iArr2[i16];
            int i18 = this.f350967m;
            if (i18 == 1) {
                if (i17 == 0) {
                    return false;
                }
            } else if (i18 == 2 && i17 == 0) {
                return false;
            }
            i16++;
        }
    }

    public void f(boolean z16) {
        int i16 = 0;
        int i17 = this.f350967m;
        if (i17 == 1) {
            while (true) {
                int[] iArr = this.f350966i;
                if (i16 >= iArr.length) {
                    break;
                }
                iArr[i16] = z16 ? 1 : 0;
                i16++;
            }
        } else if (i17 == 2) {
            int i18 = 0;
            while (true) {
                int[] iArr2 = this.f350966i;
                if (i18 >= iArr2.length) {
                    break;
                }
                iArr2[i18] = z16 ? 2 : 0;
                i18++;
            }
        }
        notifyDataSetChanged();
    }

    public void g(LinkedList linkedList) {
        LinkedList linkedList2 = this.f350962e;
        LinkedList linkedList3 = this.f350963f;
        if (linkedList != null) {
            linkedList3.clear();
            linkedList2.clear();
            ((LinkedList) this.f350965h).clear();
            for (String[] strArr : this.f350964g) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    uw3 uw3Var = (uw3) it.next();
                    int i16 = this.f350967m;
                    if (i16 == 1) {
                        int i17 = uw3Var.f412037f;
                        if (i17 == 1 || i17 == 0) {
                            if (!x8.K0(strArr[2]) && uw3Var.f412035d.equals(rj.k.g(strArr[2].getBytes()))) {
                                a(uw3Var, strArr);
                            }
                        }
                    } else if (i16 == 2 && uw3Var.f412037f == 2 && !x8.K0(strArr[2]) && uw3Var.f412035d.equals(rj.k.g(strArr[2].getBytes()))) {
                        a(uw3Var, strArr);
                    }
                }
            }
        }
        this.f350966i = new int[linkedList3.size()];
        linkedList2.addAll(linkedList3);
        linkedList3.clear();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f350962e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (uw3) this.f350962e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return ((uw3) this.f350962e.get(i16)).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        l0 l0Var;
        int i17 = this.f350967m;
        if (i17 == 1) {
            if (this.f350970p == null) {
                this.f350970p = new g0(this);
            }
            rw4.g gVar = this.f350969o;
            if (gVar != null) {
                gVar.b(i16, this.f350970p);
            }
        }
        uw3 uw3Var = (uw3) this.f350962e.get(i16);
        if (view == null) {
            l0Var = new l0();
            Context context = this.f350961d;
            if (i17 == 1) {
                view = View.inflate(context, R.layout.ad6, null);
                l0Var.f350952b = (TextView) view.findViewById(R.id.jn1);
                l0Var.f350953c = (TextView) view.findViewById(R.id.jmu);
                l0Var.f350954d = (Button) view.findViewById(R.id.jmv);
                l0Var.f350955e = (Button) view.findViewById(R.id.jmx);
                l0Var.f350951a = (ImageView) view.findViewById(R.id.ged);
                l0Var.f350956f = (TextView) view.findViewById(R.id.jn2);
                l0Var.f350957g = (TextView) view.findViewById(R.id.jn5);
                view.setTag(l0Var);
            } else if (i17 == 2) {
                view = View.inflate(context, R.layout.ad7, null);
                l0Var.f350952b = (TextView) view.findViewById(R.id.jn1);
                l0Var.f350953c = (TextView) view.findViewById(R.id.jmu);
                l0Var.f350954d = (Button) view.findViewById(R.id.jmv);
                l0Var.f350955e = (Button) view.findViewById(R.id.jmx);
                l0Var.f350956f = (TextView) view.findViewById(R.id.jn2);
                l0Var.f350957g = (TextView) view.findViewById(R.id.jn5);
                view.setTag(l0Var);
            }
        } else {
            l0Var = (l0) view.getTag();
        }
        l0Var.f350957g.setOnClickListener(new h0(this, i16));
        List list = this.f350965h;
        if (i17 == 1) {
            if (!x8.K0(((String[]) ((LinkedList) list).get(i16))[1])) {
                l0Var.f350952b.setText(((String[]) ((LinkedList) list).get(i16))[1]);
            } else if (x8.K0(uw3Var.f412040i)) {
                l0Var.f350952b.setText(uw3Var.f412036e);
            } else {
                l0Var.f350952b.setText(uw3Var.f412040i);
            }
            l0Var.f350954d.setOnClickListener(new i0(this, i16));
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(l0Var.f350951a, uw3Var.f412036e);
        } else if (i17 == 2) {
            l0Var.f350952b.setText(((String[]) ((LinkedList) list).get(i16))[1]);
            l0Var.f350955e.setOnClickListener(new j0(this, i16));
        }
        int i18 = this.f350966i[i16];
        if (i18 != 0) {
            if (i18 == 1) {
                l0Var.f350954d.setVisibility(8);
                l0Var.f350953c.setVisibility(0);
                l0Var.f350956f.setVisibility(0);
                l0Var.f350957g.setVisibility(0);
            } else if (i18 == 2) {
                l0Var.f350954d.setVisibility(8);
                l0Var.f350955e.setVisibility(8);
                l0Var.f350953c.setVisibility(0);
                l0Var.f350956f.setVisibility(0);
                l0Var.f350957g.setVisibility(0);
            } else if (i18 == 3) {
                l0Var.f350954d.setVisibility(8);
                l0Var.f350953c.setVisibility(0);
                l0Var.f350956f.setVisibility(0);
                l0Var.f350957g.setVisibility(0);
            }
        } else if (i17 == 1) {
            l0Var.f350953c.setVisibility(8);
            l0Var.f350954d.setVisibility(0);
            l0Var.f350955e.setVisibility(8);
            l0Var.f350956f.setVisibility(8);
            l0Var.f350957g.setVisibility(8);
        } else if (i17 == 2) {
            l0Var.f350953c.setVisibility(8);
            l0Var.f350954d.setVisibility(8);
            l0Var.f350955e.setVisibility(0);
            l0Var.f350956f.setVisibility(8);
            l0Var.f350957g.setVisibility(8);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        k0 k0Var = this.f350968n;
        if (k0Var != null) {
            k0Var.notifyDataSetChanged();
        }
    }
}
