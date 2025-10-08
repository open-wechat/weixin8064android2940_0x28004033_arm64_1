package com.tencent.mm.plugin.finder.activity.poi.fragment;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.activity.poi.uic.f1;
import com.tencent.mm.plugin.finder.activity.poi.uic.m1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.z;
import pp2.l8;
import q22.a;
import wq4.q04;
import wq4.yw4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/fragment/FinderPoiTabFragment;", "Lcom/tencent/mm/plugin/finder/activity/fragment/FinderActivityFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPoiTabFragment extends FinderActivityFragment {

    /* renamed from: w */
    public g f96090w;

    /* renamed from: x */
    public List f96091x;

    /* renamed from: y */
    public yw4 f96092y;

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.ui.component.UIComponentFragment
    /* renamed from: O */
    public Set getF116373n() {
        return z.y0(new Class[]{jz.class, f1.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment, com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        FragmentActivity activity = getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_from_type") : null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        Serializable serializableExtra2 = intent != null ? intent.getSerializableExtra("key_half_screen_mode") : null;
        a aVar = serializableExtra2 instanceof a ? (a) serializableExtra2 : null;
        if (l8Var == l8.f329501e) {
            return 81;
        }
        return aVar == a.f332540f ? 303 : 26;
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

    public final String e0() {
        q04 q04Var;
        List<E> listOfType = ((f1) d05.z.f207384a.b(this).a(f1.class)).D3().getListOfType(BaseFinderFeed.class);
        if ((listOfType == 0 || listOfType.isEmpty()) || (q04Var = (q04) n0.Y(((BaseFinderFeed) listOfType.get(0)).getFeedObject().getMediaList(), 0)) == null) {
            return "";
        }
        if (x8.K0(q04Var.getString(19))) {
            return String.valueOf(q04Var.getString(1));
        }
        return q04Var.getString(1) + q04Var.getString(19);
    }
}
