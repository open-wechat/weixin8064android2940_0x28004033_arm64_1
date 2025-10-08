package com.tencent.mm.plugin.finder.activity.poi.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.i2;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.activity.poi.uic.m1;
import com.tencent.mm.plugin.finder.activity.uic.i1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import dl2.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o22.b;
import o22.c;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.d0;
import ph5.n0;
import ph5.z;
import sf2.i4;
import u22.a;
import wq4.ah2;
import wq4.fx4;
import wq4.xg2;
import wq4.zg2;
import wq4.zw5;
import y22.j;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/fragment/FinderPoiTabParentFragment;", "Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "Ljava/util/Observer;", "<init>", "()V", "o22/a", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPoiTabParentFragment extends FinderActivityFragment implements Observer {
    public m1 A;
    public final String B = "MicroMsg.Finder.FinderPoiTabParentFragment" + hashCode();
    public final HashMap C;
    public final g D;
    public FinderPoiTabFragment E;

    /* renamed from: w, reason: collision with root package name */
    public i1 f96093w;

    /* renamed from: x, reason: collision with root package name */
    public LinkedList f96094x;

    /* renamed from: y, reason: collision with root package name */
    public a f96095y;

    /* renamed from: z, reason: collision with root package name */
    public zg2 f96096z;

    public FinderPoiTabParentFragment() {
        h.a(new b(this));
        this.C = new HashMap();
        this.D = h.a(new c(this));
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{jz.class, j.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        UIComponentFragment uIComponentFragment;
        a aVar = this.f96095y;
        o22.a aVar2 = (o22.a) this.C.get(Integer.valueOf(aVar != null ? aVar.f369184a : 0));
        if (aVar2 != null && (uIComponentFragment = aVar2.f316084c) != null) {
            uIComponentFragment.T();
        }
        Objects.toString(aVar2);
        super.T();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return 22;
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment
    public FinderTabUIC d0(FragmentActivity activity) {
        o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (!(activity instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) activity).a(m1.class);
        o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    public final void e0() {
        FrameLayout frameLayout;
        LinkedList<FinderObject> list;
        xg2 xg2Var;
        zw5 zw5Var;
        fx4 fx4Var;
        a aVar = this.f96095y;
        LinkedList linkedList = this.f96094x;
        m1 m1Var = this.A;
        i1 i1Var = this.f96093w;
        String str = this.B;
        if (aVar == null || linkedList == null || m1Var == null || i1Var == null) {
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(aVar == null);
            objArr[1] = Boolean.valueOf(linkedList == null);
            objArr[2] = Boolean.valueOf(m1Var == null);
            objArr[3] = Boolean.valueOf(i1Var == null);
            m2.e(str, "tryUpdateInnerView innerTabCommonInfo == null:%s tags == null:%s poiTabUIC == null:%s mediaTabInfo == null\uff1a%s", objArr);
            return;
        }
        int i16 = aVar.f369184a;
        if (m2.k()) {
            m2.j(str, "tryUpdateInnerView curSelectPosition:" + i16, null);
        }
        Context context = getContext();
        if (context == null || (frameLayout = (FrameLayout) ((n) this.D).getValue()) == null) {
            return;
        }
        Object obj = linkedList.get(i16);
        o.f(obj, "get(...)");
        ah2 ah2Var = (ah2) obj;
        HashMap map = this.C;
        if (map.get(Integer.valueOf(i16)) == null) {
            int iGenerateViewId = View.generateViewId();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(iGenerateViewId);
            frameLayout.addView(frameLayout2);
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            FinderPoiTabFragment finderPoiTabFragment = new FinderPoiTabFragment();
            finderPoiTabFragment.f121580p = ah2Var.getInteger(0) - 1;
            finderPoiTabFragment.f121581q = ah2Var.getString(1);
            String string = ah2Var.getString(1);
            if (string == null) {
                string = "";
            }
            finderPoiTabFragment.f96046v = string;
            zg2 zg2Var = this.f96096z;
            finderPoiTabFragment.f96092y = (zg2Var == null || (zw5Var = (zw5) zg2Var.getCustom(4)) == null || (fx4Var = zw5Var.f416444d) == null) ? null : fx4Var.f399475d;
            int i17 = i1Var.f96403b;
            finderPoiTabFragment.f96044t = i17;
            if (this.E == null) {
                zg2 zg2Var2 = this.f96096z;
                if ((zg2Var2 != null && ah2Var.getInteger(0) == zg2Var2.getInteger(12)) && i17 == 0) {
                    this.E = finderPoiTabFragment;
                    zg2 zg2Var3 = this.f96096z;
                    finderPoiTabFragment.f96090w = zg2Var3 != null ? zg2Var3.getByteString(2) : null;
                    zg2 zg2Var4 = this.f96096z;
                    if (zg2Var4 != null && (list = zg2Var4.getList(1)) != null) {
                        ArrayList arrayList = new ArrayList(d0.q(list, 10));
                        for (FinderObject finderObject : list) {
                            o30 o30Var = FinderItem.Companion;
                            o.d(finderObject);
                            arrayList.add(t.f214868a.p(o30Var.a(finderObject, 33040)));
                        }
                        List listT0 = n0.T0(arrayList);
                        zg2 zg2Var5 = this.f96096z;
                        if (zg2Var5 != null && (xg2Var = (xg2) zg2Var5.getCustom(15)) != null) {
                            ArrayList arrayList2 = (ArrayList) listT0;
                            if (arrayList2.size() > xg2Var.getInteger(0)) {
                                int integer = xg2Var.getInteger(0);
                                String string2 = xg2Var.getString(1);
                                arrayList2.add(integer, new i4(string2 != null ? string2 : ""));
                            }
                        }
                        FinderPoiTabFragment finderPoiTabFragment2 = this.E;
                        if (finderPoiTabFragment2 != null) {
                            finderPoiTabFragment2.f96091x = listT0;
                        }
                        m1Var.x4(list, listT0);
                    }
                }
            }
            i2 i2VarBeginTransaction = getChildFragmentManager().beginTransaction();
            i2VarBeginTransaction.h(iGenerateViewId, finderPoiTabFragment, null, 1);
            i2VarBeginTransaction.g();
            o22.a aVar2 = new o22.a(i16, frameLayout2, finderPoiTabFragment);
            map.put(Integer.valueOf(i16), aVar2);
            aVar2.toString();
            finderPoiTabFragment.T();
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            o.f(key, "<get-key>(...)");
            int iIntValue = ((Number) key).intValue();
            FrameLayout frameLayout3 = ((o22.a) entry.getValue()).f316083b;
            int i18 = 8;
            if (iIntValue == i16) {
                if (frameLayout3.getVisibility() == 8) {
                    Objects.toString(entry.getValue());
                    ((o22.a) entry.getValue()).f316084c.T();
                }
                i18 = 0;
            } else if (frameLayout3.getVisibility() == 0) {
                Objects.toString(entry.getValue());
                ((o22.a) entry.getValue()).f316084c.U();
            }
            frameLayout3.setVisibility(i18);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        o.g(context, "context");
        super.onAttach(context);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        a aVar = this.f96095y;
        if (aVar != null) {
            aVar.addObserver(this);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f96095y;
        if (aVar != null) {
            aVar.deleteObserver(this);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        e0();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        e0();
    }
}
