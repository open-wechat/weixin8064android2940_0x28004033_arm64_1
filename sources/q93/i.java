package q93;

import ah0.v;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MulitTaskEvent;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.plugin.multitask.ui.panel.MinusScreenPanel$multiTaskEventListener$1;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import dl.zj;
import h93.a;
import h93.h;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l44.a0;
import l44.g0;
import oh5.l;
import q93.i;
import r93.c0;
import r93.e0;
import r93.j;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class i extends b implements kt4.a, r93.f {

    /* renamed from: o, reason: collision with root package name */
    public final MinusScreenPanel$multiTaskEventListener$1 f334001o;

    /* renamed from: p, reason: collision with root package name */
    public final g0 f334002p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.multitask.ui.panel.MinusScreenPanel$multiTaskEventListener$1] */
    public i(final AppCompatActivity activity, Bundle bundle) {
        super(activity, bundle);
        o.g(activity, "activity");
        final b0 b0Var = b0.f50648d;
        this.f334001o = new IListener<MulitTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitask.ui.panel.MinusScreenPanel$multiTaskEventListener$1
            {
                this.__eventId = -1085760746;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                h hVarA;
                View rootView;
                MulitTaskEvent event = (MulitTaskEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("receive multitask event, type: ");
                zj zjVar = event.f51848g;
                sb6.append(zjVar != null ? Integer.valueOf(zjVar.f214748c) : null);
                m2.j("MicroMsg.MultiTask.MinusScreenPanel", sb6.toString(), null);
                zj zjVar2 = event.f51848g;
                if (zjVar2 != null) {
                    i iVar = this.f141756d;
                    AppCompatActivity activity2 = activity;
                    int i16 = zjVar2.f214748c;
                    boolean z16 = true;
                    if (i16 == 0) {
                        h hVar = iVar.f333981i;
                        if ((hVar != null ? hVar.K() : null) != a.f260157g && !o.b(zjVar2.f214746a, "MultiTaskForSnapshotMinusScreen")) {
                            o.g(activity2, "activity");
                            MultiTaskUIC multiTaskUIC = (MultiTaskUIC) z.f207384a.a(activity2).a(MultiTaskUIC.class);
                            if (multiTaskUIC.M3()) {
                                multiTaskUIC.e4();
                            }
                        }
                        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
                        multiTaskInfo.field_type = zjVar2.f214747b;
                        String str = zjVar2.f214746a;
                        multiTaskInfo.field_id = str;
                        HashMap map = iVar.f333983n;
                        if (map.containsKey(str)) {
                            h hVar2 = (h) map.get(multiTaskInfo.field_id);
                            if (o.b((hVar2 == null || (rootView = hVar2.getRootView()) == null) ? null : rootView.getParent(), iVar.f333979g)) {
                                v.V(new q93.a(hVar2));
                            }
                            if (o.b(hVar2, iVar.f333981i) && iVar.f333981i != null) {
                                iVar.e();
                                iVar.f333981i = null;
                            } else if (hVar2 != null) {
                                hVar2.F3();
                            }
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            m2.j("MicroMsg.MultiTask.MinusScreenPanel", "HideMultiTaskEvent, hideUIComponent, id:%s", multiTaskInfo.field_id);
                        }
                    } else if (i16 == 1) {
                        m2.j("MicroMsg.MultiTask.MinusScreenPanel", "showHome", null);
                        o.g(activity2, "activity");
                        c1 c1VarA = z.f207384a.a(activity2).a(MultiTaskUIC.class);
                        o.f(c1VarA, "get(...)");
                        MultiTaskUIC.b4((MultiTaskUIC) c1VarA, false, false, true, true, false, false, false, false, 240, null);
                    } else if (i16 == 4) {
                        h hVarA2 = iVar.a(0, "MultiTaskForMinusScreen");
                        if (hVarA2 != null) {
                            e0 e0Var = (e0) hVarA2;
                            e0Var.f343565f = false;
                            ((i1) ((j0) n0.c(j0.class))).Ca(new c0(e0Var));
                        }
                    } else if (i16 == 5 && (hVarA = iVar.a(0, "MultiTaskForMinusScreen")) != null) {
                        String id6 = zjVar2.f214746a;
                        o.f(id6, "id");
                        v.V(new j((e0) hVarA, id6, zjVar2.f214747b, null));
                    }
                }
                return false;
            }
        };
        this.f334002p = new h(activity);
    }

    public void h(View view, View view2, int i16, MultiTaskInfo taskInfo, boolean z16) {
        int i17;
        l lVar;
        o.g(taskInfo, "taskInfo");
        AppCompatActivity activity = this.f333976d;
        o.g(activity, "activity");
        z zVar = z.f207384a;
        if (((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).D3(taskInfo.field_type)) {
            ((a0) n0.c(a0.class)).b8(activity);
            m2.j("MicroMsg.MultiTask.MinusScreenPanel", "onGridItemClick, is TeenMode!", null);
            return;
        }
        yf4 yf4Var = new yf4();
        h93.h hVarC = c(taskInfo);
        yf4Var.set(2, Boolean.valueOf((hVarC != null ? hVarC.e6(taskInfo, ((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).J3()) : z16) && z16));
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.jvd) : null;
        if (viewFindViewById == null) {
            lVar = new l("", 0);
        } else {
            int[] iArr = new int[2];
            viewFindViewById.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            viewFindViewById.getLocalVisibleRect(rect);
            int i18 = iArr[0];
            int i19 = iArr[1];
            int width = viewFindViewById.getWidth();
            int height = viewFindViewById.getHeight() + i19;
            int iHeight = height - rect.height();
            if (rect.top == 0) {
                int iHeight2 = rect.height() + i19;
                if (height > iHeight2) {
                    height = iHeight2;
                    i17 = 4;
                } else {
                    height = iHeight2;
                    i17 = 2;
                }
            } else {
                i17 = 1;
                i19 = iHeight;
            }
            int i26 = rect.left;
            Rect rect2 = new Rect(i18 + i26, i19, i18 + width + i26, height);
            String str = String.format("%d,%d,%d,%d", Arrays.copyOf(new Object[]{Integer.valueOf(rect2.left), Integer.valueOf(rect2.top), Integer.valueOf(rect2.right), Integer.valueOf(rect2.bottom)}, 4));
            o.f(str, "format(...)");
            lVar = new l(str, Integer.valueOf(i17));
        }
        yf4Var.set(1, (String) lVar.f319907d);
        Number number = (Number) lVar.f319908e;
        yf4Var.set(5, Boolean.valueOf((number.intValue() & 1) == 1));
        yf4Var.set(6, Boolean.valueOf((number.intValue() & 4) == 1));
        u0 u0Var = u0.f141695a;
        String field_id = taskInfo.field_id;
        o.f(field_id, "field_id");
        yf4Var.set(0, u0Var.b(field_id));
        yf4Var.set(3, u0Var.b("Home"));
        yf4Var.set(4, s93.g.f354108a.a(view));
        yf4Var.set(7, Integer.valueOf(i16));
        if (yf4Var.getBoolean(2)) {
            h93.h hVarB = b(1048576, "MultiTaskForSnapshotMinusScreen");
            if (hVarB != null) {
                ((r93.u0) hVarB).C3(view2, taskInfo, yf4Var, new e(this, taskInfo, yf4Var, view2));
                return;
            }
            return;
        }
        h93.h hVarC2 = c(taskInfo);
        if (hVarC2 != null) {
            yf4Var.set(8, Long.valueOf(System.currentTimeMillis()));
            hVarC2.C3(view2, taskInfo, yf4Var, ((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).J3());
            ((MultiTaskUIC) zVar.a(activity).a(MultiTaskUIC.class)).I3(taskInfo);
            m2.j("MicroMsg.MultiTask.MinusScreenPanel", "needEnterAnim false, onGridItemClick, id:%s", taskInfo.field_id);
        }
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        kt4.c event = (kt4.c) obj;
        o.g(event, "event");
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f333982m);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((h93.h) it.next()).G4(event);
        }
    }

    @Override // d05.g
    public void onDestroy() {
        m2.j(this.f333978f, "onDestroy", null);
        d93.b bVarFa = ((i1) n0.c(i1.class)).Fa();
        if (bVarFa != null) {
            bVarFa.C3().removeObserver(this);
        }
        ((a0) n0.c(a0.class)).Bc(this.f334002p);
        dead();
        h93.h hVarA = a(0, "MultiTaskForMinusScreen");
        if (hVarA != null) {
            ((e0) hVarA).onDestroy();
        }
    }
}
