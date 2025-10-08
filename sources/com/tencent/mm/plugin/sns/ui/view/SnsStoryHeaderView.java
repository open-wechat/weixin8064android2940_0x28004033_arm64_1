package com.tencent.mm.plugin.sns.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import b24.d;
import b24.o;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StorySnsHeaderExposeStruct;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.StoryAvatarDotsView;
import ie0.a;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.kc;
import o04.c;
import p14.e;
import ph5.d0;
import ph5.g0;
import q14.f;
import q14.i;
import rg0.j1;
import rt.z;
import v14.n;
import v14.v;

/* loaded from: classes4.dex */
public class SnsStoryHeaderView extends FrameLayout implements i {

    /* renamed from: x */
    public static final /* synthetic */ int f160790x = 0;

    /* renamed from: d */
    public int f160791d;

    /* renamed from: e */
    public int f160792e;

    /* renamed from: f */
    public final List f160793f;

    /* renamed from: g */
    public String f160794g;

    /* renamed from: h */
    public boolean f160795h;

    /* renamed from: i */
    public boolean f160796i;

    /* renamed from: m */
    public View f160797m;

    /* renamed from: n */
    public TextView f160798n;

    /* renamed from: o */
    public StoryAvatarDotsView f160799o;

    /* renamed from: p */
    public TextView f160800p;

    /* renamed from: q */
    public TextView f160801q;

    /* renamed from: r */
    public int f160802r;

    /* renamed from: s */
    public int f160803s;

    /* renamed from: t */
    public int f160804t;

    /* renamed from: u */
    public final boolean f160805u;

    /* renamed from: v */
    public boolean f160806v;

    /* renamed from: w */
    public c f160807w;

    public SnsStoryHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("checkExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        if (!this.f160805u) {
            View view = this.f160797m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "checkExpose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "checkExpose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("checkExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            return;
        }
        if (this.f160797m.getVisibility() == 0) {
            int[] iArr = new int[2];
            this.f160797m.getLocationOnScreen(iArr);
            if (iArr[1] <= 0) {
                this.f160796i = false;
            } else if (!this.f160796i) {
                this.f160796i = true;
                SnsMethodCalculate.markStartTimeMs("reportExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                m2.j("MicroMsg.SnsStoryHeaderView", "reportExpose: ", null);
                LinkedList linkedList = (LinkedList) this.f160793f;
                if (linkedList.size() <= 0) {
                    SnsMethodCalculate.markEndTimeMs("reportExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    if (this.f160802r > 0) {
                        sb6.append((String) linkedList.get(0));
                    }
                    for (int i16 = 1; i16 < this.f160802r; i16++) {
                        sb6.append("|");
                        sb6.append((String) linkedList.get(i16));
                    }
                    StorySnsHeaderExposeStruct storySnsHeaderExposeStruct = new StorySnsHeaderExposeStruct();
                    storySnsHeaderExposeStruct.f58046d = storySnsHeaderExposeStruct.b("EnterObjectId", this.f160794g, true);
                    storySnsHeaderExposeStruct.f58047e = storySnsHeaderExposeStruct.b("SessionId", String.valueOf(99L) + "_" + System.currentTimeMillis(), true);
                    storySnsHeaderExposeStruct.f58048f = (long) this.f160802r;
                    storySnsHeaderExposeStruct.f58049g = storySnsHeaderExposeStruct.b("ExposeUinList", sb6.toString(), true);
                    storySnsHeaderExposeStruct.f58050h = (long) this.f160803s;
                    storySnsHeaderExposeStruct.f58051i = (long) this.f160804t;
                    storySnsHeaderExposeStruct.k();
                    SnsMethodCalculate.markEndTimeMs("reportExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                }
            }
            m2.j("MicroMsg.SnsStoryHeaderView", "checkExpose: %s", Boolean.valueOf(this.f160796i));
        }
        SnsMethodCalculate.markEndTimeMs("checkExpose", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public final void b(List list) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        this.f160799o.setIconSize(is4.a.b(getContext(), 26));
        this.f160799o.setIconGap(is4.a.b(getContext(), 16));
        this.f160802r = 0;
        if (list.size() > 0) {
            this.f160799o.setVisibility(0);
            this.f160799o.setIconLayerCount(Math.min(list.size(), 3));
            this.f160802r = this.f160799o.getChildCount();
            for (int i16 = 0; i16 < this.f160799o.getChildCount(); i16++) {
                ((w) ((z) n0.c(z.class))).ma(this.f160799o.a(i16), (String) list.get(i16), 0.5f);
                this.f160799o.a(i16).setBackground(getResources().getDrawable(R.drawable.b2q));
                this.f160799o.a(i16).setPadding(is4.a.b(getContext(), 1), is4.a.b(getContext(), 1), is4.a.b(getContext(), 1), is4.a.b(getContext(), 1));
            }
        } else {
            this.f160799o.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("initAvatarsView", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public final void c(boolean z16) throws Resources.NotFoundException {
        int i16;
        LinkedList linkedList;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("updateView", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        m2.j("MicroMsg.SnsStoryHeaderView", "updateView: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(this.f160806v));
        if (this.f160806v) {
            SnsMethodCalculate.markEndTimeMs("updateView", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            return;
        }
        ((LinkedList) this.f160793f).clear();
        ((e) ((f) n0.c(f.class))).getClass();
        Set setEntrySet = o.f11346f.entrySet();
        synchronized (setEntrySet) {
            Iterator it = setEntrySet.iterator();
            if (it.hasNext()) {
                s.e.a(((Map.Entry) it.next()).getValue());
                throw null;
            }
        }
        this.f160804t = 0;
        if (this.f160791d != 1 || (i16 = this.f160792e) == 10000 || i16 == 10001) {
            View view = this.f160797m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f160796i = false;
        } else if (i16 == 2) {
            SnsMethodCalculate.markStartTimeMs("initTypeAll", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            ((e) ((f) n0.c(f.class))).getClass();
            List listE = o.f11344d.e();
            ((e) ((f) n0.c(f.class))).getClass();
            LinkedList linkedList2 = new LinkedList();
            Set<Map.Entry> setEntrySet2 = o.f11345e.entrySet();
            synchronized (setEntrySet2) {
                for (Map.Entry entry : setEntrySet2) {
                    if (!o.f11344d.c((String) entry.getKey())) {
                        v vVar = v14.w.f377876t;
                        boolean zD0 = x8.D0(vVar.e(), (String) entry.getKey());
                        Object value = entry.getValue();
                        kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                        e24.f fVar = (e24.f) value;
                        if (zD0) {
                            int i17 = fVar.field_storyPostTime;
                            n.f377868a.a();
                            if (!(i17 + 86400 < kc.e())) {
                                if (!(x8.D0(vVar.e(), fVar.getUserName()) && ((long) fVar.field_storyPostTime) > fVar.field_readTime / ((long) 1000))) {
                                }
                            }
                        } else {
                            z17 = fVar.isValid() && !fVar.y0();
                        }
                        if (z17) {
                            linkedList2.add(entry.getValue());
                        }
                    }
                }
            }
            if (linkedList2.size() > 1) {
                g0.t(linkedList2, new d());
            }
            m2.j("MicroMsg.ContactSyncFetcher", "getReadList: size " + linkedList2.size(), null);
            ArrayList arrayList2 = new ArrayList(d0.q(linkedList2, 10));
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((e24.f) it5.next()).getUserName());
            }
            ArrayList arrayList3 = new ArrayList();
            ((e) ((f) n0.c(f.class))).getClass();
            arrayList3.addAll(o.f11344d.d().keySet());
            ((LinkedList) this.f160793f).addAll(listE);
            ((LinkedList) this.f160793f).addAll(arrayList2);
            ((LinkedList) this.f160793f).addAll(arrayList3);
            this.f160798n.setText(getResources().getString(R.string.jfb));
            b(listE);
            SnsMethodCalculate.markEndTimeMs("initTypeAll", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            ((e) ((f) n0.c(f.class))).getClass();
            LinkedList linkedList3 = o.f11351n;
            if (!linkedList3.contains(this)) {
                linkedList3.add(this);
            }
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1006L, 0L, 1L);
            g0Var.B(1015L, 0L, 1L);
            SnsMethodCalculate.markStartTimeMs("initTypeNew", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            ((e) ((f) n0.c(f.class))).getClass();
            o oVar = o.f11344d;
            List listE2 = oVar.e();
            ((e) ((f) n0.c(f.class))).getClass();
            StringBuilder sb6 = new StringBuilder("getOlderList: size ");
            List list = o.f11347g;
            sb6.append(list.size());
            m2.j("MicroMsg.ContactSyncFetcher", sb6.toString(), null);
            synchronized (list) {
                linkedList = new LinkedList(list);
            }
            LinkedList linkedList4 = (LinkedList) listE2;
            int size = linkedList4.size() > 0 ? linkedList4.size() : 0;
            ArrayList arrayList4 = new ArrayList();
            ((e) ((f) n0.c(f.class))).getClass();
            arrayList4.addAll(oVar.d().keySet());
            this.f160803s = size;
            ((LinkedList) this.f160793f).addAll(listE2);
            ((LinkedList) this.f160793f).addAll(linkedList);
            ((LinkedList) this.f160793f).addAll(arrayList4);
            this.f160798n.setText(getResources().getString(R.string.jfc));
            b(listE2);
            this.f160800p.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3));
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("StoryEntranceShouldShowInTimelineOfUnreadCount", 3);
            m2.j("MicroMsg.SnsStoryHeaderView", "initTypeNew %s", Integer.valueOf(iB));
            if (linkedList4.size() > 0) {
                g0Var.B(1015L, 1L, 1L);
            } else {
                g0Var.B(1015L, 2L, 1L);
            }
            if (((LinkedList) this.f160793f).size() == 0) {
                g0Var.B(1015L, 3L, 1L);
            }
            if (size > iB) {
                int iD = j.d(getContext(), 4.0f);
                this.f160800p.setPadding(iD, 0, iD, 0);
                this.f160800p.setText(String.format("%s", Integer.valueOf(size)));
            } else {
                this.f160800p.setPadding(0, 0, 0, 0);
                this.f160800p.setText("");
            }
            SnsMethodCalculate.markEndTimeMs("initTypeNew", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
            ((e) ((f) n0.c(f.class))).getClass();
            LinkedList linkedList5 = o.f11351n;
            if (!linkedList5.contains(this)) {
                linkedList5.add(this);
            }
        }
        if (((LinkedList) this.f160793f).size() == 0) {
            View view2 = this.f160797m;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f160796i = false;
        } else {
            View view3 = this.f160797m;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!this.f160795h) {
                a();
            }
        }
        ((e) ((f) n0.c(f.class))).getClass();
        if (o.f11344d.d().isEmpty()) {
            this.f160801q.setVisibility(8);
        } else {
            this.f160801q.setVisibility(0);
            this.f160801q.setText(String.valueOf(this.f160804t));
        }
        SnsMethodCalculate.markEndTimeMs("updateView", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public void setEnterObjectId(String str) {
        SnsMethodCalculate.markStartTimeMs("setEnterObjectId", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        this.f160794g = str;
        SnsMethodCalculate.markEndTimeMs("setEnterObjectId", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public void setSessionId(String str) {
        SnsMethodCalculate.markStartTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        SnsMethodCalculate.markEndTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public void setSnsType(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSnsType", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        this.f160791d = i16;
        c(true);
        List list = this.f160793f;
        if (((LinkedList) list).size() > 0) {
            ((e) ((f) n0.c(f.class))).fa((String) ((LinkedList) list).get(0), true);
        }
        SnsMethodCalculate.markEndTimeMs("setSnsType", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public void setStoryAction(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setStoryAction", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        this.f160807w = cVar;
        SnsMethodCalculate.markEndTimeMs("setStoryAction", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public void setTopLineVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setTopLineVisibility", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        View viewFindViewById = findViewById(R.id.nbk);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "setTopLineVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/view/SnsStoryHeaderView", "setTopLineVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("setTopLineVisibility", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }

    public SnsStoryHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160792e = 10000;
        this.f160793f = new LinkedList();
        this.f160794g = null;
        this.f160795h = false;
        this.f160796i = false;
        this.f160802r = 0;
        this.f160803s = 0;
        this.f160804t = 0;
        this.f160805u = true;
        this.f160806v = false;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
        int iR = j1.u().d().r(y2.USERINFO_STORY_SNS_HEADER_TYPE_INT, 0);
        if (iR > 0) {
            this.f160792e = iR;
        } else {
            this.f160792e = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_story_sns_story_open, 10000);
        }
        if (((e) ((f) n0.c(f.class))).da().f404617d == 1) {
            this.f160792e = 10001;
        }
        m2.j("MicroMsg.SnsStoryHeaderView", "init: headerType %s configType %s", Integer.valueOf(this.f160792e), Integer.valueOf(iR));
        View.inflate(getContext(), R.layout.ctr, this);
        this.f160797m = findViewById(R.id.nb8);
        this.f160798n = (TextView) findViewById(R.id.nbj);
        this.f160799o = (StoryAvatarDotsView) findViewById(R.id.nb6);
        this.f160800p = (TextView) findViewById(R.id.nb9);
        this.f160801q = (TextView) findViewById(R.id.nb_);
        this.f160797m.setOnClickListener(new o04.a(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
    }
}
