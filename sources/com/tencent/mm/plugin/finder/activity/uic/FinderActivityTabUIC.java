package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTopicEvent;
import com.tencent.mm.plugin.finder.activity.fragment.FinderActivityFragment;
import com.tencent.mm.plugin.finder.activity.topic.fragment.FinderActivityTabParentFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.HardTouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.nd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.b51;
import wq4.qa6;
import wq4.sw0;
import wq4.ur2;
import wq4.vr2;

/* loaded from: classes2.dex */
public class FinderActivityTabUIC extends b22.l {
    public final FinderActivityTabUIC$finderTopicInfoListener$1 A;
    public boolean B;
    public final u22.a C;
    public final oh5.g D;
    public final oh5.g E;

    /* renamed from: y */
    public vr2 f96340y;

    /* renamed from: z */
    public Fragment f96341z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC$finderTopicInfoListener$1] */
    public FinderActivityTabUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.A = new IListener<FinderTopicEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC$finderTopicInfoListener$1
            {
                this.__eventId = 1705444769;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTopicEvent event = (FinderTopicEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                nd ndVar = event.f51680g;
                if (ndVar != null && ndVar.f213661a == 7) {
                    int i16 = ndVar != null ? ndVar.f213662b : -1;
                    String str = ndVar != null ? ndVar.f213663c : null;
                    if (str == null) {
                        str = "";
                    }
                    m2.j("FinderActivityTabUIC", "FinderTopicEvent: errCode=" + i16 + " errMsg=" + str, null);
                    if (i16 != 0) {
                        this.f96342d.q4(i16, str);
                    }
                }
                return true;
            }
        };
        this.C = new u22.a(0, 1, null);
        this.D = oh5.h.a(j1.f96411d);
        this.E = oh5.h.a(new k1(this));
    }

    public a22.a A4(qa6 tagInfo, boolean z16) {
        kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
        String string = tagInfo.getString(0);
        if (string == null) {
            string = "";
        }
        return new a22.a(-1, string, z16, D4(), 0, 16, null);
    }

    public boolean B4() {
        return !(this instanceof i22.k0);
    }

    public c22.b C4() {
        long longExtra = getIntent().getLongExtra("key_activity_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_encrypted_topic_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        long longExtra2 = getIntent().getLongExtra("key_feed_id", 0L);
        return new c22.b(longExtra, str, Long.valueOf(longExtra2), longExtra == 0 ? 1 : 0, null, 16, null);
    }

    public int D4() {
        return 7;
    }

    @Override // b22.l
    /* renamed from: E4 */
    public vr2 p4() {
        long longExtra = getIntent().getLongExtra("key_activity_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_encrypted_topic_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        y12.b bVarA = y12.a.a(y12.b.f428735e, longExtra, stringExtra, null, 4, null);
        if (bVarA == null) {
            return null;
        }
        if (!bVarA.d()) {
            bVarA = null;
        }
        if (bVarA == null) {
            return null;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) bVarA.f282108b;
        b51 b51Var = fVar != null ? (b51) fVar.f66523d : null;
        if (b51Var != null) {
            return (vr2) b51Var.getCustom(1);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void J3() {
        if (!((Boolean) ((oh5.n) this.D).getValue()).booleanValue()) {
            super.J3();
            return;
        }
        if (T3().isEmpty()) {
            HardTouchableLayout hardTouchableLayoutH = Q3().h();
            if (hardTouchableLayoutH == null) {
                return;
            }
            hardTouchableLayoutH.setVisibility(8);
            return;
        }
        HardTouchableLayout hardTouchableLayoutH2 = Q3().h();
        if (hardTouchableLayoutH2 == null) {
            return;
        }
        hardTouchableLayoutH2.setVisibility(0);
    }

    public final void J4(LinkedList tags, final boolean z16) throws Resources.NotFoundException {
        ViewPager viewPager;
        WxRecyclerView wxRecyclerView;
        kotlin.jvm.internal.o.g(tags, "tags");
        if (!((Boolean) ((oh5.n) this.D).getValue()).booleanValue() || !B4()) {
            Iterator it = tags.iterator();
            while (it.hasNext()) {
                qa6 qa6Var = (qa6) it.next();
                FinderHomeTabFragment finderHomeTabFragmentX4 = x4(qa6Var);
                if (this.f96341z == null) {
                    this.f96341z = finderHomeTabFragmentX4;
                }
                FinderTabUIC.E3(this, A4(qa6Var, z16), finderHomeTabFragmentX4, false, 4, null);
                String string = qa6Var.getString(0);
                if (string == null) {
                    string = "";
                }
                b22.l.u4(this, string, qa6Var.getInteger(1), 0, 4, null);
            }
            f4();
            return;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(tags, 10));
        Iterator it5 = tags.iterator();
        while (it5.hasNext()) {
            arrayList.add(new u22.b((qa6) it5.next(), this.C));
        }
        final ArrayList arrayList2 = new ArrayList(arrayList);
        View viewFindViewById = findViewById(R.id.nvf);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), getResources().getDimensionPixelSize(R.dimen.dv), viewFindViewById.getPaddingRight(), 0);
        }
        if (z16 && (wxRecyclerView = this.f125651i) != null) {
            wxRecyclerView.setBackground(getContext().getResources().getDrawable(R.drawable.zg));
        }
        WxRecyclerView wxRecyclerView2 = this.f125651i;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setVisibility(0);
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC$buildConvert$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new t22.a(arrayList2, z16);
                }
            }, arrayList2, false);
            wxRecyclerAdapter.f20416o = new l1();
            wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        }
        oh5.g gVar = this.E;
        for (i1 i1Var : (List) ((oh5.n) gVar).getValue()) {
            FinderActivityFragment finderActivityFragmentZ4 = z4(i1Var, tags);
            if (this.f96341z == null) {
                this.f96341z = finderActivityFragmentZ4;
            }
            FinderTabUIC.E3(this, new m1(z16, i1Var.f96402a, D4()), finderActivityFragmentZ4, false, 4, null);
        }
        f4();
        int intExtra = getIntent().getIntExtra("KEY_ENTER_MEDIA_TAB_TYPE", 0);
        m2.j("FinderActivityTabUIC", "onRequestTopicTabSuc() called enterMediaTab:" + intExtra, null);
        if (intExtra != 0) {
            int i16 = 0;
            for (Object obj : (List) ((oh5.n) gVar).getValue()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (((i1) obj).f96403b == intExtra && (viewPager = this.f125650h) != null) {
                    viewPager.setCurrentItem(i16, false);
                }
                i16 = i17;
            }
        }
    }

    public boolean K4(vr2 topicInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(topicInfo, "topicInfo");
        this.f96340y = topicInfo;
        getIntent().putExtra("key_has_cover", o1());
        sw0 sw0Var = (sw0) topicInfo.getCustom(16);
        if (sw0Var == null) {
            return false;
        }
        a3();
        ur2 ur2Var = (ur2) sw0Var.getCustom(16);
        if (ur2Var == null) {
            return false;
        }
        LinkedList list = ur2Var.getList(0);
        kotlin.jvm.internal.o.f(list, "getList(...)");
        J4(list, !x8.K0(sw0Var.getString(5)));
        return true;
    }

    @Override // b22.l
    public int k4() {
        return R.layout.adu;
    }

    @Override // b22.l
    public boolean m4() {
        sw0 sw0Var;
        vr2 vr2Var = (vr2) this.f11279v;
        return ((vr2Var == null || (sw0Var = (sw0) vr2Var.getCustom(16)) == null) ? null : (ur2) sw0Var.getCustom(16)) != null;
    }

    @Override // b22.l
    public void n4() {
        getIntent().getStringExtra("key_cover_url");
    }

    @Override // b22.l
    public boolean o4(int i16) {
        return i16 == -4063 || i16 == -4058 || i16 == -4056;
    }

    @Override // b22.l, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        dead();
    }

    @Override // b22.l
    public void r4() throws Resources.NotFoundException {
        vr2 vr2Var = (vr2) this.f11279v;
        if (vr2Var != null) {
            this.f11280w = vr2Var;
            s4(vr2Var);
            K4(vr2Var);
        }
        this.f11279v = null;
    }

    @Override // b22.l
    public void v4() {
        long longExtra = getIntent().getLongExtra("key_activity_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_encrypted_topic_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        long longExtra2 = getIntent().getLongExtra("key_feed_id", 0L);
        if (longExtra == 0 && longExtra2 == 0) {
            if (stringExtra.length() == 0) {
                m2.e("FinderActivityTabUIC", "topicId and refObjectId is zero", null);
                getContext().finish();
            }
        }
        d05.e.launch$default(this, null, null, new p1(this, null), 3, null);
    }

    public FinderHomeTabFragment x4(qa6 tagInfo) {
        kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
        FinderActivityFragment finderActivityFragment = new FinderActivityFragment();
        finderActivityFragment.f121580p = tagInfo.getInteger(1) - 1;
        finderActivityFragment.f121581q = tagInfo.getString(0);
        finderActivityFragment.f96045u = tagInfo.getLong(2);
        String string = tagInfo.getString(0);
        if (string == null) {
            string = "";
        }
        finderActivityFragment.f96046v = string;
        return finderActivityFragment;
    }

    public FinderActivityFragment z4(i1 mediaTabInfo, LinkedList tags) {
        kotlin.jvm.internal.o.g(mediaTabInfo, "mediaTabInfo");
        kotlin.jvm.internal.o.g(tags, "tags");
        FinderActivityTabParentFragment finderActivityTabParentFragment = new FinderActivityTabParentFragment();
        finderActivityTabParentFragment.f96315w = mediaTabInfo;
        finderActivityTabParentFragment.f96316x = tags;
        finderActivityTabParentFragment.f96317y = this.C;
        return finderActivityTabParentFragment;
    }
}
