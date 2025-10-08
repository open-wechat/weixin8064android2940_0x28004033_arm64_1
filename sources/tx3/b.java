package tx3;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s5;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.b0;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.e0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.editing.SpellCheckPlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import mx3.g0;
import mx3.z0;
import nx3.d0;
import nx3.n0;

/* loaded from: classes4.dex */
public class b extends c2 implements b0 {

    /* renamed from: d */
    public g0 f368005d;

    /* renamed from: e */
    public final Context f368006e;

    /* renamed from: f */
    public int f368007f;

    /* renamed from: g */
    public final LinkedHashMap f368008g = new LinkedHashMap();

    /* renamed from: h */
    public final LinearLayoutManager f368009h;

    /* renamed from: i */
    public int f368010i;

    public b(g0 g0Var, int i16, Context context, LinearLayoutManager linearLayoutManager) {
        this.f368009h = linearLayoutManager;
        this.f368005d = g0Var;
        this.f368007f = i16;
        this.f368006e = context;
    }

    public a2 A() {
        SnsMethodCalculate.markStartTimeMs("getSecondLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        try {
            a2 a2Var = (a2) this.f368008g.get(((d0) this.f368005d.f307531c.get(this.f368009h.y() - 1)).f315124d);
            SnsMethodCalculate.markEndTimeMs("getSecondLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return a2Var;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getSecondLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return null;
        }
    }

    public boolean C(int i16) {
        SnsMethodCalculate.markStartTimeMs("isContainerComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        boolean zS = z0.s(((d0) this.f368005d.f307531c.get(i16)).f315134q);
        SnsMethodCalculate.markEndTimeMs("isContainerComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return zS;
    }

    public boolean F(int i16) {
        SnsMethodCalculate.markStartTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        LinearLayoutManager linearLayoutManager = this.f368009h;
        if (i16 < linearLayoutManager.w() || i16 > linearLayoutManager.y()) {
            SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return false;
        }
        a2 a2Var = (a2) this.f368008g.get(((d0) this.f368005d.f307531c.get(i16)).f315124d);
        if (a2Var == null) {
            SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return false;
        }
        a2Var.y();
        boolean zY = a2Var.y();
        SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return zY;
    }

    public void G(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        a2 a2VarX = x(i16);
        if (z0.s(a2VarX.m().f315134q)) {
            ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2VarX).N();
        }
        SnsMethodCalculate.markEndTimeMs("updateExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        int size = this.f368005d.f307531c.size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        m2.j("MicroMsg.ContentAdapter", "display page " + this.f368005d.f307534f + ", pos " + i16, null);
        a aVar = (a) h3Var;
        a.h(aVar).removeAllViews();
        d0 d0Var = (d0) this.f368005d.f307531c.get(i16);
        LinkedHashMap linkedHashMap = this.f368008g;
        a2 a2VarA = (a2) linkedHashMap.get(d0Var.f315124d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int color = this.f368007f;
        String str = d0Var.f315135r;
        if (str != null && str.length() > 0) {
            try {
                color = Color.parseColor(d0Var.f315135r);
            } catch (Exception unused) {
                m2.e("MicroMsg.ContentAdapter", "parse cellBackgroundColor error: %s", d0Var.f315135r);
            }
        }
        a.h(aVar).setBackgroundColor(color);
        if (a2VarA != null) {
            a2VarA.E((d0) this.f368005d.f307531c.get(i16));
            i17 = 1;
        } else {
            a2VarA = sa.a(a.h(aVar).getContext(), d0Var, a.h(aVar), color);
            linkedHashMap.put(d0Var.f315124d, a2VarA);
            i17 = 0;
        }
        View viewV = a2VarA.v();
        if (viewV.getParent() != null && (viewV.getParent() instanceof ViewGroup)) {
            ((ViewGroup) viewV.getParent()).removeView(viewV);
        }
        a.h(aVar).addView(viewV);
        if (i16 == 0) {
            SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            Collection collectionValues = linkedHashMap == null ? Collections.EMPTY_LIST : linkedHashMap.values();
            SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            a2 a2Var = (a2) collectionValues.iterator().next();
            if (a2Var != null && (a2Var instanceof s5)) {
                HashMap map = new HashMap();
                map.put(SpellCheckPlugin.START_INDEX_KEY, Integer.valueOf(this.f368010i));
                a2Var.C(map);
            }
        } else if (a2VarA instanceof s5) {
            a2VarA.C(new HashMap());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        n0 n0VarS = a2VarA.s();
        if (ss3.g.c()) {
            pw3.d0.b("landing_page_rv_bind_view_cost", "" + n0VarS.l(), d0Var.f315134q, (int) jCurrentTimeMillis2, "snsId=" + n0VarS.j() + "|isOnlyUpdate=" + i17 + "|cid=" + d0Var.f315124d);
        }
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        a aVar = new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.co, viewGroup, false));
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return aVar;
    }

    public void v(int i16) {
        SnsMethodCalculate.markStartTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        if (i16 < 0 || i16 >= this.f368005d.f307531c.size()) {
            m2.s("MicroMsg.ContentAdapter", "endExposure index[%d], size[%d]", Integer.valueOf(i16), Integer.valueOf(this.f368005d.f307531c.size()));
            SnsMethodCalculate.markEndTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return;
        }
        a2 a2Var = (a2) this.f368008g.get(((d0) this.f368005d.f307531c.get(i16)).f315124d);
        if (a2Var != null) {
            a2Var.K();
        }
        SnsMethodCalculate.markEndTimeMs("endExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
    }

    public void w(int i16, e0 e0Var) {
        SnsMethodCalculate.markStartTimeMs("exposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        d0 d0Var = (d0) this.f368005d.f307531c.get(i16);
        a2 a2Var = (a2) this.f368008g.get(d0Var.f315124d);
        if (a2Var != null) {
            a2Var.H();
            a2Var.G();
            int i17 = d0Var.f315134q;
            if (i17 == 61 || i17 == 62 || i17 == 142) {
                e0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getAllExposuring", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((HashMap) e0Var.f155907a).entrySet()) {
                    if (((a0) entry.getValue()).f155895a) {
                        arrayList.add((Integer) entry.getKey());
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getAllExposuring", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.RecyclerViewExposureMgr");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    if (iIntValue != i16 && F(iIntValue)) {
                        a2 a2VarX = x(iIntValue);
                        if (a2VarX instanceof nx3.b) {
                            nx3.b bVar = (nx3.b) a2VarX;
                            bVar.getClass();
                            SnsMethodCalculate.markStartTimeMs("isOpenVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                            boolean z16 = bVar.f315110s;
                            SnsMethodCalculate.markEndTimeMs("isOpenVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                            if (z16 && this.f368005d.f307535g && iIntValue == 0) {
                                ((nx3.b) a2Var).N();
                            } else {
                                SnsMethodCalculate.markStartTimeMs("isOpenVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                                boolean z17 = ((nx3.b) a2Var).f315110s;
                                SnsMethodCalculate.markEndTimeMs("isOpenVoice", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AbsVideoPlayComp");
                                if (z17) {
                                    bVar.N();
                                }
                            }
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("exposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
    }

    public a2 x(int i16) {
        SnsMethodCalculate.markStartTimeMs("getCompByIndex", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        a2 a2Var = (a2) this.f368008g.get(((d0) this.f368005d.f307531c.get(i16)).f315124d);
        SnsMethodCalculate.markEndTimeMs("getCompByIndex", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        return a2Var;
    }

    public a2 y() {
        SnsMethodCalculate.markStartTimeMs("getLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
        try {
            a2 a2Var = (a2) this.f368008g.get(((d0) this.f368005d.f307531c.get(this.f368009h.y())).f315124d);
            SnsMethodCalculate.markEndTimeMs("getLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return a2Var;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getLastVisiableComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter");
            return null;
        }
    }
}
