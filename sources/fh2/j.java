package fh2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import c75.r;
import c75.s0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragment;
import com.tencent.mm.plugin.finder.nest.FinderChildRecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import hh2.z;
import j42.c1;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.c0;
import ph5.n0;
import rg2.j2;
import rg2.y2;
import wq4.i52;
import wq4.m50;
import wq4.p22;
import x52.c2;

/* loaded from: classes9.dex */
public final class j extends r implements eh2.a, ah2.a, yg2.a {

    /* renamed from: e */
    public final MMActivity f229339e;

    /* renamed from: f */
    public final y2 f229340f;

    /* renamed from: g */
    public final rg2.j f229341g;

    /* renamed from: h */
    public FinderViewPager f229342h;

    /* renamed from: i */
    public int f229343i;

    /* renamed from: m */
    public gh2.c f229344m;

    /* renamed from: n */
    public final LinkedList f229345n;

    /* renamed from: o */
    public final oh5.g f229346o;

    /* renamed from: p */
    public final oh5.g f229347p;

    public j(MMActivity context, y2 outsideEventListener, rg2.j parentOutsideOperator) {
        o.g(context, "context");
        o.g(outsideEventListener, "outsideEventListener");
        o.g(parentOutsideOperator, "parentOutsideOperator");
        this.f229339e = context;
        this.f229340f = outsideEventListener;
        this.f229341g = parentOutsideOperator;
        this.f229345n = new LinkedList();
        this.f229346o = oh5.h.a(new i(this));
        this.f229347p = oh5.h.a(new e(this));
    }

    @Override // ah2.a
    public ArrayList a(ArrayList collectScene) {
        o.g(collectScene, "collectScene");
        FinderViewPager finderViewPager = this.f229342h;
        if (finderViewPager != null && finderViewPager.isShown()) {
            FinderViewPager finderViewPager2 = this.f229342h;
            if (finderViewPager2 != null && finderViewPager2.isAttachedToWindow()) {
                LiveStreamTabFragment liveStreamTabFragmentO = o();
                FinderChildRecyclerView finderChildRecyclerView = liveStreamTabFragmentO != null ? liveStreamTabFragmentO.f115148o : null;
                LiveStreamTabFragment liveStreamTabFragmentO2 = o();
                FinderChildRecyclerView finderChildRecyclerView2 = liveStreamTabFragmentO2 != null ? liveStreamTabFragmentO2.f115148o : null;
                Object adapter = finderChildRecyclerView2 != null ? finderChildRecyclerView2.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (finderChildRecyclerView != null && wxRecyclerAdapter != null) {
                    return j2.f345725a.c(finderChildRecyclerView, wxRecyclerAdapter, collectScene);
                }
            }
        }
        return new ArrayList();
    }

    @Override // yg2.a
    public RecyclerView b() {
        LiveStreamTabFragment liveStreamTabFragmentO;
        FinderViewPager finderViewPager = this.f229342h;
        if (!(finderViewPager != null && finderViewPager.isShown())) {
            return null;
        }
        FinderViewPager finderViewPager2 = this.f229342h;
        if (!(finderViewPager2 != null && finderViewPager2.isAttachedToWindow()) || (liveStreamTabFragmentO = o()) == null) {
            return null;
        }
        return liveStreamTabFragmentO.f115148o;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c74;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        LiveStreamTabFragment liveStreamTabFragment;
        gh2.c item = (gh2.c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        this.f229344m = item;
        StringBuilder sb6 = new StringBuilder("LiveTabViewPagerConvert onBindViewHolder size: ");
        ArrayList arrayList = item.f247118e;
        sb6.append(arrayList.size());
        m2.j("LiveTabViewPagerConvert", sb6.toString(), null);
        LinkedList linkedList = this.f229345n;
        linkedList.clear();
        n();
        if (arrayList.size() <= 0) {
            ((TabLayout) holder.itemView.findViewById(R.id.nv8)).n();
            ((ViewPager) holder.itemView.findViewById(R.id.p16)).removeAllViews();
            return;
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        n();
        LinkedList linkedList2 = new LinkedList();
        int i18 = 0;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i26 = i19 + 1;
                if (i19 < 0) {
                    c0.p();
                    throw null;
                }
                gh2.a aVar = (gh2.a) next;
                int integer = aVar.f247113d.getInteger(i18);
                i52 i52Var = aVar.f247113d;
                p22 p22Var = item.f247117d;
                int i27 = p22Var.f406997e;
                int i28 = p22Var.f406996d;
                m50 m50Var = new m50();
                m50Var.set(i18, Integer.valueOf(p22Var.f406996d));
                m50Var.set(1, p22Var.f407003n);
                m50Var.getList(2).addAll(item.g());
                m50Var.set(3, Integer.valueOf(item.c()));
                linkedList2.add(new LiveStreamTabFragment(new ih2.a(i19, integer, i52Var, i27, i28, m50Var, this, aVar.f247114e.f407007r)));
                i19 = i26;
                arrayList = arrayList;
                linkedList = linkedList;
                i18 = 0;
            }
        }
        LinkedList<LiveStreamTabFragment> linkedList3 = linkedList;
        ArrayList arrayList2 = arrayList;
        linkedList3.clear();
        linkedList3.addAll(linkedList2);
        FinderViewPager finderViewPager = (FinderViewPager) holder.itemView.findViewById(R.id.p16);
        finderViewPager.setEnableViewPagerScroll(true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (LiveStreamTabFragment liveStreamTabFragment2 : linkedList3) {
            try {
                Field declaredField = Fragment.class.getDeclaredField("mContainer");
                declaredField.setAccessible(true);
                declaredField.set(liveStreamTabFragment2, finderViewPager);
            } catch (Throwable th6) {
                m2.j("LiveTabViewPagerConvert", "reflectSetFragmentContainer exception", th6);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        c2 c2Var = c2.f420104a;
        int iIntValue = ((Number) ((o32.g) ((n) c2.f420128y).getValue()).p()).intValue();
        m2.j("LiveTabViewPagerConvert", "reflect cost: " + jCurrentTimeMillis2 + " opSwitch: " + iIntValue, null);
        finderViewPager.setOffscreenPageLimit(2);
        finderViewPager.removeAllViewsInLayout();
        MMActivity mMActivity = this.f229339e;
        FragmentManager supportFragmentManager = mMActivity.getSupportFragmentManager();
        o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        finderViewPager.setAdapter(new ch2.c(supportFragmentManager, linkedList3, iIntValue == 1 ? 1 : 0));
        int iIntValue2 = ((Number) a20.f118939a.Z0().p()).intValue();
        if (iIntValue2 > 0) {
            try {
                Field declaredField2 = ViewPager.class.getDeclaredField("mScroller");
                o.f(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                declaredField2.set(finderViewPager, new c1(mMActivity, iIntValue2));
            } catch (Exception e16) {
                m2.n("ViewPagerExt", e16, "", new Object[0]);
            }
        }
        androidx.viewpager.widget.a adapter = finderViewPager.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        this.f229342h = finderViewPager;
        MMActivity mMActivity2 = this.f229339e;
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        g gVar = new g(new d(mMActivity2, itemView, arrayList2, this, new h(this, item)), this, item, this.f229339e, linkedList3);
        FinderViewPager finderViewPager2 = this.f229342h;
        if (finderViewPager2 != null) {
            finderViewPager2.clearOnPageChangeListeners();
        }
        FinderViewPager finderViewPager3 = this.f229342h;
        if (finderViewPager3 != null) {
            finderViewPager3.addOnPageChangeListener(gVar);
        }
        m2.j("LiveTabViewPagerConvert", "onPageSelected", null);
        rg2.b bVar = rg2.b.f345652a;
        String key = (String) ((n) this.f229346o).getValue();
        o.g(key, "key");
        HashMap map = rg2.b.f345654c;
        Object aVar2 = map.get(key);
        if (aVar2 == null) {
            aVar2 = new rg2.a();
            map.put(key, aVar2);
        }
        int i29 = ((rg2.a) aVar2).f345640g;
        if (i29 <= linkedList3.size() - 1) {
            FinderViewPager finderViewPager4 = this.f229342h;
            if (finderViewPager4 != null) {
                finderViewPager4.setCurrentItem(i29);
            }
            gVar.onPageSelected(i29);
        } else {
            FinderViewPager finderViewPager5 = this.f229342h;
            if (finderViewPager5 != null) {
                finderViewPager5.setCurrentItem(0);
            }
            gVar.onPageSelected(0);
        }
        Iterator it5 = arrayList2.iterator();
        int i36 = 0;
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i37 = i36 + 1;
            if (i36 < 0) {
                c0.p();
                throw null;
            }
            gh2.a aVar3 = (gh2.a) next2;
            if (aVar3.f247113d.getBoolean(2) && (liveStreamTabFragment = (LiveStreamTabFragment) n0.Y(linkedList3, i36)) != null) {
                m2.j("LiveTabViewPagerConvert", "checkPreloadTargetTabData index: " + i36, null);
                dh2.e eVar = dh2.e.f211510a;
                int a16 = ((MMFinderUI) mMActivity).getA();
                int integer2 = aVar3.f247113d.getInteger(0);
                ih2.a aVar4 = liveStreamTabFragment.f115147n;
                String str = (String) ((n) this.f229347p).getValue();
                o.f(str, "<get-fromCommentScene>(...)");
                eVar.a(a16, integer2, 0, 12, aVar4, str);
            }
            i36 = i37;
        }
        FinderViewPager finderViewPager6 = this.f229342h;
        if (finderViewPager6 != null) {
            finderViewPager6.postDelayed(new f(this), 500L);
        }
    }

    public final void n() {
        MMActivity mMActivity = this.f229339e;
        List<Fragment> fragments = mMActivity.getSupportFragmentManager().getFragments();
        o.f(fragments, "getFragments(...)");
        if (!fragments.isEmpty()) {
            Iterator<Fragment> it = fragments.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                LiveStreamTabFragment liveStreamTabFragment = next instanceof LiveStreamTabFragment ? (LiveStreamTabFragment) next : null;
                if (liveStreamTabFragment != null) {
                    kh2.a aVar = liveStreamTabFragment.f115149p;
                    if (aVar != null) {
                        z zVar = aVar.f289503e;
                        if (zVar == null) {
                            o.o("liveThemeCallback");
                            throw null;
                        }
                        zVar.f261716z = true;
                    }
                    i2 i2VarBeginTransaction = mMActivity.getSupportFragmentManager().beginTransaction();
                    o.f(i2VarBeginTransaction, "beginTransaction(...)");
                    i2VarBeginTransaction.j(liveStreamTabFragment);
                    i2VarBeginTransaction.f();
                    it.remove();
                }
            }
        }
    }

    public final LiveStreamTabFragment o() {
        FinderViewPager finderViewPager = this.f229342h;
        int currentItem = finderViewPager != null ? finderViewPager.getCurrentItem() : 0;
        if (currentItem >= 0) {
            LinkedList linkedList = this.f229345n;
            if (currentItem < linkedList.size() && linkedList.size() != 0) {
                return (LiveStreamTabFragment) linkedList.get(currentItem);
            }
        }
        return null;
    }
}
