package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingDetailUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingNewUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.support.CancellationSignal;
import ds1.b;
import dz0.ua;
import ho1.z;
import io1.v;
import iw1.e0;
import j65.f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import ko1.c;
import ko1.i2;
import ko1.j4$$g;
import ko1.j4$$h;
import ko1.j4$$i;
import ko1.j4$$j;
import ko1.k4;
import ko1.p2;
import kotlin.jvm.internal.o;
import nt0.g9;
import oh5.l;
import oy1.e;
import p55.d;
import ph5.c0;
import r53.i3;
import rd5.t0;
import rd5.u0;
import rg0.a2;
import rg0.j1;
import vj.a8;
import vl1.x;
import wk5.i0;
import xl1.h;

@a2
@d(0)
/* loaded from: classes7.dex */
public class CleanChattingNewUI extends CleanChattingBaseUI {
    public static final /* synthetic */ int S = 0;
    public i2 M;
    public ListView N;
    public Map Q;
    public final boolean P = !"0".equals(((e) ((e0) n0.c(e0.class))).Ia("clicfg_clean_new_filters", "0"));
    public long R = 0;

    static {
        ht4.e0 e0Var = h.L;
        ht4.e0 e0Var2 = h.L;
        ht4.e0 e0Var3 = h.L;
        ht4.e0 e0Var4 = h.L;
        ht4.e0 e0Var5 = h.L;
        ht4.e0 e0Var6 = h.L;
        ht4.e0 e0Var7 = h.L;
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void L6(final boolean z16, p2 p2Var, final CancellationSignal cancellationSignal) {
        final long[] jArrQ6 = Q6();
        x xVar = x.f384279a;
        x.f384288j = false;
        b.b(true);
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list = this.M.f292044e;
        long j16 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = (c) list.get(size);
            if (cVar.f291859d == cVar.f291857b) {
                arrayList.add(cVar.f291856a);
                arrayList2.add(cVar);
                j16 += cVar.f291859d;
            }
        }
        boolean z17 = arrayList.size() == this.M.getCount();
        boolean z18 = !z16;
        int size2 = arrayList.size();
        if (z16) {
            size2 *= 2;
        }
        final k4 k4Var = new k4(this, z18, z17, size2, z16 && this.f90321w == -2 && z17, j16, p2Var, cancellationSignal);
        ((t0) t0.f344539d).a(io1.n0.b(arrayList2, P6(z16), jArrQ6[0], jArrQ6[1], !z16, k4Var, cancellationSignal));
        ((t0) t0.f344539d).a(new Runnable() { // from class: ko1.j4$$c
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
                CancellationSignal cancellationSignal2 = cancellationSignal;
                k4 k4Var2 = k4Var;
                List list2 = arrayList;
                int i16 = CleanChattingNewUI.S;
                this.f292087d.getClass();
                ho1.l0.f(1, cancellationSignal2);
                if (z16) {
                    boolean z19 = !((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_clean_sync_delete_message", "1").equals("0");
                    long[] jArr = jArrQ6;
                    if (z19) {
                        g9.j(list2, k4Var2, jArr[0], jArr[1], cancellationSignal2);
                    } else {
                        g9.i(list2, k4Var2, jArr[1]);
                    }
                    for (int i17 = 0; i17 < list2.size(); i17++) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanChattingUI", "deleteImageQueryHistory >> path: %s", list2.get(i17));
                        ((ua) ((a8) bv4.n0.c(a8.class))).da((String) list2.get(i17));
                    }
                } else {
                    k4Var2.d(cancellationSignal2.isCanceled(), 0);
                }
                ho1.j0 j0Var = ho1.k0.f263672p;
            }
        });
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void M6() {
        CleanService$SelectedItems cleanService$SelectedItemsB7 = b7();
        setResult(-1, new Intent().putExtra("select", cleanService$SelectedItemsB7));
        finish();
        x.q(32, 0L, Long.valueOf(cleanService$SelectedItemsB7.b()), Long.valueOf(cleanService$SelectedItemsB7.a()));
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void U6(int[] iArr) {
        boolean z16;
        int length = iArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = false;
                break;
            } else {
                if (iArr[i16] != 0) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            i2 i2Var = this.M;
            i2Var.f292044e = Collections.emptyList();
            i2Var.notifyDataSetChanged();
            O6();
            final CleanService$SelectedItems cleanService$SelectedItemsB7 = b7();
            u0 u0Var = t0.f344539d;
            Callable callable = new Callable() { // from class: ko1.j4$$l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i17 = CleanChattingNewUI.S;
                    return this.f292099d.Z6(cleanService$SelectedItemsB7);
                }
            };
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.x(callable, 0L, "CleanChattingLoad");
        } else {
            ((t0) t0.f344539d).b(new Runnable() { // from class: ko1.j4$$b
                @Override // java.lang.Runnable
                public final void run() {
                    int i17 = CleanChattingNewUI.S;
                    this.f292086d.c7();
                }
            }, "CleanChattingLoad");
        }
        this.N.setSelection(0);
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI
    public void V6(boolean z16) {
        Set set;
        i2 i2Var = this.M;
        if (z16) {
            for (c cVar : i2Var.f292044e) {
                cVar.f291859d = cVar.f291857b;
                if (cVar.f291861f != null && (set = cVar.f291860e) != null) {
                    cVar.f291861f = set;
                }
            }
        } else {
            for (c cVar2 : i2Var.f292044e) {
                cVar2.f291859d = 0L;
                if (cVar2.f291861f != null) {
                    cVar2.f291861f = Collections.emptySet();
                }
            }
        }
        i2Var.notifyDataSetChanged();
        a7();
    }

    public final long[] Z6(CleanService$SelectedItems cleanService$SelectedItems) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        HashMap map;
        int i16;
        long j16;
        Boolean bool;
        int[] iArr;
        boolean z17;
        Set set;
        long j17;
        Boolean bool2;
        int i17;
        int i18;
        long[] jArr = new long[3];
        boolean zT6 = T6();
        boolean z18 = !zT6 && this.f90320v == 0 && this.f90324z == null;
        long[] jArrQ6 = Q6();
        int[] iArrP6 = P6(z18);
        int[] iArrP62 = P6(false);
        long j18 = jArrQ6[0];
        long j19 = jArrQ6[1];
        Boolean bool3 = this.f90324z;
        int i19 = this.A;
        boolean z19 = this.B;
        HashMap map2 = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map3 = new HashMap();
        if (z18) {
            long jC = v.c();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            iArr = iArrP62;
            StringBuilder sb6 = new StringBuilder("SizePerMsg phase: ");
            z17 = z18;
            sb6.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            m2.j("MicroMsg.ChattingListResult2", sb6.toString(), null);
            Cursor cursorX1 = ((u1) ((i3) j1.s(i3.class))).Ka().X1(j18, j19, v.f271689b, null);
            try {
                o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                int i26 = 0;
                while (cursorX1.moveToNext()) {
                    boolean z26 = z19;
                    String string = cursorX1.getString(0);
                    if (i19 != 0) {
                        Integer numValueOf = (Integer) map3.get(string);
                        if (numValueOf == null) {
                            o.d(string);
                            bool2 = bool3;
                            i17 = 0;
                            if (i0.l(string, "@chatroom", false)) {
                                j17 = j19;
                                i18 = 2;
                            } else {
                                if (i0.l(string, "@openim", false)) {
                                    j17 = j19;
                                } else {
                                    j17 = j19;
                                    if (!wk5.n0.z(string, '@', false, 2, null)) {
                                        d3 d3VarQ = o3VarFa.q(string);
                                        if (((d3VarQ != null ? d3VarQ.l1() : 8) & 8) != 8) {
                                        }
                                    }
                                    i18 = 3;
                                }
                                i18 = 1;
                            }
                            numValueOf = Integer.valueOf(i18);
                            map3.put(string, Integer.valueOf(numValueOf.intValue()));
                        } else {
                            j17 = j19;
                            bool2 = bool3;
                            i17 = 0;
                        }
                        if (numValueOf.intValue() != i19) {
                            z19 = z26;
                            bool3 = bool2;
                            j19 = j17;
                        }
                    } else {
                        j17 = j19;
                        bool2 = bool3;
                        i17 = 0;
                    }
                    o.d(string);
                    c cVar = new c(string, zT6);
                    cVar.f291857b = cursorX1.getInt(1) * jC;
                    int i27 = i17;
                    for (Iterator it = v.f271688a.iterator(); it.hasNext(); it = it) {
                        Object next = it.next();
                        int i28 = i27 + 1;
                        if (i27 < 0) {
                            c0.p();
                            throw null;
                        }
                        cVar.f291857b += cursorX1.getInt(i27 + 3) * ((Number) ((l) next).f319908e).longValue();
                        i19 = i19;
                        i27 = i28;
                        map3 = map3;
                    }
                    HashMap map4 = map3;
                    int i29 = i19;
                    cVar.f291858c = cursorX1.getLong(2);
                    map2.put(string, cVar);
                    xl1.d.b(string);
                    i26++;
                    z19 = z26;
                    i19 = i29;
                    bool3 = bool2;
                    j19 = j17;
                    map3 = map4;
                }
                z16 = z19;
                map = map3;
                i16 = i19;
                j16 = j19;
                bool = bool3;
                ai5.b.a(cursorX1, null);
                m2.j("MicroMsg.ChattingListResult2", "TextSize phase: " + (System.currentTimeMillis() - jCurrentTimeMillis2) + ", count: " + i26, null);
            } finally {
            }
        } else {
            z16 = z19;
            map = map3;
            i16 = i19;
            j16 = j19;
            bool = bool3;
            iArr = iArrP62;
            z17 = z18;
        }
        int[] iArr2 = iArr;
        ko1.b bVarA = ko1.h.a(null, iArrP6, j18, j16, bool, i16, z16, zT6, null, map);
        try {
            Iterator it5 = ((ko1.e) bVarA).iterator();
            while (true) {
                f fVar = (f) it5;
                if (!fVar.hasNext()) {
                    break;
                }
                h hVar = (h) fVar.next();
                String str = hVar.field_username;
                c cVar2 = (c) map2.get(str);
                if (cVar2 == null) {
                    o.d(str);
                    cVar2 = new c(str, zT6);
                    map2.put(str, cVar2);
                }
                cVar2.f291863h.add(hVar);
                cVar2.f291857b += hVar.field_diskSpace;
                cVar2.f291858c = Math.max(cVar2.f291858c, hVar.field_msgtime);
                if (zT6 && (set = cVar2.f291860e) != null) {
                    ((HashSet) set).add(Long.valueOf(hVar.field_msgId));
                }
                if (iArr2 != null && h.F0(iArr2, hVar.field_msgSubType)) {
                    cVar2.f291862g += hVar.field_diskSpace;
                }
            }
            ai5.b.a(bVarA, null);
            this.Q = map2;
            if (cleanService$SelectedItems != null && !z17) {
                for (Map.Entry entry : map2.entrySet()) {
                    String str2 = (String) entry.getKey();
                    c cVar3 = (c) entry.getValue();
                    cVar3.f291861f = cleanService$SelectedItems.c(str2);
                    z zVar = (z) cleanService$SelectedItems.f90260d.get(str2);
                    cVar3.f291859d = zVar != null ? zVar.f263764a : 0L;
                }
            }
            c7();
            return jArr;
        } finally {
        }
    }

    public final void a7() {
        boolean z16 = !T6() && this.f90320v == 0;
        int i16 = 0;
        long j16 = 0;
        long j17 = 0;
        for (c cVar : this.M.f292044e) {
            if (cVar != null && cVar.f291859d > 0) {
                long j18 = cVar.f291857b;
                j16 += j18;
                if (z16) {
                    j18 = cVar.f291862g;
                }
                j17 += j18;
                i16++;
            }
        }
        Y6(j16, j17, this.M.getCount(), i16, true);
    }

    public final CleanService$SelectedItems b7() {
        CleanService$SelectedItems cleanService$SelectedItems = new CleanService$SelectedItems();
        for (c cVar : this.M.f292044e) {
            Set msgIds = cVar.f291861f;
            if (msgIds == null) {
                msgIds = Collections.emptySet();
            }
            long j16 = cVar.f291859d;
            String username = cVar.f291856a;
            o.g(username, "username");
            o.g(msgIds, "msgIds");
            boolean zIsEmpty = msgIds.isEmpty();
            HashMap map = cleanService$SelectedItems.f90260d;
            if (zIsEmpty) {
                map.remove(username);
            } else {
                z zVar = new z();
                HashSet hashSet = msgIds instanceof HashSet ? (HashSet) msgIds : null;
                if (hashSet == null) {
                    hashSet = new HashSet(msgIds);
                }
                zVar.f263765b = hashSet;
                zVar.f263764a = j16;
                map.put(username, zVar);
            }
        }
        return cleanService$SelectedItems;
    }

    public final void c7() {
        final ArrayList arrayList = new ArrayList(this.Q.size());
        for (c cVar : this.Q.values()) {
            if (cVar.f291857b > 0) {
                arrayList.add(cVar);
            }
        }
        int i16 = this.f90323y;
        Collections.sort(arrayList, i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? null : new j4$$j() : new j4$$i() : new j4$$h() : new j4$$g());
        ((t0) t0.f344539d).B(new Runnable() { // from class: ko1.j4$$k
            @Override // java.lang.Runnable
            public final void run() {
                CleanChattingNewUI cleanChattingNewUI = this.f292097d;
                i2 i2Var = cleanChattingNewUI.M;
                i2Var.f292044e = arrayList;
                i2Var.notifyDataSetChanged();
                cleanChattingNewUI.N.setVisibility(0);
                cleanChattingNewUI.a7();
            }
        });
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return this.P ? R.layout.e0q : R.layout.f44735yu;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 0 && i17 == -1 && intent != null) {
            final long[] longArrayExtra = intent.getLongArrayExtra("ds");
            intent.getIntArrayExtra("dc");
            if (longArrayExtra != null) {
                for (long j16 : longArrayExtra) {
                    j += j16;
                }
            }
            final long j17 = j;
            this.R += j17;
            setResult(-1, new Intent().putExtra("tds", this.R));
            Runnable runnable = this.F;
            if (runnable != null) {
                runnable.run();
            }
            final String stringExtra = intent.getStringExtra("u");
            if (stringExtra == null) {
                return;
            } else {
                ((t0) t0.f344539d).b(new Runnable() { // from class: ko1.j4$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        CleanChattingNewUI cleanChattingNewUI = this.f292082d;
                        c cVar = (c) ((HashMap) cleanChattingNewUI.Q).get(stringExtra);
                        if (cVar != null && longArrayExtra != null) {
                            cVar.f291857b -= j17;
                        }
                        cleanChattingNewUI.c7();
                    }
                }, "CleanChattingLoad");
            }
        } else if (i16 == 1 && i17 == -1 && intent != null) {
            String stringExtra2 = intent.getStringExtra("u");
            if (stringExtra2 == null) {
                return;
            }
            CleanService$SelectedItems cleanService$SelectedItems = (CleanService$SelectedItems) intent.getParcelableExtra("select");
            c cVar = (c) ((HashMap) this.Q).get(stringExtra2);
            if (cleanService$SelectedItems != null && cVar != null) {
                z zVar = (z) cleanService$SelectedItems.f90260d.get(stringExtra2);
                cVar.f291859d = zVar != null ? zVar.f263764a : 0L;
                cVar.f291861f = cleanService$SelectedItems.c(stringExtra2);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        m2.j("MicroMsg.CleanChattingUI", "Enter CleanChattingUI, scene = " + this.f90306e, null);
        getIntent().hasExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        setMMTitle(R.string.a_5);
        boolean zT6 = T6();
        Intent intent = getIntent();
        Boolean boolValueOf = intent.hasExtra("isSent") ? Boolean.valueOf(intent.getBooleanExtra("isSent", false)) : null;
        this.f90324z = boolValueOf;
        if (zT6) {
            setMMTitle(boolValueOf == Boolean.TRUE ? R.string.n7c : R.string.n7b);
        } else {
            setMMTitle(R.string.a_5);
        }
        final CleanService$SelectedItems cleanService$SelectedItems = zT6 ? (CleanService$SelectedItems) intent.getParcelableExtra("select") : null;
        this.N = (ListView) this.f90312n;
        i2 i2Var = new i2(this);
        this.M = i2Var;
        this.N.setAdapter((ListAdapter) i2Var);
        this.N.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: ko1.j4$$d
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
                Set set;
                int i17 = CleanChattingNewUI.S;
                CleanChattingNewUI cleanChattingNewUI = this.f292093d;
                cleanChattingNewUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(adapterView);
                arrayList.add(view);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Long.valueOf(j16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingNewUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(adapterView);
                arrayList2.add(view);
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(Long.valueOf(j16));
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingNewUI, array2);
                i2 i2Var2 = cleanChattingNewUI.M;
                c cVar = (c) i2Var2.f292044e.get(i16);
                if (cVar.f291859d > 0) {
                    cVar.f291859d = 0L;
                    if (cVar.f291861f != null) {
                        cVar.f291861f = Collections.emptySet();
                    }
                } else {
                    cVar.f291859d = cVar.f291857b;
                    if (cVar.f291861f != null && (set = cVar.f291860e) != null) {
                        cVar.f291861f = set;
                    }
                }
                i2Var2.notifyDataSetChanged();
                cleanChattingNewUI.a7();
                ie0.a.h(cleanChattingNewUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                ie0.a.h(cleanChattingNewUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            }
        });
        this.M.f292045f = new AdapterView.OnItemClickListener() { // from class: ko1.j4$$e
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
                int i17 = CleanChattingNewUI.S;
                CleanChattingNewUI cleanChattingNewUI = this.f292094d;
                cleanChattingNewUI.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(adapterView);
                arrayList.add(view);
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(Long.valueOf(j16));
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingNewUI, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(adapterView);
                arrayList2.add(view);
                arrayList2.add(Integer.valueOf(i16));
                arrayList2.add(Long.valueOf(j16));
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", cleanChattingNewUI, array2);
                c item = cleanChattingNewUI.M.getItem(i16);
                if (item != null) {
                    if (item.f291857b > 0) {
                        long[] jArrQ6 = cleanChattingNewUI.Q6();
                        int i18 = 1;
                        Intent intentPutExtra = new Intent(cleanChattingNewUI, (Class<?>) CleanChattingDetailUI.class).putExtra("u", item.f291856a).putExtra("st", cleanChattingNewUI.P6(true)).putExtra("min", jArrQ6[0]).putExtra("max", jArrQ6[1]);
                        j45.t.e(intentPutExtra, true);
                        Boolean bool = cleanChattingNewUI.f90324z;
                        if (bool != null) {
                            intentPutExtra.putExtra("isSent", bool.booleanValue());
                        }
                        if (cleanChattingNewUI.B) {
                            intentPutExtra.putExtra("onlyInSys", true);
                        }
                        if (cleanChattingNewUI.T6()) {
                            intentPutExtra.putExtra("select", cleanChattingNewUI.b7());
                            intentPutExtra.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
                        } else {
                            intentPutExtra.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
                            i18 = 0;
                        }
                        cleanChattingNewUI.startActivityForResult(intentPutExtra, i18);
                        vl1.x.q(8, 0L, new Long[0]);
                        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("select_detail_chat_history", "view_clk", Collections.singletonMap("storage_manage_sessionid", cleanChattingNewUI.f90319u.f263675b), 32903);
                    } else {
                        tw4.e1.i(cleanChattingNewUI, R.string.b8v, R.string.jz9);
                    }
                }
                ie0.a.h(cleanChattingNewUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                ie0.a.h(cleanChattingNewUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingNewUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            }
        };
        this.f90320v = 0;
        if (this.P) {
            S6(true, this.f90324z == null, true);
        } else {
            R6(true, true);
        }
        O6();
        ((t0) t0.f344539d).b(new Runnable() { // from class: ko1.j4$$f
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                int i16 = CleanChattingNewUI.S;
                CleanChattingNewUI cleanChattingNewUI = this.f292095d;
                cleanChattingNewUI.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long[] jArrZ6 = cleanChattingNewUI.Z6(cleanService$SelectedItems);
                vl1.x.q(22, System.currentTimeMillis() - jCurrentTimeMillis, Long.valueOf(jArrZ6[0] + jArrZ6[1]), Long.valueOf(jArrZ6[0]), Long.valueOf(jArrZ6[2]), Long.valueOf(((HashMap) cleanChattingNewUI.Q).size()));
            }
        }, "CleanChattingLoad");
    }
}
