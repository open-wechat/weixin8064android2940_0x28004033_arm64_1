package rc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.c6;
import com.tencent.mm.plugin.finder.live.view.m8;
import com.tencent.mm.plugin.finder.live.view.wb;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import od2.p6;
import org.json.JSONException;
import tw4.u7;
import wq4.ea1;
import wq4.kx1;

/* loaded from: classes.dex */
public final class b0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344154d;

    public b0(f0 f0Var) {
        this.f344154d = f0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
        nc2.g gVar = (nc2.g) obj;
        ea1 ea1Var = gVar.f309903e;
        f0 f0Var = this.f344154d;
        if (ea1Var != null) {
            f0Var.f344196J = ea1Var;
        }
        int i16 = gVar.f309899a;
        String string = gVar.f309904f;
        int i17 = gVar.f309900b;
        if (i17 == 1) {
            if (i16 != 0) {
                if (string == null || string.length() == 0) {
                    string = f0Var.f111497e.getString(R.string.dgq);
                }
                kotlin.jvm.internal.o.d(string);
                u7.makeText(f0Var.f111497e, string, 0).show();
                f0Var.X(true);
                return;
            }
            LinkedList linkedList = gVar.f309901c;
            if (linkedList != null) {
                od2.t0 t0Var = f0Var.Q;
                t0Var.getClass();
                t0Var.f318560f = linkedList;
                t0Var.notifyDataSetChanged();
            }
            f0Var.f344196J = gVar.f309903e;
            if (f0Var.C()) {
                if (linkedList != null && linkedList.size() == 0) {
                    View view = f0Var.N;
                    if (view != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView", "showOrHideEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView", "showOrHideEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    WxRecyclerView wxRecyclerView = f0Var.R;
                    if (wxRecyclerView != null) {
                        wxRecyclerView.setVisibility(8);
                    }
                } else {
                    View view2 = f0Var.N;
                    if (view2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView", "showOrHideEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/view/promote/FinderLiveAnchorPromoteView", "showOrHideEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    WxRecyclerView wxRecyclerView2 = f0Var.R;
                    if (wxRecyclerView2 != null) {
                        wxRecyclerView2.setVisibility(0);
                    }
                }
                ea1 ea1Var2 = f0Var.f344196J;
                if (ea1Var2 != null) {
                    wb wbVar = (wb) ((oh5.n) f0Var.V).getValue();
                    yk2.a aVar = f0Var.I;
                    if (aVar != null) {
                        wbVar.R(aVar, ea1Var2, f0Var.Q.f318560f);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                }
                return;
            }
            return;
        }
        kx1 kx1Var = gVar.f309902d;
        if (i17 == 2) {
            ((wb) ((oh5.n) f0Var.V).getValue()).g(true);
            Context context = f0Var.f111497e;
            if (i16 != -200146) {
                if (i16 == 0) {
                    f0Var.V().R();
                    f0Var.X(false);
                    f0Var.a0();
                    return;
                } else {
                    if (string == null || string.length() == 0) {
                        string = context.getString(R.string.e8m);
                    }
                    kotlin.jvm.internal.o.d(string);
                    u7.makeText(context, string, 0).show();
                    f0Var.X(true);
                    return;
                }
            }
            if (kx1Var != null && kx1Var.getInteger(1) == 7) {
                c6 c6VarV = f0Var.V();
                String string2 = context.getString(R.string.e9l);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                c6VarV.getClass();
                TextView textView = c6VarV.L;
                if (textView != null) {
                    textView.setText(string2);
                }
                TextView textView2 = c6VarV.L;
                if (textView2 != null) {
                    textView2.setTextColor(c6VarV.f111497e.getResources().getColor(R.color.Red_100));
                }
                TextView textView3 = c6VarV.L;
                if (textView3 != null) {
                    textView3.setOnClickListener(null);
                }
                TextView textView4 = c6VarV.L;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
            } else {
                u7.makeText(context, context.getString(R.string.e8t), 0).show();
            }
            f0Var.X(true);
            return;
        }
        if (i17 != 3) {
            if (i17 != 4) {
                return;
            }
            if (i16 == 0) {
                if (kx1Var != null && kx1Var.getBoolean(3)) {
                    Context context2 = f0Var.f111497e;
                    u7.i(context2, context2.getResources().getString(R.string.e9j), R.raw.icons_filled_done);
                }
                f0.Y(f0Var, false, 1, null);
                return;
            }
            if (string != null && string.length() != 0) {
                z = false;
            }
            if (z) {
                string = f0Var.f111497e.getString(R.string.dgq);
            }
            kotlin.jvm.internal.o.d(string);
            u7.makeText(f0Var.f111497e, string, 0).show();
            return;
        }
        if (i16 != 0) {
            if (string != null && string.length() != 0) {
                z = false;
            }
            if (z) {
                string = f0Var.f111497e.getString(R.string.dgq);
            }
            kotlin.jvm.internal.o.d(string);
            u7.makeText(f0Var.f111497e, string, 0).show();
            return;
        }
        if (kx1Var != null) {
            od2.t0 t0Var2 = f0Var.Q;
            t0Var2.getClass();
            LinkedList linkedList2 = t0Var2.f318560f;
            if (!(linkedList2 == null || linkedList2.isEmpty())) {
                LinkedList linkedList3 = t0Var2.f318560f;
                if (linkedList3 != null) {
                    Iterator it = linkedList3.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i18 = -1;
                            break;
                        } else {
                            if (kx1Var.getLong(0) == ((kx1) it.next()).getLong(0)) {
                                break;
                            } else {
                                i18++;
                            }
                        }
                    }
                    LinkedList linkedList4 = t0Var2.f318560f;
                    if (linkedList4 != null) {
                    }
                    t0Var2.notifyItemRemoved(i18);
                }
                LinkedList linkedList5 = t0Var2.f318560f;
                if (linkedList5 != null) {
                    linkedList5.isEmpty();
                }
            }
            m8 m8VarW = f0Var.W();
            m8VarW.g(true);
            p6 p6Var = m8VarW.Q;
            if (p6Var != null) {
                LinkedList linkedList6 = p6Var.f318465f;
                if (linkedList6 != null) {
                    linkedList6.clear();
                }
                p6Var.notifyDataSetChanged();
            }
            f0Var.X(false);
            f0Var.a0();
        }
    }
}
