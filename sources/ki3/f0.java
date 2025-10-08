package ki3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes4.dex */
public final class f0 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f290023d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290024e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f290025f;

    /* renamed from: g, reason: collision with root package name */
    public final LinearLayout f290026g;

    /* renamed from: h, reason: collision with root package name */
    public o9.i f290027h;

    /* renamed from: i, reason: collision with root package name */
    public int f290028i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f290029m;

    /* renamed from: n, reason: collision with root package name */
    public int f290030n;

    /* renamed from: o, reason: collision with root package name */
    public String f290031o;

    /* renamed from: p, reason: collision with root package name */
    public String f290032p;

    /* renamed from: q, reason: collision with root package name */
    public String f290033q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f290034r;

    public f0(ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290023d = parent;
        this.f290024e = "MicroMsg.EditMenuPlugin";
        View viewFindViewById = parent.findViewById(R.id.lot);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.f290025f = imageView;
        View viewFindViewById2 = parent.findViewById(R.id.lou);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f290026g = (LinearLayout) viewFindViewById2;
        this.f290029m = true;
        this.f290034r = new ArrayList();
        imageView.setVisibility(8);
        imageView.setOnClickListener(this);
    }

    public final String a() {
        List listAsList;
        List<String> listAsList2;
        List<String> listAsList3;
        List listI0;
        List listI02;
        this.f290034r.clear();
        boolean zK0 = x8.K0(this.f290032p);
        List listI03 = ph5.p0.f327427d;
        if (zK0) {
            listAsList = null;
        } else {
            String str = this.f290032p;
            kotlin.jvm.internal.o.d(str);
            List listE = new wk5.t(",").e(str, 0);
            if (listE.isEmpty()) {
                listI02 = listI03;
                String[] strArr = (String[]) listI02.toArray(new String[0]);
                listAsList = Arrays.asList(Arrays.copyOf(strArr, strArr.length));
            } else {
                ListIterator listIterator = listE.listIterator(listE.size());
                while (listIterator.hasPrevious()) {
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        listI02 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listI02 = listI03;
                String[] strArr2 = (String[]) listI02.toArray(new String[0]);
                listAsList = Arrays.asList(Arrays.copyOf(strArr2, strArr2.length));
            }
        }
        if (x8.K0(this.f290031o)) {
            listAsList2 = null;
        } else {
            String str2 = this.f290031o;
            kotlin.jvm.internal.o.d(str2);
            List listE2 = new wk5.t(",").e(str2, 0);
            if (listE2.isEmpty()) {
                listI0 = listI03;
                String[] strArr3 = (String[]) listI0.toArray(new String[0]);
                listAsList2 = Arrays.asList(Arrays.copyOf(strArr3, strArr3.length));
            } else {
                ListIterator listIterator2 = listE2.listIterator(listE2.size());
                while (listIterator2.hasPrevious()) {
                    if (!(((String) listIterator2.previous()).length() == 0)) {
                        listI0 = ph5.n0.I0(listE2, listIterator2.nextIndex() + 1);
                        break;
                    }
                }
                listI0 = listI03;
                String[] strArr32 = (String[]) listI0.toArray(new String[0]);
                listAsList2 = Arrays.asList(Arrays.copyOf(strArr32, strArr32.length));
            }
        }
        if (x8.K0(this.f290033q)) {
            listAsList3 = null;
        } else {
            String str3 = this.f290033q;
            kotlin.jvm.internal.o.d(str3);
            List listE3 = new wk5.t(",").e(str3, 0);
            if (!listE3.isEmpty()) {
                ListIterator listIterator3 = listE3.listIterator(listE3.size());
                while (true) {
                    if (!listIterator3.hasPrevious()) {
                        break;
                    }
                    if (!(((String) listIterator3.previous()).length() == 0)) {
                        listI03 = ph5.n0.I0(listE3, listIterator3.nextIndex() + 1);
                        break;
                    }
                }
            }
            String[] strArr4 = (String[]) listI03.toArray(new String[0]);
            listAsList3 = Arrays.asList(Arrays.copyOf(strArr4, strArr4.length));
        }
        String str4 = this.f290024e;
        if (listAsList != null && listAsList.size() > 0) {
            Iterator it = listAsList.iterator();
            HashSet hashSet = new HashSet();
            while (it.hasNext()) {
                List listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e((String) it.next()));
                if (listJ == null || listJ.size() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(str4, "dz: getContactNamesFromLabelsAndOtherUserName,namelist get bu label is null", null);
                    break;
                }
                Iterator it5 = listJ.iterator();
                while (it5.hasNext()) {
                    hashSet.add((String) it5.next());
                }
            }
            this.f290034r = new ArrayList(hashSet);
        }
        if (listAsList != null) {
            Iterator it6 = listAsList.iterator();
            while (it6.hasNext()) {
                x8.K0((String) it6.next());
            }
        }
        if (listAsList2 != null && listAsList2.size() > 0) {
            for (String str5 : listAsList2) {
                if (!this.f290034r.contains(str5)) {
                    this.f290034r.add(str5);
                }
            }
        }
        if (listAsList3 != null && !listAsList3.isEmpty()) {
            for (String str6 : listAsList3) {
                ArrayList arrayList = new ArrayList();
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                List<String> listN = nt0.s1.n(str6);
                if (listN != null) {
                    ((LinkedList) listN).size();
                    for (String str7 : listN) {
                        if (!this.f290034r.contains(str7) && nt0.b2.H(str7)) {
                            com.tencent.mm.sdk.platformtools.m2.j(str4, "getContactNamesFromChatroom memberName:%s", str7);
                            this.f290034r.add(str7);
                        }
                        if (nt0.b2.H(str7)) {
                            arrayList.add(str7);
                        }
                    }
                    arrayList.size();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str4, "mergeSelectedRangeUser count:" + this.f290034r.size(), null);
        String strC1 = x8.c1(this.f290034r, ",");
        kotlin.jvm.internal.o.f(strC1, "listToString(...)");
        return strC1;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r9 = this;
            android.widget.LinearLayout r0 = r9.f290026g
            r0.removeAllViews()
            boolean r1 = r9.f290029m
            r2 = 2131165730(0x7f070222, float:1.7945685E38)
            r3 = -1
            r4 = 2131167771(0x7f070a1b, float:1.7949825E38)
            android.view.ViewGroup r5 = r9.f290023d
            if (r1 != 0) goto L4b
            android.widget.ImageView r1 = new android.widget.ImageView
            android.content.Context r6 = r5.getContext()
            r1.<init>(r6)
            android.content.Context r6 = r5.getContext()
            r7 = 2131690903(0x7f0f0597, float:1.9010863E38)
            android.graphics.drawable.Drawable r6 = com.tencent.mm.ui.gk.e(r6, r7, r3)
            r1.setImageDrawable(r6)
            android.widget.LinearLayout$LayoutParams r6 = new android.widget.LinearLayout$LayoutParams
            android.content.Context r7 = r5.getContext()
            int r7 = is4.a.f(r7, r4)
            android.content.Context r8 = r5.getContext()
            int r8 = is4.a.f(r8, r4)
            r6.<init>(r7, r8)
            android.content.Context r7 = r5.getContext()
            int r7 = is4.a.f(r7, r2)
            r6.topMargin = r7
            r0.addView(r1, r6)
        L4b:
            java.lang.String r1 = r9.f290031o
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L5a
            int r1 = r1.length()
            if (r1 != 0) goto L58
            goto L5a
        L58:
            r1 = r6
            goto L5b
        L5a:
            r1 = r7
        L5b:
            if (r1 == 0) goto L7d
            java.lang.String r1 = r9.f290032p
            if (r1 == 0) goto L6a
            int r1 = r1.length()
            if (r1 != 0) goto L68
            goto L6a
        L68:
            r1 = r6
            goto L6b
        L6a:
            r1 = r7
        L6b:
            if (r1 == 0) goto L7d
            java.lang.String r1 = r9.f290033q
            if (r1 == 0) goto L7a
            int r1 = r1.length()
            if (r1 != 0) goto L78
            goto L7a
        L78:
            r1 = r6
            goto L7b
        L7a:
            r1 = r7
        L7b:
            if (r1 != 0) goto L7e
        L7d:
            r6 = r7
        L7e:
            if (r6 == 0) goto Lb9
            android.widget.ImageView r1 = new android.widget.ImageView
            android.content.Context r6 = r5.getContext()
            r1.<init>(r6)
            android.content.Context r6 = r5.getContext()
            r7 = 2131690891(0x7f0f058b, float:1.9010838E38)
            android.graphics.drawable.Drawable r3 = com.tencent.mm.ui.gk.e(r6, r7, r3)
            r1.setImageDrawable(r3)
            android.widget.LinearLayout$LayoutParams r3 = new android.widget.LinearLayout$LayoutParams
            android.content.Context r6 = r5.getContext()
            int r6 = is4.a.f(r6, r4)
            android.content.Context r7 = r5.getContext()
            int r4 = is4.a.f(r7, r4)
            r3.<init>(r6, r4)
            android.content.Context r4 = r5.getContext()
            int r2 = is4.a.f(r4, r2)
            r3.topMargin = r2
            r0.addView(r1, r3)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.f0.b():void");
    }

    @Override // ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f290024e, "onActivityResult requestCode:" + i16 + " resultCode:" + i17, null);
        if (i16 == 3 && i17 == -1 && intent != null) {
            this.f290030n = intent.getIntExtra("Ktag_range_index", 0);
            this.f290032p = intent.getStringExtra("Klabel_name_list");
            this.f290031o = intent.getStringExtra("Kother_user_name_list");
            this.f290033q = intent.getStringExtra("Kchat_room_name_list");
            b();
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        hj3.f1 f1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditMenuPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o9.i iVar = this.f290027h;
        if (iVar != null) {
            iVar.dismiss();
        }
        if (this.f290028i == 3) {
            Context context = this.f290023d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f1Var = new hj3.f1(context);
            f1Var.f262174t = this.f290029m;
            f1Var.f262173s = new e0(this);
        } else {
            f1Var = null;
        }
        this.f290027h = f1Var;
        if (f1Var != null) {
            f1Var.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditMenuPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void release() {
        this.f290026g.removeAllViews();
        this.f290029m = true;
        this.f290030n = 0;
        this.f290031o = null;
        this.f290032p = null;
        this.f290033q = null;
    }

    @Override // ki3.r2
    public void reset() {
        this.f290026g.removeAllViews();
        this.f290029m = true;
        this.f290030n = 0;
        this.f290031o = null;
        this.f290032p = null;
        this.f290033q = null;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290025f.setVisibility(i16);
    }
}
