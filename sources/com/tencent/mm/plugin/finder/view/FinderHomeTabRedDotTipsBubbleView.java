package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a46;
import wq4.al2;
import wq4.kr2;
import wq4.l70;
import wq4.lq2;
import wq4.n50;
import wq4.yo2;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004\u001f \u000f!B\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u0004\u00a2\u0006\u0004\b\u001b\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderHomeTabRedDotTipsBubbleView;", "Landroid/widget/FrameLayout;", "Lorg/json/JSONObject;", "getReportJson", "", "visibility", "Loh5/f0;", "setVisibility", "", "value", "d", "Z", "setShowing", "(Z)V", "isShowing", "Lcom/tencent/mm/plugin/finder/view/oa;", "e", "Lcom/tencent/mm/plugin/finder/view/oa;", "getVisibilityListener", "()Lcom/tencent/mm/plugin/finder/view/oa;", "setVisibilityListener", "(Lcom/tencent/mm/plugin/finder/view/oa;)V", "visibilityListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/tencent/mm/plugin/finder/view/ma", "com/tencent/mm/plugin/finder/view/na", "com/tencent/mm/plugin/finder/view/pa", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHomeTabRedDotTipsBubbleView extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f123359i;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f123360m;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isShowing;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public oa visibilityListener;

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f123365f;

    /* renamed from: g, reason: collision with root package name */
    public yo2 f123366g;

    /* renamed from: h, reason: collision with root package name */
    public static final ma f123358h = new ma(null);

    /* renamed from: n, reason: collision with root package name */
    public static final oh5.g f123361n = oh5.h.a(ja.f124429d);

    /* renamed from: o, reason: collision with root package name */
    public static float f123362o = ((Number) a20.f118939a.o0().p()).floatValue();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHomeTabRedDotTipsBubbleView(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        setVisibility(8);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f44915aj5, (ViewGroup) this, true);
        setOnClickListener(new ia(this));
        f123362o = ((Number) a20.f118939a.o0().p()).floatValue();
        this.f123365f = new JSONObject();
    }

    private final JSONObject getReportJson() throws JSONException {
        String str;
        Object objI0;
        String string;
        JSONObject jSONObject = new JSONObject();
        yo2 yo2Var = this.f123366g;
        kr2 kr2Var = yo2Var != null ? (kr2) yo2Var.getCustom(1) : null;
        String str2 = "";
        if (kr2Var == null || (str = kr2Var.f403374f) == null) {
            str = "";
        }
        jSONObject.put("wording", str);
        yo2 yo2Var2 = this.f123366g;
        if (yo2Var2 != null && (string = yo2Var2.getString(4)) != null) {
            str2 = string;
        }
        jSONObject.put("tipsid", str2);
        yo2 yo2Var3 = this.f123366g;
        jSONObject.put("feedid", ah0.v.t(yo2Var3 != null ? yo2Var3.getLong(3) : 0L));
        if ((kr2Var != null ? kr2Var.f403380o : null) != null && kr2Var.f403379n == 1) {
            FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
            com.tencent.mm.protobuf.g gVar = kr2Var.f403380o;
            finderTipsShowEntranceExtInfo.parseFrom(gVar != null ? gVar.g() : null);
            String string2 = finderTipsShowEntranceExtInfo.getString(3);
            if (string2 == null || string2.length() == 0) {
                LinkedList list = finderTipsShowEntranceExtInfo.getList(4);
                kotlin.jvm.internal.o.f(list, "getMulti_username(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + '|');
                }
                if (arrayList.isEmpty()) {
                    objI0 = ph5.p0.f327427d;
                    jSONObject.put("friendusername", objI0);
                } else {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (listIterator.hasPrevious()) {
                        if (!kotlin.jvm.internal.o.b((String) listIterator.previous(), "|")) {
                            objI0 = ph5.n0.I0(arrayList, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    objI0 = ph5.p0.f327427d;
                    jSONObject.put("friendusername", objI0);
                }
            } else {
                jSONObject.put("friendusername", String.valueOf(finderTipsShowEntranceExtInfo.getString(3)));
            }
        }
        return jSONObject;
    }

    private final void setShowing(boolean z16) {
        ConcurrentSkipListSet concurrentSkipListSet = ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366231e;
        if (z16) {
            if (c()) {
                concurrentSkipListSet.add("TLFollow");
            } else {
                concurrentSkipListSet.add("TLRecommendTab");
            }
        }
        this.isShowing = z16;
    }

    public final boolean a(boolean z16) {
        if (getVisibility() != 0) {
            return false;
        }
        if (z16) {
            animate().cancel();
            animate().alpha(0.0f).setDuration(250L).setListener(new qa(this)).start();
        } else {
            setVisibility(8);
        }
        oa oaVar = this.visibilityListener;
        if (oaVar == null) {
            return true;
        }
        ((com.tencent.mm.plugin.finder.convert.bf) oaVar).f97443b.getClass();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map b(java.lang.Integer r11) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView.b(java.lang.Integer):java.util.Map");
    }

    public final boolean c() {
        yo2 yo2Var = this.f123366g;
        return yo2Var != null && yo2Var.getInteger(0) == 2;
    }

    public final void d(yo2 yo2Var) throws JSONException, Resources.NotFoundException {
        kr2 kr2Var;
        StringBuilder sb6 = new StringBuilder("[show] show_reddot=");
        sb6.append(yo2Var != null ? Integer.valueOf(yo2Var.getInteger(0)) : null);
        sb6.append(", show_type=");
        sb6.append((yo2Var == null || (kr2Var = (kr2) yo2Var.getCustom(1)) == null) ? null : Integer.valueOf(kr2Var.f403372d));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", sb6.toString(), null);
        this.f123366g = yo2Var;
        this.f123365f = getReportJson();
        if (getVisibility() != 0) {
            setVisibility(0);
            setAlpha(0.0f);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            animate().alpha(1.0f).setDuration(250L).setListener(null).start();
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            boolean zC = c();
            fk2.p5 p5Var = fk2.p5.f230556a;
            if (zC) {
                fk2.p5.e(p5Var, al2VarJ3, "followtab_tl_bubble", 0, this.f123365f, false, 16, null);
            } else {
                fk2.p5.e(p5Var, al2VarJ3, "friendtab_tl_bubble", 0, this.f123365f, false, 16, null);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_exp", null, b(Integer.valueOf(al2VarJ3.getInteger(5))), 1, false);
            }
        }
        e(this.f123366g, null);
    }

    public final pa e(yo2 yo2Var, WeakReference weakReference) throws Resources.NotFoundException {
        boolean z16;
        String string;
        ImageView imageView;
        String str;
        wq4.qa qaVar;
        n50 n50Var;
        String str2;
        kr2 kr2Var;
        l70 l70Var;
        lq2 lq2Var;
        kr2 kr2Var2;
        l70 l70Var2;
        wa waVar = new wa(weakReference);
        if (yo2Var == null || (kr2Var = (kr2) yo2Var.getCustom(1)) == null || (l70Var = kr2Var.B) == null || (lq2Var = l70Var.f403811d) == null) {
            z16 = false;
        } else {
            yo2 yo2Var2 = this.f123366g;
            if (lq2Var.compareContent((yo2Var2 == null || (kr2Var2 = (kr2) yo2Var2.getCustom(1)) == null || (l70Var2 = kr2Var2.B) == null) ? null : l70Var2.f403811d)) {
                waVar.a(new p42.g(p42.f.f324247d, true, (kr2) yo2Var.getCustom(1), null));
            } else {
                FrameLayout frameLayout = (FrameLayout) findViewById(R.id.f40741d52);
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                    RenderView renderView = new RenderView(getContext());
                    p42.e eVar = new p42.e((int) renderView.getResources().getDimension(R.dimen.f37260y2), false, false);
                    eVar.f324242d = p42.c.f324215d;
                    renderView.e("Finder.HomeTabRedDotTipsBubbleView", eVar, lq2Var, waVar);
                    frameLayout.addView(renderView, new FrameLayout.LayoutParams(-2, -2));
                }
                View viewFindViewById = findViewById(R.id.oa8);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderHomeTabRedDotTipsBubbleView", "updateDsl", "(Lcom/tencent/mm/protocal/protobuf/FinderStreamTipsShowInfo;Lcom/tencent/mm/plugin/finder/extension/reddot/render/INodeRender$RenderCallback;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderHomeTabRedDotTipsBubbleView", "updateDsl", "(Lcom/tencent/mm/protocal/protobuf/FinderStreamTipsShowInfo;Lcom/tencent/mm/plugin/finder/extension/reddot/render/INodeRender$RenderCallback;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            z16 = true;
        }
        StringBuilder sb6 = new StringBuilder("update is dslRender=");
        sb6.append(z16);
        sb6.append(",rRenderCallback is null:");
        sb6.append(weakReference == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", sb6.toString(), null);
        if (z16) {
            return pa.f124794e;
        }
        this.f123366g = yo2Var;
        kr2 kr2Var3 = yo2Var != null ? (kr2) yo2Var.getCustom(1) : null;
        LinkedList linkedList = kr2Var3 != null ? kr2Var3.f403381p : null;
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        String str3 = "";
        if (linkedList.isEmpty()) {
            String str4 = kr2Var3 != null ? kr2Var3.f403375g : null;
            if (!(str4 == null || str4.length() == 0)) {
                if (kr2Var3 == null || (str2 = kr2Var3.f403375g) == null) {
                    str2 = "";
                }
                linkedList.add(str2);
            }
        }
        if (linkedList.isEmpty()) {
            setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.gex);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.gey);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.gez);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView4 = (ImageView) viewFindViewById4;
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView4.setVisibility(8);
        View viewFindViewById5 = findViewById(R.id.f43513ob5);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        if (kr2Var3 == null || (string = kr2Var3.f403374f) == null) {
            string = getContext().getResources().getString(R.string.cvt);
        }
        textView.setText(string);
        com.tencent.mm.ui.sj.a(textView);
        textView.setMaxWidth((int) textView.getResources().getDimension(linkedList.size() > 1 ? R.dimen.f36499ch : R.dimen.f37256xy));
        View viewFindViewById6 = findViewById(R.id.oag);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById6;
        a46 a46Var = (kr2Var3 == null || (qaVar = kr2Var3.f403389x) == null || (n50Var = qaVar.f408150d) == null) ? null : n50Var.f405395e;
        if (a46Var != null && (str = a46Var.f394434e) != null) {
            str3 = str;
        }
        int color = getContext().getResources().getColor(R.color.f36075ty);
        boolean z17 = !com.tencent.mm.sdk.platformtools.x8.K0(str3);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (z17) {
            weImageView.setVisibility(0);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", "loadHighLightIcon: iconUrl" + str3 + " highLightColor:" + color, null);
            gj0.c cVarB = p1Var.e().b(new oe2.z3(str3, f40.f119622f), p1Var.h(oe2.o1.f319036r));
            sa saVar = new sa(weImageView, color, str3);
            cVarB.getClass();
            cVarB.f247285d = saVar;
            cVarB.f247291j = new ua(str3, weImageView, color);
            cVarB.f247290i = new va(weImageView);
            cVarB.f();
            weImageView.setIconColor(color);
        } else {
            weImageView.setVisibility(8);
        }
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            String str5 = (String) obj;
            if (i16 == 0) {
                imageView2.setVisibility(0);
                imageView = imageView2;
            } else if (i16 != 1) {
                imageView4.setVisibility(0);
                imageView = imageView4;
            } else {
                imageView3.setVisibility(0);
                imageView = imageView3;
            }
            if (kr2Var3 != null && kr2Var3.f403372d == 4) {
                p1Var.a().c(new oe2.w(str5, f40.W), imageView, p1Var.h(oe2.o1.f319029h));
            } else {
                p1Var.l().c(new oe2.w(str5, f40.W), imageView, p1Var.h(oe2.o1.f319033o));
            }
            i16 = i17;
        }
        return pa.f124793d;
    }

    public final oa getVisibilityListener() {
        return this.visibilityListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        oa oaVar;
        super.onDetachedFromWindow();
        boolean z16 = this.isShowing;
        setShowing(false);
        if (this.isShowing == z16 || (oaVar = this.visibilityListener) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.convert.bf bfVar = (com.tencent.mm.plugin.finder.convert.bf) oaVar;
        bfVar.f97442a.post(new com.tencent.mm.plugin.finder.convert.af(false, bfVar.f97443b, bfVar.f97444c));
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        oa oaVar;
        super.setVisibility(i16);
        boolean z16 = this.isShowing;
        setShowing(i16 == 0);
        boolean z17 = this.isShowing;
        if (z17 == z16 || (oaVar = this.visibilityListener) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.convert.bf bfVar = (com.tencent.mm.plugin.finder.convert.bf) oaVar;
        bfVar.f97442a.post(new com.tencent.mm.plugin.finder.convert.af(z17, bfVar.f97443b, bfVar.f97444c));
    }

    public final void setVisibilityListener(oa oaVar) {
        this.visibilityListener = oaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHomeTabRedDotTipsBubbleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        setVisibility(8);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f44915aj5, (ViewGroup) this, true);
        setOnClickListener(new ia(this));
        f123362o = ((Number) a20.f118939a.o0().p()).floatValue();
        this.f123365f = new JSONObject();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHomeTabRedDotTipsBubbleView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        setVisibility(8);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f44915aj5, (ViewGroup) this, true);
        setOnClickListener(new ia(this));
        f123362o = ((Number) a20.f118939a.o0().p()).floatValue();
        this.f123365f = new JSONObject();
    }
}
