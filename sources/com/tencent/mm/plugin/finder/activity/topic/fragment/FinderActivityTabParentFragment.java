package com.tencent.mm.plugin.finder.activity.topic.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.i2;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.activity.uic.i1;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponentFragment;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.z;
import u22.a;
import v22.b;
import v22.c;
import wq4.qa6;
import y22.j;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/topic/fragment/FinderActivityTabParentFragment;", "Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "Ljava/util/Observer;", "<init>", "()V", "v22/a", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderActivityTabParentFragment extends FinderActivityFragment implements Observer {
    public final HashMap A;
    public final g B;
    public FinderActivityFragment C;

    /* renamed from: w, reason: collision with root package name */
    public i1 f96315w;

    /* renamed from: x, reason: collision with root package name */
    public LinkedList f96316x;

    /* renamed from: y, reason: collision with root package name */
    public a f96317y;

    /* renamed from: z, reason: collision with root package name */
    public final String f96318z = "MicroMsg.Finder.FinderActivityTabParentFragment" + hashCode();

    public FinderActivityTabParentFragment() {
        h.a(new b(this));
        this.A = new HashMap();
        this.B = h.a(new c(this));
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return z.y0(new Class[]{jz.class, j.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        UIComponentFragment uIComponentFragment;
        a aVar = this.f96317y;
        v22.a aVar2 = (v22.a) this.A.get(Integer.valueOf(aVar != null ? aVar.f369184a : 0));
        if (aVar2 != null && (uIComponentFragment = aVar2.f377912c) != null) {
            uIComponentFragment.T();
        }
        Objects.toString(aVar2);
        super.T();
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        super.U();
    }

    public final void e0() {
        FrameLayout frameLayout;
        a aVar = this.f96317y;
        LinkedList linkedList = this.f96316x;
        i1 i1Var = this.f96315w;
        String str = this.f96318z;
        if (aVar == null || linkedList == null || i1Var == null) {
            Object[] objArr = new Object[3];
            objArr[0] = Boolean.valueOf(aVar == null);
            objArr[1] = Boolean.valueOf(linkedList == null);
            objArr[2] = Boolean.valueOf(i1Var == null);
            m2.e(str, "tryUpdateInnerView innerTabCommonInfo == null:%s tags == null:%s mediaTabInfo == null\uff1a%s", objArr);
            return;
        }
        int i16 = aVar.f369184a;
        m2.j(str, "tryUpdateInnerView curSelectPosition:" + i16, null);
        Context context = getContext();
        if (context == null || (frameLayout = (FrameLayout) ((n) this.B).getValue()) == null) {
            return;
        }
        HashMap map = this.A;
        if (map.get(Integer.valueOf(i16)) == null) {
            int iGenerateViewId = View.generateViewId();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(iGenerateViewId);
            frameLayout.addView(frameLayout2);
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            FinderActivityFragment finderActivityFragment = new FinderActivityFragment();
            qa6 qa6Var = (qa6) linkedList.get(i16);
            finderActivityFragment.f121580p = qa6Var.getInteger(1) - 1;
            finderActivityFragment.f121581q = qa6Var.getString(0);
            finderActivityFragment.f96045u = qa6Var.getLong(2);
            String string = qa6Var.getString(0);
            if (string == null) {
                string = "";
            }
            finderActivityFragment.f96046v = string;
            finderActivityFragment.f96044t = i1Var.f96403b;
            if (this.C == null) {
                this.C = finderActivityFragment;
            }
            i2 i2VarBeginTransaction = getChildFragmentManager().beginTransaction();
            i2VarBeginTransaction.h(iGenerateViewId, finderActivityFragment, null, 1);
            i2VarBeginTransaction.g();
            v22.a aVar2 = new v22.a(i16, frameLayout2, finderActivityFragment);
            map.put(Integer.valueOf(i16), aVar2);
            aVar2.toString();
            finderActivityFragment.T();
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            o.f(key, "<get-key>(...)");
            int iIntValue = ((Number) key).intValue();
            FrameLayout frameLayout3 = ((v22.a) entry.getValue()).f377911b;
            int i17 = 8;
            if (iIntValue == i16) {
                if (frameLayout3.getVisibility() == 8) {
                    Objects.toString(entry.getValue());
                    ((v22.a) entry.getValue()).f377912c.T();
                }
                i17 = 0;
            } else if (frameLayout3.getVisibility() == 0) {
                Objects.toString(entry.getValue());
                ((v22.a) entry.getValue()).f377912c.U();
            }
            frameLayout3.setVisibility(i17);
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
        a aVar = this.f96317y;
        if (aVar != null) {
            aVar.addObserver(this);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f96317y;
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
